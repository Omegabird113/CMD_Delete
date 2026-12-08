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

package io.github.omegabird113.cmd_delete;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;
import java.util.function.BiConsumer;

public interface IPlatform {
	default void sendCommandFeedback(final @NonNull SharedSuggestionProvider source,
									 final @NonNull Component component) {
		final BiConsumer<SharedSuggestionProvider, Component> feedback = this.getFeedbackMethod();
		if (feedback == null)
			throw new IllegalStateException("Client command feedback was requested before platform initialization or in tests");
		feedback.accept(source, component);
	}

	@NonNull String getModVersion();

	@NonNull Path getGamePath();

	@NonNull URL openBundledResource(@NonNull String path) throws IOException;

	<S extends SharedSuggestionProvider> void registerClientCommand(@NonNull ICommandRegistration<S> registration);

	@Nullable BiConsumer<@NonNull SharedSuggestionProvider, @NonNull Component> getFeedbackMethod();

	@NonNull String getPlatformName();

	@NonNull Logger getPlatformLogger();

	default String getDumpString() {
		return "IPlatform{"
				+ "platformName=\"" + this.getPlatformName() + "\""
				+ ", modVersion=\"" + this.getModVersion() + "\""
				+ ", gamePath=\"" + this.getGamePath() + "\""
				+ ", feedbackMethod=\"" + this.getFeedbackMethod() + "\""
				+ ", platformLogger=\"" + this.getPlatformLogger() + "\""
				+ "}";
	}

	@FunctionalInterface
	interface ICommandRegistration<S extends SharedSuggestionProvider> {
		void register(@NonNull CommandDispatcher<S> dispatcher);
	}
}
