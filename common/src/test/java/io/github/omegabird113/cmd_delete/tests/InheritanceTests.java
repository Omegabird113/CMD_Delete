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
import io.github.omegabird113.cmd_delete.TestRandomnessUtils;
import io.github.omegabird113.cmd_delete.actions.NavAction;
import io.github.omegabird113.cmd_delete.config.data.FeatureFlags;
import io.github.omegabird113.cmd_delete.config.data.KeyCombo;
import io.github.omegabird113.cmd_delete.config.data.MappingsRegistry;
import io.github.omegabird113.cmd_delete.config.fileio.MappingsInheritanceManager;
import io.github.omegabird113.cmd_delete.mappings.NavMappings;
import io.github.omegabird113.cmd_delete.utils.LoggingManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class InheritanceTests {
	private static final Logger LOGGER = LoggingManager.getLoggerFor(InheritanceTests.class);

	@BeforeAll
	static void beforeAll() {
		TestLoader.setup();
	}

	@Test
	void featureFlagsMergeTest() {
		FeatureFlags ff = new FeatureFlags(null, null, null);
		final FeatureFlags[] featureFlags = new FeatureFlags[TestRandomnessUtils.RANDOM.nextInt(50, 150)];
		for (int i = 0; i < featureFlags.length; i++) {
			featureFlags[i] = TestRandomnessUtils.nextRandFeatureFlags();

			final FeatureFlags beforeMergeParent = ff;
			final FeatureFlags beforeMergeChild = featureFlags[i];

			ff = MappingsInheritanceManager.mergeFeatureFlags(ff, featureFlags[i]);
			LOGGER.info("{} - Merged {} into {}", i, beforeMergeChild, beforeMergeParent);

			final Boolean expected1 = beforeMergeChild.overrideVanillaNavigation() != null
					? beforeMergeChild.overrideVanillaNavigation()
					: beforeMergeParent.overrideVanillaNavigation();
			Assertions.assertEquals(expected1, ff.overrideVanillaNavigation());

			final Boolean expected2 = beforeMergeChild.crossLineSignMovement() != null
					? beforeMergeChild.crossLineSignMovement()
					: beforeMergeParent.crossLineSignMovement();
			Assertions.assertEquals(expected2, ff.crossLineSignMovement());
		}
	}

	@Test
	void childValuesOverrideParentValuesAndNullInherits() {
		final FeatureFlags parent = new FeatureFlags(true, false, true);
		final FeatureFlags child = new FeatureFlags(null, true, null);

		Assertions.assertEquals(
				new FeatureFlags(true, true, true),
				MappingsInheritanceManager.mergeFeatureFlags(parent, child)
		);
	}

	@Test
	void mergeAppliesDisabledEntriesBeforeChildEntries() {
		final KeyCombo sharedKey = new KeyCombo(1, false, false, false, false);
		final KeyCombo disabledKey = new KeyCombo(2, false, false, false, false);
		final KeyCombo childKey = new KeyCombo(3, false, false, false, false);
		final MappingsRegistry parent = new MappingsRegistry(
				Map.of(sharedKey, NavAction.NAV_LINE_LEFT, disabledKey, NavAction.NAV_LINE_RIGHT),
				null,
				List.of(),
				new FeatureFlags(false, false, false),
				"",
				"parent",
				"author",
				"description",
				"1",
				"parent",
				"license",
				"credits"
		);
		final MappingsRegistry child = new MappingsRegistry(
				Map.of(sharedKey, NavAction.NAV_LINE_RIGHT, childKey, NavAction.NAV_TEXT_START),
				Map.of(sharedKey, NavAction.NAV_LINE_LEFT, disabledKey, NavAction.NAV_LINE_RIGHT),
				List.of(),
				new FeatureFlags(null, null, null),
				"",
				"child",
				"author",
				"description",
				"1",
				"child",
				"license",
				"credits"
		);

		final MappingsRegistry merged = MappingsInheritanceManager.merge(List.of(parent, child));

		Assertions.assertAll(
				() -> Assertions.assertEquals(NavAction.NAV_LINE_RIGHT, merged.get(sharedKey)),
				() -> Assertions.assertEquals(NavAction.NAV_TEXT_START, merged.get(childKey)),
				() -> Assertions.assertNull(merged.get(disabledKey)),
				() -> Assertions.assertEquals("child", merged.id()),
				() -> Assertions.assertEquals(new FeatureFlags(false, false, false), merged.featureFlags())
		);
	}

	@Test
	void inheritanceMergeMappingsStressTest() { // HUGE but takes <1 second & is a great stress test
		final int n1 = TestRandomnessUtils.RANDOM.nextInt(4000, 6501);
		final MappingsRegistry[] mappingsRegistries = new MappingsRegistry[n1];
		for (int i = 0; i < n1; i++)
			mappingsRegistries[i] = TestRandomnessUtils.genRandomRegistry();

		LOGGER.info("Generated to-merge list of {} mappings registries", n1);
		final MappingsRegistry mr = MappingsInheritanceManager.merge(List.of(mappingsRegistries));

		final NavMappings mappings = new NavMappings(mr);
		LOGGER.info("Merged mappings registries into one of size: {}, hashCode: {}, and with coverage: {}", mr.getSize(), mr.hashCode(), mappings.getCoverage());
		Assertions.assertEquals(1.0f, mappings.getCoverage(), 0.0001f);

		Assertions.assertNotNull(mr);
		Assertions.assertNotNull(mappings);

		Assertions.assertNotNull(mr.name());
		Assertions.assertFalse(mr.name().isBlank());
		Assertions.assertNotNull(mr.version());
		Assertions.assertFalse(mr.version().isBlank());
		Assertions.assertNotNull(mr.description());
		Assertions.assertFalse(mr.description().isBlank());
		Assertions.assertNotNull(mr.author());
		Assertions.assertFalse(mr.author().isBlank());

		Assertions.assertNotNull(mr.featureFlags());
		Assertions.assertNotNull(mr.featureFlags().overrideVanillaNavigation());
		Assertions.assertNotNull(mr.featureFlags().crossLineSignMovement());
		Assertions.assertNotNull(mr.systems());

		final int n2 = TestRandomnessUtils.RANDOM.nextInt(8000, 12001);
		LOGGER.info("Testing {} NavAction lookups in generated mappings", n2);
		for (int i = 0; i < n2; i++) {
			final KeyCombo rkey = TestRandomnessUtils.genRandomKeyCombo();
			final NavAction na = mappings.getAction(rkey);
			Assertions.assertNotNull(na);
			if (!Objects.requireNonNullElse(mr.get(rkey), NavAction.NONE).overrideMode() || mr.featureFlags().overrideVanillaNavigation())
				Assertions.assertEquals(
						Objects.requireNonNullElse(mr.get(rkey), NavAction.NONE),
						na,
						"Expected key " + mr.get(rkey) + " was not provided, instead " + na.name() + ", for " + rkey + " which " + (na.overrideMode() ? "is" : "is not") + " an override action with override mode " + mr.featureFlags().overrideVanillaNavigation()
				);
			else
				Assertions.assertEquals(NavAction.NONE, na);
		}
	}
}
