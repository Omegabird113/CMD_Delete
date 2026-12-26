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

package io.github.omegabird113.cmd_delete.config.data.sharecode;

import io.github.omegabird113.cmd_delete.VersionConstants;
import io.github.omegabird113.cmd_delete.config.fileio.MappingsJSONDeserializer;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import java.io.IOException;
import java.util.Locale;
import java.util.Objects;

public interface IShareCode {
	@Contract("_ -> new")
	static @NonNull String @NonNull [] getShareCodeStringParts(final @NonNull String shareCode) {
		final String[] split = shareCode.split(":");

		if (split.length != 4)
			throw new IllegalArgumentException("Invalid share code (Wrong length): " + shareCode);
		if (!Objects.equals(split[0].toUpperCase(Locale.ROOT), "CDS"))
			throw new IllegalArgumentException("Invalid share code (Not CDS pre-fixed): " + shareCode);

		final int version = Integer.parseInt(split[1].toUpperCase(Locale.ROOT).replaceFirst("EV", ""));
		if (version < VersionConstants.MINIMUM_SHARECODE_FORMAT_VERSION || version > VersionConstants.CURRENT_SHARECODE_FORMAT_VERSION)
			throw new IllegalArgumentException("Invalid share code (Incorrect format version): " + shareCode);

		return split;
	}

	static @NonNull String decode(final @NonNull String shareCode) {
		final String[] split = getShareCodeStringParts(shareCode);

		final IShareCode instance = getVersionInstance(Integer.parseInt(split[1].replaceFirst("EV", "")));

		String coreDecoded;
		try {
			coreDecoded = instance.decodeCoreShareCode(split[2]);
		} catch (final IOException e) {
			throw new IllegalArgumentException("Invalid share code (Failed to decode core): " + shareCode, e);
		}

		final String actualChecksum = instance.getChecksum(coreDecoded);
		String expectedChecksum;
		try {
			expectedChecksum = split[3];
		} catch (final Exception e) {
			throw new IllegalArgumentException("Invalid share code (Invalid checksum): " + shareCode, e);
		}

		if (!actualChecksum.equals(expectedChecksum))
			throw new IllegalArgumentException("Invalid share code (Checksum mismatch): " + shareCode);

		MappingsJSONDeserializer.validateMappingsFromContents(coreDecoded);

		return coreDecoded;
	}

	static @NonNull IShareCode getVersionInstance(final int version) {
		if (version == 2)
			return new ShareCodeVersionTwo();
		else if (version == 1)
			return new ShareCodeVersionOne();
		else
			throw new IllegalArgumentException("Unsupported share code version: " + version);
	}

	static @NonNull IShareCode getDefaultVersionInstance() {
		return getVersionInstance(VersionConstants.CURRENT_SHARECODE_FORMAT_VERSION);
	}

	int getEncodingVersion();

	@NonNull String of(final @NonNull String contents) throws IOException;

	@NonNull String encodeMappings(final @NonNull String namespacedId) throws IOException;

	@NonNull String decodeCoreShareCode(final @NonNull String input) throws IOException;

	@NonNull String getChecksum(final @NonNull String contents);
}
