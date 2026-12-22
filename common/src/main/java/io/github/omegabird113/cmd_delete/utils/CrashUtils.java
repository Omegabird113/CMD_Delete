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
import io.github.omegabird113.cmd_delete.mappings.NavMappingsManager;
import net.minecraft.CrashReport;
import net.minecraft.client.Minecraft;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import java.util.function.Supplier;

public final class CrashUtils {
	private static final @NonNull Logger LOGGER = LoggingManager.getLoggerFor(CrashUtils.class);

	private CrashUtils() {
	}

	public static <T> @Nullable T crashMinecraftOnException(final @NonNull Supplier<T> supplier) {
		try {
			return supplier.get();
		} catch (final Exception e) {
			tryCrashMinecraft(e);
			return null;
		}
	}

	public static void crashMinecraftOnException(final @NonNull Runnable runnable) {
		try {
			runnable.run();
		} catch (final Exception e) {
			tryCrashMinecraft(e);
		}
	}

	public static void tryCrashMinecraft(final @NonNull Throwable e) {
		if (JvmArgumentManager.CRASHING_ALLOWED) {
			LOGGER.error("A fatal error occurred and CMD + Delete must initiate a game crash...\nThe mappings state is:\n{}\nand the exception that occurred is:",
					NavMappingsManager.getOptionalMappingsState().orElse(null),
					e
			);
			Minecraft.getInstance().emergencySaveAndCrash(CrashReport.forThrowable(e, "CMD + Delete encountered an irrecoverable exception. Please report this at: " + CmdDeleteClient.ISSUE_TRACKER_URL_STRING));
		} else
			LOGGER.error("A fatal error occurred, and CMD + Delete was prevented from crashing...");
	}
}
