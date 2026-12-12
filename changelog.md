### 1.6.0 Beta 3

Changes:

- Update the Sharecode Encoding Version to `2`, with the following changes:
	- **Encoding Version `1` sharecodes still can be decoded, allows for backwards compatibility**.
	- The main payload now uses `base64url` encoding with no padding, instead of `base58`.
	- The checksum now uses the `SHA3-224` hashing algorithm, instead of `CRC32`.
- Add the `/navmappings debug sendCrowdinLink` sub-command.
- Add the `/navmappings debug dumpDefaultMappingsId` sub-command.
- Add the `/navmappings debug generateShareCodeOfMappings <version> <namespacedId>` sub-command.
- Added a `version` parameter to the `/navmappings debug generateShareCodeOfText` sub-command, which allows for
  generating sharecodes of different encoding versions.
- Add the `README.md` file to all JARs.
- Improve some thread-safety and error handling for the mod.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.6.0-beta.2+mc26.4...1.6.0-beta.3+mc26.4
