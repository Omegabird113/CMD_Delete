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

package io.github.omegabird113.cmd_delete.utils;

import io.github.omegabird113.cmd_delete.CmdDeleteClient;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;

public final class JvmArgumentManager {
	public static final boolean CRASHING_ALLOWED = !getModArgument("forcePreventMinecraftCrashes");
	public static final boolean FORCE_PREVENT_OVERRIDE_MODE = getModArgument("forcePreventOverrideMode");
	public static final boolean VERBOSE_LOGGING_ALLOWED = getModArgument("allowVerboseLogs");
	private static final @NonNull Logger LOGGER = LoggingManager.getLoggerFor(JvmArgumentManager.class);

	private JvmArgumentManager() {
	}

	public static boolean getModArgument(final @NonNull String modid, final @NonNull String argumentName) {
		return Boolean.getBoolean(modid + "." + argumentName);
	}

	public static boolean getModArgument(final @NonNull String argumentName) {
		return getModArgument(CmdDeleteClient.MODID, argumentName);
	}

	public static void sendLoadDiagnostics() {
		if (VERBOSE_LOGGING_ALLOWED)
			LoggingManager.debugLog(LOGGER, "LoggingManager initialized. Verbose logging is enabled with the \"cmd_delete.allowVerboseLogs\" JVM argument... This means messages from TRACE and DEBUG levels will be bumped to INFO for users to be able to reasonably see these detailed messages in their latest.log file for bug reports without messing with Log4j configurations and/or downloading third-party launchers.");
		else
			LoggingManager.debugLog(LOGGER, "LoggingManager initialized. Verbose logging is disabled. If you're debugging, consider setting the \"cmd_delete.allowVerboseLogs\" JVM argument to true...");

		if (FORCE_PREVENT_OVERRIDE_MODE)
			LOGGER.warn("Override mode is not allowed for any mappings set due to the \"cmd_delete.forcePreventOverrideMode\" JVM property being set to true. This prevents any mappings set from using override actions even if it enables the Feature Flag. This mode is not recommended unless you are actively troubleshooting an issue with override mode.");

		if (!CRASHING_ALLOWED)
			LOGGER.warn("CMD + Delete is not allowed to crash Minecraft in this environment if it enters an invalid/irrecoverable state due to a JVM property (\"cmd_delete.forcePreventMinecraftCrashes\"). This means you may experience undefined behavior or the mod not working in the event that something goes terribly wrong.");
		else
			LoggingManager.debugLog(LOGGER, "Crashing is allowed in this environment. This can be prevented with the \"cmd_delete.forcePreventMinecraftCrashes\" JVM property if needed, though setting that property is not recommended.");
	}
}
