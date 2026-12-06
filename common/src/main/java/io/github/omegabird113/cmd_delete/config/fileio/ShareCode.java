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

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import io.github.omegabird113.cmd_delete.CmdDeleteClient;
import io.github.omegabird113.cmd_delete.config.data.MappingsIdResolutionUtils;
import org.apache.commons.codec.binary.Base58;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.InputStreamReader;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.zip.CRC32;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public final class ShareCode {
	public static final @NonNull Base58 BASE_58 = new Base58();
	public static final int COMPRESSED_TEXT_BYTES_THRESHOLD = 10_000_000; // 10 mb

	private ShareCode() {
	}

	public static @NonNull String collapseWhitespace(final @NonNull InputStream stream) throws IOException {
		try (final Reader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
			final JsonElement json = JsonParser.parseReader(reader);
			return CmdDeleteClient.GSON.toJson(json);
		}
	}

	public static @NonNull String collapseWhitespace(final @NonNull URL resource) throws IOException {
		return collapseWhitespace(resource.openStream());
	}

	public static @NonNull String collapseWhitespace(final @NonNull String namespacedId) throws IOException {
		return collapseWhitespace(PathConstants.getResourceTo(
				MappingsIdResolutionUtils.resolveType(namespacedId),
				MappingsIdResolutionUtils.removeNamespaceFromId(namespacedId)
		));
	}

	@Contract("_ -> new")
	public static @NonNull String compressAndBase58Encode(final @NonNull String contents) throws IOException {
		final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		try (GZIPOutputStream gzip = new GZIPOutputStream(byteArrayOutputStream)) {
			gzip.write(contents.getBytes(StandardCharsets.UTF_8));
		}
		return new String(BASE_58.encode(byteArrayOutputStream.toByteArray()), StandardCharsets.UTF_8);
	}

	public static long genCRC32checksum(final @NonNull String contents) {
		byte[] bytes = contents.getBytes(StandardCharsets.UTF_8);
		final CRC32 crc32 = new CRC32();
		crc32.update(bytes, 0, bytes.length);
		return crc32.getValue();
	}

	public static @NonNull String of(final @NonNull String contents) throws IOException {
		return "CDS:"
				+ "EV" + CmdDeleteClient.SHARECODE_FORMAT_VERSION + ":"
				+ compressAndBase58Encode(contents) + ":"
				+ genCRC32checksum(contents);
	}

	public static @NonNull String encode(final @NonNull String namespacedId) throws IOException {
		final String contents = collapseWhitespace(namespacedId);
		return of(contents);
	}

	@Contract("_ -> new")
	public static @NonNull String decodeCoreShareCode(final @NonNull String input) throws IOException {
		try (final ByteArrayInputStream bais = new ByteArrayInputStream(BASE_58.decode(input));
			 final GZIPInputStream gzip = new GZIPInputStream(bais)) {
			final byte[] bytes = gzip.readNBytes(COMPRESSED_TEXT_BYTES_THRESHOLD);
			if (bytes.length == COMPRESSED_TEXT_BYTES_THRESHOLD)
				throw new IOException("The sharecode provided was way too large! Sharecodes that decompress to 10mb or more are not allowed.");
			return new String(bytes, StandardCharsets.UTF_8);
		}
	}

	@Contract("_ -> new")
	public static @NonNull String @NonNull [] getShareCodeStringArray(final @NonNull String shareCode) {
		final String[] split = shareCode.split(":");

		if (split.length != 4)
			throw new IllegalArgumentException("Invalid share code (Wrong length): " + shareCode);
		if (!Objects.equals(split[0].toUpperCase(Locale.ROOT), "CDS"))
			throw new IllegalArgumentException("Invalid share code (Not CDS pre-fixed): " + shareCode);
		if (!Objects.equals(split[1].toUpperCase(Locale.ROOT), "EV" + CmdDeleteClient.SHARECODE_FORMAT_VERSION))
			throw new IllegalArgumentException("Invalid share code (Incorrect format version): " + shareCode);

		return split;
	}

	public static @NonNull String decode(final @NonNull String shareCode) {
		final String[] split = getShareCodeStringArray(shareCode);

		String coreDecoded;
		try {
			coreDecoded = decodeCoreShareCode(split[2]);
		} catch (IOException e) {
			throw new IllegalArgumentException("Invalid share code (Failed to decode core): " + shareCode, e);
		}

		final long actualChecksum = genCRC32checksum(coreDecoded);
		long expectedChecksum;
		try {
			expectedChecksum = Long.parseLong(split[3]);
		} catch (Exception e) {
			throw new IllegalArgumentException("Invalid share code (Invalid checksum): " + shareCode, e);
		}

		if (actualChecksum != expectedChecksum)
			throw new IllegalArgumentException("Invalid share code (Checksum mismatch): " + shareCode);

		MappingsJSONDeserializer.validateMappingsString(coreDecoded);

		return coreDecoded;
	}
}
