/*
 * Copyright (c) 2026 Omegabird113.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package io.github.omegabird113.cmd_delete.neoforge;

import com.mojang.brigadier.CommandDispatcher;
import io.github.omegabird113.cmd_delete.CmdDeleteClient;
import io.github.omegabird113.cmd_delete.IPlatform;
import io.github.omegabird113.cmd_delete.utils.LoggingManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;
import net.neoforged.fml.ModList;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.BiConsumer;

public final class NeoForgePlatform implements IPlatform {
	public static final @NonNull Logger LOGGER = LoggingManager.getLoggerFor(NeoForgePlatform.class);
	private volatile ICommandRegistration<?> commandRegistration;

	public NeoForgePlatform() {
		NeoForge.EVENT_BUS.addListener(RegisterClientCommandsEvent.class, this::registerClientCommand);
	}

	@SuppressWarnings("unchecked")
	private <S extends SuggestionContext> void registerClientCommand(final RegisterClientCommandsEvent event) {
		if (commandRegistration == null)
			throw new IllegalStateException("Client command registration was requested before the platform was initialized");
		((ICommandRegistration<S>) commandRegistration).register((CommandDispatcher<S>) (CommandDispatcher<?>) event.getDispatcher());
	}

	@Override
	public <S extends SuggestionContext> void registerClientCommand(final @NonNull ICommandRegistration<S> registration) {
		commandRegistration = registration;
	}

	@Contract(pure = true)
	@Override
	public @NonNull BiConsumer<SuggestionContext, Component> getFeedbackMethod() {
		return (source, component) -> ((CommandSourceStack) source).sendSuccess(() -> component, false);
	}

	@Override
	public @NonNull String getPlatformName() {
		return "NeoForge Platform";
	}

	@Override
	public @NonNull String getModVersion() {
		return ModList.get().getModContainerById(CmdDeleteClient.MODID)
				.orElseThrow(() -> new IllegalStateException("CMD + Delete is not present in NeoForge's mod list"))
				.getModInfo().getVersion().toString();
	}

	@Override
	public @NonNull Path getGamePath() {
		return FMLPaths.GAMEDIR.get();
	}

	@Override
	public @NonNull URL openBundledResource(final @NonNull String path) throws IOException {
		final String devMappings = System.getProperty("cmd_delete.dev.mappings");
		if (devMappings != null) {
			final Path resourcePath = FMLPaths.GAMEDIR.get().resolve(devMappings).resolve(path);
			if (Files.isRegularFile(resourcePath))
				return resourcePath.toUri().toURL();
			throw new IOException("Configured development mapping does not exist: " + resourcePath);
		}
		final URL resource = NeoForgePlatform.class.getClassLoader().getResource(path);
		if (resource == null)
			throw new IOException("Missing resource: " + path);
		return resource;
	}

	@Override
	public @NonNull Logger getPlatformLogger() {
		return LOGGER;
	}
}
