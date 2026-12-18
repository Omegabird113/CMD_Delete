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

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import io.github.omegabird113.cmd_delete.CmdDeleteClient;
import io.github.omegabird113.cmd_delete.config.data.MappingsIdResolutionUtils;
import io.github.omegabird113.cmd_delete.config.fileio.PathConstants;
import io.github.omegabird113.cmd_delete.utils.Base58;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import java.io.*;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.HexFormat;
import java.util.zip.CRC32;
import java.util.zip.GZIPOutputStream;

public final class ShareCodeGenUtils {
	public static final @NonNull Base58 BASE_58 = new Base58();
	public static final int COMPRESSED_TEXT_BYTES_THRESHOLD = 10_000_000; // 10 mb

	private ShareCodeGenUtils() {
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
		return collapseWhitespace(PathConstants.getResource(
				MappingsIdResolutionUtils.resolveType(namespacedId),
				MappingsIdResolutionUtils.removeNamespaceFromId(namespacedId)
		));
	}

	@Contract("_ -> new")
	public static @NonNull ByteArrayOutputStream gzipEncode(final @NonNull String contents) throws IOException {
		final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		try (GZIPOutputStream gzip = new GZIPOutputStream(byteArrayOutputStream)) {
			gzip.write(contents.getBytes(StandardCharsets.UTF_8));
		}
		return byteArrayOutputStream;
	}

	@Contract("_ -> new")
	public static @NonNull String base58Encode(final @NonNull ByteArrayOutputStream byteArrayOutputStream) {
		return new String(BASE_58.encode(byteArrayOutputStream.toByteArray()), StandardCharsets.UTF_8);
	}

	@Contract("_ -> new")
	public static @NonNull String base64URLEncode(final @NonNull ByteArrayOutputStream byteArrayOutputStream) {
		return Base64.getUrlEncoder().withoutPadding().encodeToString(byteArrayOutputStream.toByteArray());
	}

	public static long getCRC32checksum(final @NonNull String contents) {
		byte[] bytes = contents.getBytes(StandardCharsets.UTF_8);
		final CRC32 crc32 = new CRC32();
		crc32.update(bytes, 0, bytes.length);
		return crc32.getValue();
	}

	public static @NonNull String get224BitSHA3checksum(final @NonNull String contents) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA3-224");
			return HexFormat.of().formatHex(digest.digest(contents.getBytes(StandardCharsets.UTF_8)));
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA3-224 unavailable", e);
		}
	}
}
