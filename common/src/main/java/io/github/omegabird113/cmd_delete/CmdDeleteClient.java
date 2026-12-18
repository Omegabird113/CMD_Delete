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

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.Strictness;
import io.github.omegabird113.cmd_delete.command.NavMappingsCommand;
import io.github.omegabird113.cmd_delete.config.fileio.PathConstants;
import io.github.omegabird113.cmd_delete.mappings.NavMappingsManager;
import io.github.omegabird113.cmd_delete.utils.*;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.MixinEnvironment;

import java.nio.file.Path;

public final class CmdDeleteClient {
	public static final @NonNull String MODID = "cmd_delete";
	public static final @NonNull String ISSUE_TRACKER_URL_STRING = "https://github.com/Omegabird113/CMD_Delete/issues";
	public static final @NonNull String CROWDIN_PROJECT_URL_STRING = "https://crowdin.com/project/cmd-delete-mcmod";
	public static final @NonNull Gson GSON = new GsonBuilder().setStrictness(Strictness.STRICT).create();
	private static final @NonNull Logger LOGGER = LoggingManager.getLoggerFor(CmdDeleteClient.class);
	private static volatile @Nullable IPlatform platform;

	private CmdDeleteClient() {
	}

	public static @NonNull IPlatform getPlatform() {
		final IPlatform currentPlatform = platform;
		if (currentPlatform == null)
			throw new IllegalStateException("No platform was set for CmdDeleteClient.");
		return currentPlatform;
	}

	public static synchronized void setPlatform(final @NonNull IPlatform platform) {
		if (CmdDeleteClient.platform != null)
			throw new IllegalStateException("Cannot set the platform for CmdDeleteClient because it has already been set.");
		CmdDeleteClient.platform = platform;
		LoggingManager.traceLog(platform.getPlatformLogger(), "Platform set... Using the provided platform logger to send this dump: {}", platform.getDumpString());
		LoggingManager.debugLog(LOGGER, "CmdDeleteClient platform set to \"{}\"", platform.getPlatformName());
	}

	@SuppressWarnings("unused")
	public static @Nullable IPlatform getNullablePlatform() {
		return platform;
	}

	public static void start(final @NonNull IPlatform platform) {
		LoadTimer.time(() -> CrashUtils.crashMinecraftOnException(() -> {
			LoadTimer.time(() -> setPlatform(platform), "registering platform info", true);

			LoadTimer.time(() -> {
				LOGGER.info("Initializing client mod \"{}\" (version: {}, mappings format version: {}, minimum mappings compatible version: {}, sharecode encoding version: {})... You can report any issues at {} or help translate at {}.", MODID, platform.getModVersion(), VersionConstants.CURRENT_MAPPINGS_FORMAT_VERSION, VersionConstants.MINIMUM_MAPPINGS_FORMAT_VERSION, VersionConstants.CURRENT_SHARECODE_FORMAT_VERSION, ISSUE_TRACKER_URL_STRING, CROWDIN_PROJECT_URL_STRING);
				LOGGER.info("User appears to be running OS: {}", Os.USING);

				final MixinEnvironment mixinEnv = MixinEnvironment.getCurrentEnvironment();
				LoggingManager.traceLog(LOGGER, "Mixin version {} with obfuscation \"{}\" and compatibility level \"{}\" in phase \"{}\" on side \"{}\"", mixinEnv.getVersion(), mixinEnv.getObfuscationContext(), MixinEnvironment.getCompatibilityLevel(), mixinEnv.getPhase(), mixinEnv.getSide());

				JvmArgumentManager.sendLoadDiagnostics();
			}, "initial logging & JVM arguments info", true);

			LoadTimer.time(() -> {
				final Path gameDir = platform.getGamePath();
				PathConstants.init(gameDir, platform::openBundledResource);
			}, "path/resource initialization", true);

			LoadTimer.time(NavMappingsManager::loadMappings, "loading mappings", true);
			LoadTimer.time(() -> platform.registerClientCommand(NavMappingsCommand::register), "registering the /navmappings command", true);
		}), "full load", false);

		if (JvmArgumentManager.getModArgument("ci.stopMinecraftAfterLoad")) {
			LOGGER.info("Stopping Minecraft client due to set \"cmd_delete.ci.stopMinecraftAfterLoad\" jvm property...");
			System.exit(0);
		}
	}
}
