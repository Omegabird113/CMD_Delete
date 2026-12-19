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

import org.jspecify.annotations.NonNull;

import java.nio.charset.StandardCharsets;

public final class Base58 {
	private static final byte[] ALPHABET = "123456789ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz".getBytes(StandardCharsets.US_ASCII);
	private static final int[] INDEXES = new int[128];

	static {
		java.util.Arrays.fill(INDEXES, -1);
		for (int i = 0; i < ALPHABET.length; i++)
			INDEXES[ALPHABET[i]] = i;
	}

	private Base58() {
	}

	public static byte @NonNull [] encode(final byte @NonNull [] input) {
		if (input.length == 0)
			return new byte[0];

		final byte[] copy = input.clone();
		int zeros = 0;
		while (zeros < copy.length && copy[zeros] == 0)
			zeros++;

		final byte[] encoded = new byte[copy.length * 2];
		int outputStart = encoded.length;
		int inputStart = zeros;
		while (inputStart < copy.length) {
			final int remainder = divmod(copy, inputStart, 256, 58);
			if (copy[inputStart] == 0)
				inputStart++;
			encoded[--outputStart] = ALPHABET[remainder];
		}

		while (outputStart < encoded.length && encoded[outputStart] == ALPHABET[0])
			outputStart++;
		while (zeros-- > 0)
			encoded[--outputStart] = ALPHABET[0];

		return java.util.Arrays.copyOfRange(encoded, outputStart, encoded.length);
	}

	public static byte @NonNull [] decode(final @NonNull String input) {
		if (input.isEmpty())
			return new byte[0];

		final byte[] decoded = new byte[input.length()];
		for (int i = 0; i < input.length(); i++) {
			final char character = input.charAt(i);
			if (character >= INDEXES.length || INDEXES[character] < 0)
				throw new IllegalArgumentException("Invalid Base58 character: " + character);
			decoded[i] = (byte) INDEXES[character];
		}

		int zeros = 0;
		while (zeros < decoded.length && decoded[zeros] == 0)
			zeros++;

		final byte[] output = new byte[input.length()];
		int outputStart = output.length;
		int inputStart = zeros;
		while (inputStart < decoded.length) {
			final int remainder = divmod(decoded, inputStart, 58, 256);
			if (decoded[inputStart] == 0)
				inputStart++;
			output[--outputStart] = (byte) remainder;
		}

		while (outputStart < output.length && output[outputStart] == 0)
			outputStart++;
		final byte[] result = new byte[output.length - outputStart + zeros];
		System.arraycopy(output, outputStart, result, zeros, result.length - zeros);
		return result;
	}

	private static int divmod(final byte @NonNull [] number, final int firstDigit, final int base, final int divisor) {
		int remainder = 0;
		for (int i = firstDigit; i < number.length; i++) {
			final int value = remainder * base + (number[i] & 0xFF);
			number[i] = (byte) (value / divisor);
			remainder = value % divisor;
		}
		return remainder;
	}
}
