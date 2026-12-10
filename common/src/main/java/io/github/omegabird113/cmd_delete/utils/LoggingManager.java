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
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class LoggingManager {
	private LoggingManager() {
	}

	@Contract("_, _ -> new")
	public static @NonNull Logger getLoggerFor(final @NonNull String modid, final @NonNull Class<?> clazz) {
		return LoggerFactory.getLogger(modid + "/" + clazz.getSimpleName());
	}

	@Contract("_ -> new")
	public static @NonNull Logger getLoggerFor(final @NonNull Class<?> clazz) {
		return getLoggerFor(CmdDeleteClient.MODID, clazz);
	}

	@Contract("_, _ -> new")
	public static @NonNull Logger getLoggerFor(final @NonNull String modid, final @NonNull Object o) {
		return LoggerFactory.getLogger(modid + "/" + o.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(o)));
	}

	@Contract("_ -> new")
	public static @NonNull Logger getLoggerFor(final @NonNull Object o) {
		return getLoggerFor(CmdDeleteClient.MODID, o);
	}

	public static void traceLog(final @NonNull Logger logger, final @NonNull String format, final Object... args) {
		if (JvmArgumentManager.VERBOSE_LOGGING_ALLOWED)
			//noinspection StringConcatenationArgumentToLogCall
			logger.info("[VERBOSE/TRACE]: " + format, args);
		else
			logger.trace(format, args);
	}

	public static void debugLog(final @NonNull Logger logger, final @NonNull String format, final Object... args) {
		if (JvmArgumentManager.VERBOSE_LOGGING_ALLOWED)
			//noinspection StringConcatenationArgumentToLogCall
			logger.info("[VERBOSE/DEBUG]: " + format, args);
		else
			logger.debug(format, args);
	}
}
