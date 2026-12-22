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

import io.github.omegabird113.cmd_delete.utils.Base58;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;

public final class ShareCodeVersionOne implements IShareCode {
	@Override
	public int getEncodingVersion() {
		return 1;
	}

	@Override
	public @NonNull String of(final @NonNull String contents) throws IOException {
		return "CDS:"
				+ "EV" + getEncodingVersion() + ":"
				+ ShareCodeGenUtils.base58Encode(ShareCodeGenUtils.gzipEncode(contents))
				+ ":" + getChecksum(contents);
	}

	@Override
	public @NonNull String encodeMappings(final @NonNull String namespacedId) throws IOException {
		final String contents = ShareCodeGenUtils.collapseWhitespace(namespacedId);
		return of(contents);
	}

	@Override
	@Contract("_ -> new")
	public @NonNull String decodeCoreShareCode(final @NonNull String input) throws IOException {
		try (final ByteArrayInputStream bais = new ByteArrayInputStream(Base58.decode(input));
			 final GZIPInputStream gzip = new GZIPInputStream(bais)) {
			final byte[] bytes = gzip.readNBytes(ShareCodeGenUtils.COMPRESSED_TEXT_BYTES_THRESHOLD);
			if (bytes.length == ShareCodeGenUtils.COMPRESSED_TEXT_BYTES_THRESHOLD)
				throw new IOException("The sharecode provided was way too large! Sharecodes that decompress to 10mb or more are not allowed.");
			return new String(bytes, StandardCharsets.UTF_8);
		}
	}

	@Override
	public @NonNull String getChecksum(final @NonNull String contents) {
		return Long.toUnsignedString(ShareCodeGenUtils.getCRC32checksum(contents));
	}
}
