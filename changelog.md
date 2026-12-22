### 1.6.0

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
- Add the `README.md` file to all JARs.
- Improve some thread-safety and error handling for the mod.
- Internal code improvements.

Changes since RC 1:

- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.5.0+mc26.3...1.6.0+mc26.4
