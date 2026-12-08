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

package io.github.omegabird113.cmd_delete.tests;

import io.github.omegabird113.cmd_delete.TestLoader;
import io.github.omegabird113.cmd_delete.config.fileio.PathConstants;
import io.github.omegabird113.cmd_delete.mappings.MappingsType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.net.URL;

public final class PathConstantsTest {
	@BeforeAll
	static void beforeAll() {
		TestLoader.setup();
	}

	@Test
	void resourceLocationsResolveTest() {
		final URL customResource = Assertions.assertDoesNotThrow(() -> PathConstants.getResourceTo(MappingsType.CUSTOM, "sample"));
		final URL builtinResource = Assertions.assertDoesNotThrow(() -> PathConstants.getResourceTo(MappingsType.BUILTIN, "mac"));
		Assertions.assertAll(
				() -> Assertions.assertEquals(".active_mappings", PathConstants.getActiveMappingsFilePath().getFileName().toString()),
				() -> Assertions.assertEquals("mappings", PathConstants.getMappingsJSONPath().getFileName().toString()),
				() -> Assertions.assertEquals("file", customResource.getProtocol()),
				() -> Assertions.assertEquals("sample.json", customResource.getPath().substring(customResource.getPath().lastIndexOf('/') + 1)),
				() -> Assertions.assertEquals("file", builtinResource.getProtocol()),
				() -> Assertions.assertEquals("mac.json", builtinResource.getPath().substring(builtinResource.getPath().lastIndexOf('/') + 1)),
				() -> Assertions.assertDoesNotThrow(() -> customResource.openStream().close()),
				() -> Assertions.assertDoesNotThrow(() -> builtinResource.openStream().close())
		);
	}
}
