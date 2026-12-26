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

import io.github.omegabird113.cmd_delete.config.fileio.PathConstants;
import io.github.omegabird113.cmd_delete.utils.LoggingManager;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.Assertions;
import org.slf4j.Logger;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.stream.Stream;

public final class TestLoader {
	private static final @NonNull Logger LOGGER = LoggingManager.getLoggerFor(TestLoader.class);
	private static final Path tempDir;
	private static final @NonNull IPlatform TEST_PLATFORM = new IPlatform() {
		@Override
		public @NonNull String getModVersion() {
			return "test";
		}

		@Override
		public @NonNull Path getGamePath() {
			return tempDir;
		}

		@Override
		public @NonNull URL openBundledResource(final @NonNull String path) throws IOException {
			final URL resource = TestLoader.class.getResource("/" + path);
			if (resource == null)
				throw new IOException("Missing resource: " + path);
			return resource;
		}

		@Override
		public <S extends SuggestionContext> void registerClientCommand(@NonNull ICommandRegistration<S> registration) {
		}

		@Contract(pure = true)
		@Override
		public @Nullable BiConsumer<SuggestionContext, Component> getFeedbackMethod() {
			return null;
		}

		@Override
		public @NonNull String getPlatformName() {
			return "Common Test Platform";
		}

		@Override
		public @NonNull Logger getPlatformLogger() {
			return LOGGER;
		}
	};
	private static volatile boolean initialized = false;

	static {
		try {
			tempDir = Files.createTempDirectory("cmd_delete_tests");
		} catch (final IOException e) {
			throw new ExceptionInInitializerError(e);
		}
	}

	private TestLoader() {
	}

	public static synchronized void setup() {
		if (initialized)
			return;
		Assertions.assertDoesNotThrow(() -> {
			CmdDeleteClient.setPlatform(TEST_PLATFORM);
			PathConstants.init(
					tempDir,
					TEST_PLATFORM::openBundledResource
			);
			LOGGER.info("Temp directory is {}", tempDir);
			try (Stream<Path> fis = Files.walk(Path.of(Objects.requireNonNull(TestLoader.class.getResource("/test_mappings")).toURI()))) {
				fis.filter(Files::isRegularFile).forEach((path) -> {
					try {
						Files.copy(path, tempDir.resolve("config/cmd_delete/mappings").resolve(path.getFileName()), StandardCopyOption.REPLACE_EXISTING);
					} catch (final IOException e) {
						throw new RuntimeException(e);
					}
				});
			}
		});
		initialized = true;
	}

	@AfterAll
	public static void afterAll() {
		try {
			Files.deleteIfExists(tempDir);
		} catch (final IOException e) {
			throw new RuntimeException(e);
		}
	}
}
