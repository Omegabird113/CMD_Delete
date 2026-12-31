# Changelog

This is a collection of all historical CMD + Delete changelogs for every release of the mod. Note that some release
notes were retroactively added and the formatting was retroactively changed in some versions to fix typos and other
issues and make inter-version formatting more consistent.

### 1.6.0a

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.6.0a%2Bmc1.20) on December 31st, 2026.

Changes:

- Fixed an issue on Minecraft `1.20`-`1.20.1` where the mod would crash due to using methods that did not exist in a
  mixin. This was caused by a regression when backporting 1.5.0 to the `1.20` branch
  ([#88](https://github.com/Omegabird113/CMD_Delete/issues/88)).

Release notes:

- This version is only available for the `1.20`-`1.20.1` branch.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.6.0+mc1.20...1.6.0a+mc1.20

### 1.6.0

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.6.0%2Bmc26.4) on December 22nd, 2026.

Changes:

- Added support for Minecraft `26.4` and `26.4.1`.
- **Removed support for mappings format versions `2`, `3`, and `4`**. This forces all users to migrate to the latest
- Update the Sharecode Encoding Version to `2`, with the following changes:
	- **Encoding Version `1` sharecodes still can be decoded, allows for backwards compatibility**.
	- The main payload now uses `base64url` encoding with no padding, instead of `base58`.
	- The checksum now uses the `SHA3-224` hashing algorithm, instead of `CRC32`.
	  mappings format version `5`. This was done to reduce parser complexity and the required maintenance effort.
- Added the `/navmappings validate <type> <id>` sub-command which allows users to check if custom or builtin mappings
  are valid without loading them.
- The NeoForge build no longer makes a temporary directory with copies of builtin mappings on each load. This is due to
  internal mod change where mappings are loaded through URLs instead of file paths internally.
- Set the GSON parser to strict mode, which prevents a lot of weird JSON parsing issues.
- Reduce JAR size & dependencies by using a custom Base58 implementation.
- Added the `/navmappings debug dumpPathToMappings <namespacedId>` sub-command.
- Added the `/navmappings debug dumpPlatform` sub-command.
- Added the `/navmappings debug sendCrowdinLink` sub-command.
- Added the `/navmappings debug dumpDefaultMappingsId` sub-command.
- Added the `/navmappings debug generateShareCodeOfMappings <version> <namespacedId>` sub-command.
- Added a `version` parameter to the `/navmappings debug generateShareCodeOfText` sub-command, which allows for
  generating sharecodes of different encoding versions.
- Marked the mod as breakingly incompatible with
  the [Better Selection](https://modrinth.com/mod/better-selection/versions?page=2)
  and [macOS fixes](https://www.curseforge.com/minecraft/mc-mods/macos-fixes) mods.
- Added the changelog to the root of all JARs and the licenses to the Common JAR.
- Added the `README.md` file to all JARs.
- Improve some thread-safety and error handling for the mod.
- Internal code improvements.

Changes since RC 1:

- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0+mc26.3...1.6.0+mc26.4

### 1.6.0 Release Candidate 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.6.0-rc.1%2Bmc26.4) on December 18th, 2026.

Changes:

- Added support for Minecraft 26.4.1.
- Set the GSON parser to strict mode, which prevents a lot of weird JSON parsing issues.
- Reduce JAR size & dependencies by using a custom Base58 implementation.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.6.0-beta.3+mc26.4...1.6.0-rc.1+mc26.4

### 1.6.0 Beta 3

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.6.0-beta.3%2Bmc26.4) on December 12th, 2026.

Changes:

- Update the Sharecode Encoding Version to `2`, with the following changes:
	- **Encoding Version `1` sharecodes still can be decoded, allows for backwards compatibility**.
	- The main payload now uses `base64url` encoding with no padding, instead of `base58`.
	- The checksum now uses the `SHA3-224` hashing algorithm, instead of `CRC32`.
- Added the `/navmappings debug sendCrowdinLink` sub-command.
- Added the `/navmappings debug dumpDefaultMappingsId` sub-command.
- Added the `/navmappings debug generateShareCodeOfMappings <version> <namespacedId>` sub-command.
- Added a `version` parameter to the `/navmappings debug generateShareCodeOfText` sub-command, which allows for
  generating sharecodes of different encoding versions.
- Added the `README.md` file to all JARs.
- Improve some thread-safety and error handling for the mod.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.6.0-beta.2+mc26.4...1.6.0-beta.3+mc26.4

### 1.6.0 Beta 2

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.6.0-beta.2%2Bmc26.4) on December 8th, 2026.

Changes:

- Added support for Minecraft 26.4.
- The NeoForge build no longer makes a temporary directory with copies of builtin mappings on each load. This is due to
  an internal mod change where mappings are loaded through URLs instead of file paths internally.
- Added the changelog to the root of all JARs and the licenses to the Common JAR.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.6.0-beta.1+mc26.3...1.6.0-beta.2+mc26.4

### 1.6.0 Beta 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.6.0-beta.1%2Bmc26.3) on November 28th, 2026.

Changes:

- **Removed support for mappings format versions `2`, `3`, and `4`**. This forces all users to migrate to the latest
  mappings format version `5`. This was done to reduce parser complexity and the required maintenance effort.
- Added the `/navmappings validate <type> <id>` sub-command which allows users to check if custom or builtin mappings
  are valid without loading them.
- Marked the mod as breakingly incompatible with
  the [Better Selection](https://modrinth.com/mod/better-selection/versions?page=2)
  and [macOS fixes](https://www.curseforge.com/minecraft/mc-mods/macos-fixes) mods.
- Added the `/navmappings debug dumpPathToMappings <namespacedId>` sub-command.
- Added the `/navmappings debug dumpPlatform` sub-command.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0+mc26.3...1.6.0-beta.1+mc26.3

### 1.5.0a

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.5.0a%2Bmc1.21.11) on November 22nd, 2026.

Changes:

- Fix [#70](https://github.com/Omegabird113/CMD_Delete/issues/70): a crash on obfuscated Minecraft versions on the
  Fabric builds due to the mod jar not being properly remapped after the multiplatform architecture rewrite.

Release notes:

- This version is not available for the primary (26.3) build of the mod or the 26.1-26.2 backport build.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0+mc1.21.11...1.5.0a+mc1.21.11

### 1.5.0

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.5.0%2Bmc26.3) on November 20th, 2026.

Changes:

- CMD + Delete is now based on a multiplatform architecture with a new NeoForge/Forge build.
- Increased the Mappings format version to `5`, which:
	- Does not break compatibility this time, **because fv 2, 3, and 4 mappings still load**.
	- Added support for the new optional `meta.credits` and `meta.license` fields.
	- Case/whitespace normalization is no longer applied to strings in JSONs outside strict mode.
	- The `f25` keyname throws an exception now.
- Added documentation (with its own [website](https://omegabird113.github.io/CMD_Delete/)) for CMD + Delete.
- Updated the main branch to Minecraft 26.3.
- Added a `/navmappings debug sendDocsLink` sub-command.
- Added a `/navmappings debug sendIssuesLink` sub-command.
- Add a `/navmappings debug generateShareCodeOfText` sub-command.
- Add machine-translated [Crowdin translations](https://crowdin.com/project/cmd-delete-mcmod).
- Use `win` instead of `sup` for more native terminology in KeyCombo names on Windows.
- Added a new `builtin:vanilla` mappings set.
- Added a `nativeStyleWordBoundaries` feature flag that allows support for using native OS style detection of where word
  boundaries are.
- Mappings should now always be sorted in alphabetical order when listed.
- Improve logging and fix some issues with inaccurate logging.
- Fixed an exploit where there was no maximum cap on how much data Gzip would decompress from a sharecode which allowed
  Zip Bombs to be possible.
- Improve the experience of using sharecodes by validating the mappings they represent fully when they are imported.
  This means it will error early on invalid mappings in sharecodes instead of erroring when first activating imported
  mappings.
- Internal code improvements.

Release notes:

- This version was affected by a bug on its Fabric `1.21.11` and earlier builds where the mod wasn’t re-mapped for
  obfuscated Minecraft properly and therefore would not load in a production Minecraft environment on those backport
  versions.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.3a+mc26.1...1.5.0+mc26.3

### 1.5.0 Release Candidate 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.5.0-rc.1%2Bmc26.3) on November 15th, 2026.

Changes:

- Fixed an exploit where there was no maximum cap on how much data GZip would decompress from a sharecode which allowed
  Zip Bombs to be possible.
- Improve the experience of using sharecodes by validating the mappings they represent fully when they are imported.
  This means it will error early on invalid mappings in sharecodes instead of erroring when first activating imported
  mappings.
- Added the `/navmappings debug generateShareCodeOfText` sub-command.
- Internal code improvements.

Release notes:

- This version was affected by a bug on its Fabric `1.21.11` and earlier builds where the mod wasn’t re-mapped for
  obfuscated Minecraft properly and therefore would not load in a production Minecraft environment on those backport
  versions

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0-beta.4+mc26.3...1.5.0-rc.1+mc26.3

### 1.5.0 Beta 4

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.5.0-beta.4%2Bmc26.3) on October 17th, 2026.

Changes:

- Added a new `builtin:vanilla` mappings set.
- Added a `nativeStyleWordBoundaries` feature flag that allows support for using native OS style detection of where word
  boundaries are.
- Mappings should now always be sorted in alphabetical order when listed.
- Improve logging and fix some issues with inaccurate logging.
- Internal code improvements.

Release notes:

- This version was affected by a bug on its Fabric `1.21.11` and earlier builds where the mod wasn’t re-mapped for
  obfuscated Minecraft properly and therefore would not load in a production Minecraft environment on those backport
  versions

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0-beta.3+mc26.3...1.5.0-beta.4+mc26.3

### 1.5.0 Beta 3

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.5.0-beta.3%2Bmc26.3) on October 4th, 2026.

Changes:

- Add machine-translated [Crowdin translations](https://crowdin.com/project/cmd-delete-mcmod).
- Use `win` instead of `sup` for more native terminology in KeyCombo names on Windows.
- Internal code improvements.

Release notes:

- This version was affected by a bug on its Fabric `1.21.11` and earlier builds where the mod wasn’t re-mapped for
  obfuscated Minecraft properly and therefore would not load in a production Minecraft environment on those backport
  versions

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0-beta.2+mc26.3...1.5.0-beta.3+mc26.3

### 1.5.0 Beta 2

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.5.0-beta.2%2Bmc26.3) on September 18th, 2026.

Changes:

- Updated the main branch to Minecraft 26.3.
- Added a `/navmappings debug sendDocsLink` sub-command.
- Added a `/navmappings debug sendIssuesLink` sub-command.
- Internal code improvements.

Release notes:

- This version was affected by a bug on its Fabric `1.21.11` and earlier builds where the mod wasn’t re-mapped for
  obfuscated Minecraft properly and therefore would not load in a production Minecraft environment on those backport
  versions

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0-beta.1+mc26.1...1.5.0-beta.2+mc26.3

### 1.5.0 Beta 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.5.0-beta.1%2Bmc26.1) on September 6th, 2026.

Changes:

- Increased the Mappings format version to `5`, which:
	- Does not break compatibility this time, **because fv 2, 3, and 4 mappings still load**.
	- Added support for the new optional `meta.credits` and `meta.license` fields.
	- Case/whitespace normalization is no longer applied to strings in JSONs outside strict mode.
	- The `f25` keyname throws an exception now.
- CMD + Delete now uses a fully complete multi-platform architecture.
- Internal code improvements.

Release notes:

- This version was affected by a bug on its Fabric `1.21.11` and earlier builds where the mod wasn’t re-mapped for
  obfuscated Minecraft properly and therefore would not load in a production Minecraft environment on those backport
  versions

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0-alpha.1+mc26.1...1.5.0-beta.1+mc26.1

### 1.5.0 Alpha 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.5.0-alpha.1%2Bmc26.1) on August 27th, 2026.

This is a pre-release build of the multi-platform support branch
(PR [#28](https://github.com/Omegabird113/CMD_Delete/pull/28)) designed to test the new architecture.

Changes:

- CMD + Delete now has a NeoForge build alongside its Fabric/Quilt one. In the future, this will also allow NF1.21.1
  support without Sinytra Connector and potentially an entire wave of NeoForge backports.
- Added documentation (with its own [website](https://omegabird113.github.io/CMD_Delete/)) for CMD + Delete.
- Internal code improvements

Release notes:

- This version was affected by a bug on its Fabric `1.21.11` and earlier builds where the mod wasn’t re-mapped for
  obfuscated Minecraft properly and therefore would not load in a production Minecraft environment on those backport
  versions

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.3+mc26.1...1.5.0-alpha.1+mc26.1

### 1.4.3b

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.3b%2Bmc1.21.11) on August 11th, 2026.

Changes:

- Fixed a dependency configuration issue on 1.21.11 and earlier that actually caused the crash in 1.4.3/1.4.3a.

Release notes:

- This version is not available for the primary (26.1–26.2) build of the mod.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.3a+mc1.21.11...1.4.3b+mc1.21.11

### 1.4.3a

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.3a%2Bmc26.1) on August 11th, 2026.

Changes:

- Revert a change to the source of the game directory that I believe caused a crash on Minecraft 1.21.11 and before.

Release notes:

- This version was affected by an issue where CMD + Delete would crash on Minecraft versions `1.21.11` and before due to
  a dependency configuration error.
- This version is not available for the primary (26.1–26.2) build of the mod.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.3+mc26.1...1.4.3a+mc26.1

### 1.4.3

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.3%2Bmc26.1) on August 11th, 2026.

Changes:

- Sharecode generation should now produce more explicit error messages on failure instead of silently catching them and
  generating broken sharecodes like `CDS:EV1::0`.
- Error properly on invalid types for boolean values in mappings JSONs in all cases.
- Make the strings for the `/navmappings info` command actually translatable.
- Make some improvements to various strings across the mod.
- The mappings loader now throws for the file not being found if it is a folder/directory instead of a file.
- The licenses of third-party libraries redistributed with CMD + Delete are now properly included in the mod jar.
- Internal code improvements.

Release notes:

- This version was affected by an issue where CMD + Delete would crash on Minecraft versions `1.21.11` and before due to
  a dependency configuration error.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.2+mc26.1...1.4.3+mc26.1

### 1.4.2

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.2%2Bmc26.1) on August 8th, 2026.

Changes:

- Fix an exploit where sharecodes and files could contain ids that would cause them to be placed in a subfolder of or
  outside the custom mappings folder when imported. Path separation characters are now not allowed in ids.
- Make many strings for the `/navmappings` command translatable.
- Use less technical description for the mod's about information.
- Mark the mod as breakingly incompatible with `macOS Chat Fixes`.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.1+mc26.1...1.4.2+mc26.1

### 1.4.1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.1%2Bmc26.1) on August 6th, 2026.

Changes:

- Fixed a crash that would occur if you loaded Minecraft after deleting a custom mappings JSON file that was previously
  active.
- Fixed a bug where the cut functionally might not work properly in some places.
- Add a `cmd_delete.forcePreventOverrideMode` JVM property that can be used to force the mod to prevent override mode,
  even if a user's custom mappings set or a builtin mappings set has it enabled. Note that this option is intended for
  debug purposes and not recommended for normal use.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.0+mc26.1...1.4.1+mc26.1

### 1.4.0

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.0%2Bmc26.1) on August 3rd, 2026.

Changes:

- Increased the Mappings format version to `4`, which:
	- Does not break compatibility this time, **because fv 2 and 3 mappings still load**.
	- Added more vanilla override actions for editing: `OVR_CUT`, `OVR_COPY`, `OVR_PASTE`, and `OVR_SELECT_ALL`.
	- Added support for `strict` mode (enabled when the optional `strict` boolean at the top level of the JSON is set to
	  true) which throws exceptions to stop loading instead of logging warnings when the following recoverable errors
	  occur:
		- There is a duplicate action registration (including conflicts between different actions)
		- An unknown friendly keyname is specified
		- An unknown action name is specified
		- Action or system names have leading/trailing whitespace or have the wrong capitalization.
		- Numbers that don't adhere to the RegEx `-?(0|[1-9]\d*)` but would pass `Integer.parseInt()` and therefore
		  would be accepted not in strict mode.
	- It is now a requirement that all builtin mappings load successfully in strict mode.
- Added a sharecode system for generating long encoded strings of mappings files that are easier to work with than raw
  JSON, and the mod can automatically import for you.
- Added the following new builtin mappings sets: `builtin:emacs_windows_linux`, `builtin:emacs_mac`, and
  `builtin:readline`.
- Added the `/navmappings debug dumpDetailedActions` and `/navmappings debug dumpMappingsState` sub-commands.
- Improved the `/navmappings debug aboutCmdDelete` sub-command’s generated text.
- When you switch mappings, and your new mappings fail to load, the previously active mappings will be used instead of
  always switching to default mappings. This comes with other stability and robustness improvements to mappings
  switching.
- Added a verbose logging mode which promotes `TRACE`/`DEBUG` level logs to `INFO` for inclusion in `latest.log` in all
  environments (especially for the vanilla launcher) for easier bug reports. This mode is only enabled if the
  `cmd_delete.allowVerboseLogs` JVM argument is set to `true`.
- Added support for forcing CMD + Delete not to crash Minecraft on certain fatal exceptions by setting the
  `cmd_delete.forcePreventMinecraftCrashes` JVM argument to `true`. Note that this may allow for undefined behavior
  and/or illegal states after certain types of failures, so this mode is not recommended for normal use.
- Use a shorter description of the mod in its about info.
- Added automated testing for CMD + Delete.
- Internal code improvements.

Changes since RC 1:

- Fixed a bug where attempting to switch to mappings that were already active would fail.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.3.1+mc26.1...1.4.0+mc26.1

### 1.4.0 Release Candidate 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.0-rc.1%2Bmc26.1) on July 31st, 2026.

Changes:

- When you switch mappings, and your previous mappings fail to load, the previously active mappings will be used instead
  of always switching to default mappings. This comes with other stability and robustness improvements to mappings
  switching.
- Added a `/navmappings debug dumpMappingsState` sub-command.
- Added a hard-coded warning that the builtin mappings `emacs_mac`, `emacs_windows_linux`, and `readline` are
  incomplete and not fully accurate emulates of those applications.
- Added a verbose logging mode which promotes `TRACE`/`DEBUG` level logs to `INFO` for inclusion in `latest.log` in all
  environments (especially for the vanilla launcher) for easier bug reports. This mode is only enabled if the
  `cmd_delete.allowVerboseLogs` JVM argument is set to `true`.
- Fixed a crash that would occur when exporting or importing sharecodes on Minecraft 26.1.2 or earlier (#24).
- Fixed a bug where exporting builtin mappings' sharecodes would not work outside a development environment.
- Fixed a bug where custom mappings JSONs that inherited nothing wouldn't load.
- Added support for forcing CMD + Delete not to crash Minecraft on certain fatal exceptions by setting the
  `cmd_delete.forcePreventMinecraftCrashes` JVM argument to `true`. Note that this may allow for undefined behavior
  and/or illegal states after certain types of failures, so this mode is not recommended for normal use.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.0-beta.3+mc26.1...1.4.0-rc.1+mc26.1

### 1.4.0 Beta 3

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.0-beta.3%2Bmc26.1) on July 24th, 2026.

Changes:

- Fixed the survival inventory not closing when the recipe book is open with CMD + Delete installed (#23).
- Added the `/navmappings debug dumpDetailedActions` sub-command.
- Improved the `/navmappings debug aboutCmdDelete` sub-command’s generated text.
- Use a shorter description of the mod in its about info.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.0-beta.2+mc26.1...1.4.0-beta.3+mc26.1

### 1.4.0 Beta 2

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.0-beta.2%2Bmc26.1) on July 21st, 2026.

Changes:

- Added automated testing for my mod.
- Added support for `26.3-snapshot.5` on the 26.3 snapshots build.
- Internal code improvements.

Some notes on Minecraft 26.3 Snapshot 4/5 and above:

- Beta 1 added a separate build for this version because it breaks compatibility because Mojang moved from`GLFW` to
  `SDL3` for the game's input library.
- As a result of this, mappings that use integers instead of friendly keynames will be treated differently on different
  versions (They'll be `GLFW keycodes` on `1.16`-`26.3-snapshot.3` and `SDL3 scancodes` on `26.3-snapshot.4` and above).
  Also, the friendly keyname `f25` only works on GLFW. In a future mappings format version, `f25` will be removed as a
  friendly keyname.
- If you only use friendly keynames in your mappings, (excluding `f25`) they will work fine across versions.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.0-beta.1+mc26.1...1.4.0-beta.2+mc26.1

### 1.4.0 Beta 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.4.0-beta.1%2Bmc26.1) on July 16th, 2026.

Changes:

- Increased the Mappings format version to `4`, which:
	- Does not break compatibility this time, **because fv 2 and 3 mappings still load**.
	- Added more vanilla override actions for editing: `OVR_CUT`, `OVR_COPY`, `OVR_PASTE`, and `OVR_SELECT_ALL`.
	- Added support for `strict` mode (enabled when the optional `strict` boolean at the top level of the JSON is set to
	  true) which throws exceptions to stop loading instead of logging warnings when the following recoverable errors
	  occur:
		- There is a duplicate action registration (including conflicts between different actions)
		- An unknown friendly keyname is specified
		- An unknown action name is specified
		- Action or system names have leading/trailing whitespace or have the wrong capitalization.
		- Numbers that don't adhere to the RegEx `-?(0|[1-9]\d*)` but would pass `Integer.parseInt()` and therefore
		  would be accepted not in strict mode.
	- It is now a requirement that all builtin mappings load successfully in strict mode.
- Added a sharecode system for generating long encoded strings of mappings files that are easier to work with than raw
  JSON, and the mod can automatically import for you.
- Added the following new builtin mappings sets: `builtin:emacs_windows_linux`, `builtin:emacs_mac`, and
  `builtin:readline`.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.3.1+mc26.1...1.4.0-beta.1+mc26.1

### 1.3.1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.3.1%2Bmc26.1) on July 11th, 2026.

Changes:

- Fixed a bug where many vanilla shortcuts for things like copy/paste and select-all would not work with the default
  mappings (#20).

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.3.0+mc26.1...1.3.1+mc26.1

### 1.3.0

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.3.0%2Bmc26.1) on July 10th, 2026.

Changes:

- Increased the Mappings format version to `3`, which:
	- Does not break compatibility this time, **because fv 2 mappings still load**.
	- Mappings can now set feature flags `overrideVanillaNavigation` and `crossLineSignMovement` within the `flags` top
	  level JSON format.
	- Added new vanilla override actions so mappings can customize more keybinds (they only work if
	  `overrideVanillaNavigation` is `true`): `OVR_NAV_CHAR_LEFT`, `OVR_NAV_CHAR_RIGHT`, `OVR_SEL_CHAR_LEFT`,
	  `OVR_SEL_CHAR_RIGHT`, `OVR_DEL_CHAR_LEFT`, `OVR_DEL_CHAR_RIGHT`, `OVR_NAV_TEXT_UP`, and `OVR_NAV_TEXT_DOWN`.
	- Note that, in the future, any new actions will cause an `fv` bump, but new feature flags will not.
- Added the `/navmappings debug dumpActions` and `/navmappings debug dumpFeatureFlags` subcommands.
- Internal code improvements

Changes since RC 1:

- Internal code improvements.

Release notes:

- This version was affected by an issue where copy/paste/cut/select-all shortcuts would not work with builtin mappings
  (#20).

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.2.0+mc26.1...1.3.0+mc26.1

### 1.3.0 Release Candidate 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.3.0-rc1%2Bmc26.1) on July 8th, 2026.

Changes:

- Increased the Mappings format version to `3`, which:
	- Does not break compatibility this time, **because fv 2 mappings still load**.
	- Mappings can now set feature flags `overrideVanillaNavigation` and `crossLineSignMovement` within the `flags` top
	  level JSON format.
	- Added new vanilla override actions so mappings can customize more keybinds (they only work if
	  `overrideVanillaNavigation` is `true`): `OVR_NAV_CHAR_LEFT`, `OVR_NAV_CHAR_RIGHT`, `OVR_SEL_CHAR_LEFT`,
	  `OVR_SEL_CHAR_RIGHT`, `OVR_DEL_CHAR_LEFT`, `OVR_DEL_CHAR_RIGHT`, `OVR_NAV_TEXT_UP`, and `OVR_NAV_TEXT_DOWN`.
	- Note that, in the future, any new actions will cause an `fv` bump, but new feature flags will not.
- Added the `/navmappings debug dumpActions` and `/navmappings debug dumpFeatureFlags` subcommands.
- Internal code improvements.

Release notes:

- This version was affected by an issue where copy/paste/cut/select-all shortcuts would not work with builtin mappings
  (#20).

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.2.0+mc26.1...1.3.0-rc1+mc26.1

### 1.2.0

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.2.0%2Bmc26.1) on June 27th, 2026.

Changes:

- Increased the Mappings format version to `2`, which:
	- **Breaks compatibility with previous mappings**.
	- Allows custom mappings to now inherit from other mappings.
	- Mappings now must have an `id` field within the `meta` object which must match their filename.
	- Mappings can now set the `key` value in a key registration to an integer of the GLFW keycode instead of only
	  allowing CMD + Delete's custom friendly keynames.
- Added the `/navmappings reload`, `/navmappings debug`, `/navmappings import`, and `/navmappings export` subcommands.
- Improved logging significantly.
- Builtin mappings are now stored in the JSON format.
- Added more links and a better description to the mod's about info.
- Internal code improvements.

Changes since RC2:

- Improved some error messages.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.1.0+mc26.1...1.2.0+mc26.1

### 1.2.0 Release Candidate 2

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.2.0-rc2%2Bmc26.1) on June 26th, 2026.

Changes:

- Added dedicated subcommands for `/navmappings import` and `/navmappings export`.
- Added `/navmappings debug aboutCmdDelete`.
- Improved the mod's marketing materials.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.2.0-rc1+mc26.1...1.2.0-rc2+mc26.1

### 1.2.0 Release Candidate 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.2.0-rc1%2Bmc26.1) on June 25th, 2026.

Changes:

- Increased the Mappings format version to `2` which breaks compatibility with previous mappings:
	- Custom mappings can now inherit from other mappings.
	- Mappings now must have a `meta.id` field which must match their filename.
- Added `/navmappings reload` and `/navmappings debug` sub-commands.
- Improved logging significantly.
- Builtin mappings are now stored in the JSON format.
- Added more links to the mod's about info.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.1.0+mc26.1...1.2.0-rc1+mc26.1

### 1.1.0

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.1.0%2Bmc26.1) on June 16th, 2026.

Changes:

- Added support for the new 26.2 update.
- Improved the details and formatting of `/navmappings info`
- `/navmappings set builtin windows` and `/navmappings set builtin linux` are no longer allowed (you must use
  `/navmappings set builtin windows_linux`).
- Improve logging.
- Improve the validation of custom mappings JSONs.
- Fixed a bug where non-json files were shown in `/navmappings list`.
- Made improvements which should help the mod's performance and file size.
- Internal code improvements.
- Made a wave of one-time backport builds which eventually got as far back as 1.14.4.

Release notes:

- The 1.14.4, 1.15–1.15.2, and 1.16–1.16.4 builds of this update do not have working command suggestions (the
  /navmappings command works, but it'll appear highlighted in red as if it didn't exist).
- At the time of this release, changelogs were input as a comma-separated single-line list into a GitHub Actions
  workflow. Due to an issue with this workflow's formatting not allowing the ` character, a very broken version of this
  changelog was posted on to modding platforms.
- Many backport builds were released significantly after the main release of this update.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.0.0+mc26.1...1.1.0+mc26.1

### 1.0.0

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0.0%2Bmc26.1) on June 6th, 2026.

Changes:

- The initial public full release of CMD + Delete.

Changes since RC1:

- Some logging improvements.
- Internal code improvements.

### 1.0.0 Release Candidate 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0.0-rc1%2Bmc26.1) on June 5th, 2026.

Changes:

- Added book support.
- Added a /navmappings command to handle switching out the mappings.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.0.0-beta4+mc26.1.x...1.0.0-rc1+mc26.1

### 1.0.0 Beta 4

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0.0-beta4%2Bmc26.1.x) on May 7th, 2026.

Changes:

- There's a new logo.
- CMD + Delete now uses an actions/mapping system internally.
- CMD + Delete now supports user-defined custom mappings (there is currently no way to switch between mappings within
  the game, you have to edit .active_mappings to change mappings).
- Moved back to the old `cmd_delete` modid.
- Internal code improvements.

Release notes:

- This release still did not work in Books.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.0.0-beta3+mc26.1.x...1.0.0-beta4+mc26.1.x

### 1.0.0 Beta 3

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0.0-beta3%2Bmc26.1.x) on April 30th, 2026.

Changes:

- Added support for signs.
- Internal code improvements.

Release notes:

- This release still did not work in Books.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.0.0-beta2+mc26.1.x...1.0.0-beta3+mc26.1.x

### 1.0.0 Beta 2

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0.0-beta2%2Bmc26.1.x) on April 16th, 2026.

Changes:

- CMD + Delete now supports Minecraft `26.1`, `26.1.1`, and `26.1.2`.
- Make the mod match its new ID (`cmd-delete`) in more places.
- Internal code improvements.

Release notes:

- This release still did not work in Books and Signs.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.0.0-beta1+mc26.1...1.0.0-beta2+mc26.1.x

### 1.0.0 Beta 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0.0-beta1%2Bmc26.1) on March 25th, 2026.

Changes:

- Updated to Minecraft 26.1.
- Changed the license from the `MIT` license to the `Apache 2.0` license.
- Change the Mod ID to `cmd-delete` from `cmd_delete`.
- Internal code improvements.
- Removed a lot of debug logging.

Release notes:

- This release still did not work in Books and Signs.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.0-alpha3+mc1.21.11...1.0.0-beta1+mc26.1

### 1.0 Alpha 3

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0-alpha3%2Bmc1.21.11) on February 28th, 2026.

Changes:

- The mod has now been exported properly, so it actually works.
- It supports `Mod Menu`.
- Internal Code Improvements.

Release notes:

- This release still did not work in Books and Signs.
- **This release includes what is essentially a keylogger which puts many keypresses in logs. This was included for
  debugging purposes only, and it is no longer recommended to use this version.**

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.0-alpha2...1.0-alpha3+mc1.21.11

### 1.0 Alpha 2

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0-alpha2) on February 12th, 2026.

Changes:

- Made internal code improvements.
- Added logging *(this includes logging all presses of `arrow` or `backspace`/`delete` keys in chat if debug logging is
  enabled)*.
- The logo has been compressed more to reduce the final jar's size.

Release notes:

- This release still did not work in Books and Signs.
- **This release includes what is essentially a keylogger which puts many keypresses in logs. This was included for
  debugging purposes only, and it is no longer recommended to use this version.**
- This version was exported using the wrong Gradle task and was distributed as a `-dev.jar` file. Therefore, this
  version will not work in a real Minecraft environment.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.0-alpha1...1.0-alpha2

### 1.0 Alpha 1

[Released](https://github.com/Omegabird113/CMD_Delete/releases/tag/1.0-alpha1) on February 6th, 2026.

Changes:

- This is the first release of CMD + Delete.

Release notes:

- This mod does not currently work in Books, Signs, etc. It should work in chat and creative mode search.
- This version was exported using the wrong Gradle task and was distributed as a `-dev.jar` file. Therefore, this
  version will not work in a real Minecraft environment.
