### 1.6.0 Beta 1

Changes:

- **Removed support for mappings format versions `2`, `3`, and `4`**. This forces all users to migrate to the latest mappings format version `5`. This was done to reduce parser complexity and the required maintenance effort.
- Added the `/navmappings validate <type> <id>` sub-command which allows users to check if custom or builtin mappings are valid without loading them.
- Marked the mod as breakingly incompatible with the [Better Selection](https://modrinth.com/mod/better-selection/versions?page=2) and [macOS fixes](https://www.curseforge.com/minecraft/mc-mods/macos-fixes) mods.
- Added the `/navmappings debug generateShareCodeOfText <text>` sub-command.
- Added the `/navmappings debug dumpPlatform` sub-command.
- Internal code improvements.

Full changelog: https://github.com/Omegabird113/CMD_Delete/compare/1.4.3a+mc26.1...1.5.0+mc26.3
