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

package io.github.omegabird113.cmd_delete.config.fileio;

import io.github.omegabird113.cmd_delete.config.data.MappingsIdResolutionUtils;
import io.github.omegabird113.cmd_delete.mappings.MappingsType;
import io.github.omegabird113.cmd_delete.utils.LoggingManager;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Path;

public final class PathConstants {
	private static final @NonNull Logger LOGGER = LoggingManager.getLoggerFor(PathConstants.class);

	private static @Nullable ResourceResolver resourceResolver;
	private static @Nullable Path activeMappingsFilePath;
	private static @Nullable Path mappingsJSONPath;
	private static boolean initialized = false;

	private PathConstants() {
	}

	public static void init(final @NonNull Path gamePath, final @NonNull ResourceResolver resourceResolver) {
		if (initialized)
			throw new IllegalStateException("PathConstants info has already been initialized");

		PathConstants.resourceResolver = resourceResolver;
		PathConstants.activeMappingsFilePath = gamePath.resolve("config/cmd_delete/.active_mappings");
		PathConstants.mappingsJSONPath = gamePath.resolve("config/cmd_delete/mappings/");

		MappingsJSONManager.tryMakeConfigFiles();
		LoggingManager.debugLog(LOGGER, "Initialized paths locations for the mod... (mappingsJSONPath=\"{}\", activeMappingsFilePath=\"{}\", gamePath=\"{}\")", PathConstants.mappingsJSONPath, PathConstants.activeMappingsFilePath, gamePath);

		initialized = true;
	}

	public static @NonNull Path getActiveMappingsFilePath() {
		if (activeMappingsFilePath == null)
			throw new IllegalStateException("Active mappings file path has not been set");
		return activeMappingsFilePath;
	}

	public static @NonNull Path getMappingsJSONPath() {
		if (mappingsJSONPath == null)
			throw new IllegalStateException("Mappings JSON path has not been set");
		return mappingsJSONPath;
	}

	public static @NonNull URL getResourceTo(final @NonNull MappingsType mappingsType, final @NonNull String id) throws IOException {
		if (mappingsType == MappingsType.CUSTOM)
			return getMappingsJSONPath().resolve(id + ".json").toUri().toURL();
		if (resourceResolver == null)
			throw new IllegalStateException("Resource resolver has not been set");
		return resourceResolver.resolve("mappings/" + id + ".json");
	}

	public static @NonNull URL getResourceTo(final @NonNull String namespacedId) throws IOException {
		return getResourceTo(
				MappingsIdResolutionUtils.resolveType(namespacedId),
				MappingsIdResolutionUtils.removeNamespaceFromId(namespacedId)
		);
	}

	@FunctionalInterface
	public interface ResourceResolver {
		@NonNull URL resolve(@NonNull String path) throws IOException;
	}
}
