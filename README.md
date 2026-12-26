# CMD + Delete

[![Build status](https://img.shields.io/github/actions/workflow/status/Omegabird113/cmd_delete/tests.yml)](https://github.com/Omegabird113/cmd_delete/actions/workflows/tests.yml)
[![License](https://img.shields.io/badge/License-Apache%202.0-green.svg)](https://github.com/Omegabird113/cmd_delete/blob/master/LICENSE)
[![Modrinth Downloads](https://img.shields.io/modrinth/dt/xrOWVab9)](https://modrinth.com/mod/cmd-delete)
[![CurseForge Downloads](https://img.shields.io/curseforge/dt/1455987)](https://www.curseforge.com/minecraft/mc-mods/cmd-delete)
[![GitHub Downloads (all assets, all releases)](https://img.shields.io/github/downloads/Omegabird113/cmd_delete/total)](https://github.com/Omegabird113/cmd_delete/releases)

In Minecraft on macOS, pressing `option` + `backspace` deletes a single character, and pressing `command` + `backspace`
deletes a word. **This is completely inconsistent with the native OS**, so I fixed it...

This mod also functions as a fully configurable text editing/navigation shortcut framework for Minecraft with custom
mappings, JSONs and sharecodes, in-game switching, and more!

![A showcase of opt/cmd + backspace in chat.](./docs/resources/showcase.gif)

## Some Context

1. This mod is useful even on Windows or Linux as it improves sign navigation to make using left/right arrow keys
   between the lines of signs possible and it improves word boundary detection to be closer to the native OS.
2. You can basically disable the mod, if need be, by running the command `/navmappings set builtin vanilla`.
3. If you have any problems with this mod, **please report them as Issues on GitHub**. This mod is Open Source, and Pull
   Requests are very much welcome! :)
4. For technical information about custom mappings and how the mod works, you should go to
   the [CMD + Delete documentation](https://omegabird113.github.io/CMD_Delete/).
5. CMD + Delete has portions of the mod localized to many other languages. Currently, this has been done using machine
   translation. If you would like to help support a new language or improve translations for your own language, please
   help out on the [CMD + Delete Crowdin Project](https://crowdin.com/project/cmd-delete-mcmod).

> [!Note]
>
> **Compatibility**:
> CMD + Delete is a multi-platform mod that supports for Minecraft Fabric/Quilt `1.14.4`-`26.4.1`, NeoForge
`1.21.9` to `26.4.1` and the LTS `1.20.5`-`1.21.5` build natively, and Forge `1.20`-`1.20.1` natively.

## Builtin Mappings' Shortcuts

By default, CMD + Delete will detect if you're using macOS, and if you are, it'll set you to those shortcuts, otherwise
it will set you to use Windows/Linux shortcuts.

| Action                  | macOS                    | Windows / Linux           |
|-------------------------|--------------------------|---------------------------|
| Delete previous word    | `option` + `backspace`   | `ctrl` + `backspace`      |
| Delete next word        | `option` + `delete`      | `ctrl` + `delete`         |
| Delete to start of line | `cmd` + `backspace`      | N/A                       |
| Delete to end of line   | `cmd` + `delete`         | N/A                       |
| Move to previous word   | `option` + `←`           | `ctrl` + `←`              |
| Move to next word       | `option` + `→`           | `ctrl` + `→`              |
| Move to start of line   | `cmd` + `←`              | `home`                    |
| Move to end of line     | `cmd` + `→`              | `end`                     |
| Move to start of text   | `cmd` + `↑`              | `ctrl` + `home`           |
| Move to end of text     | `cmd` + `↓`              | `ctrl` + `end`            |
| Select to previous word | `option` + `shift` + `←` | `ctrl` + `shift` + `←`    |
| Select to next word     | `option` + `shift` + `→` | `ctrl` + `shift` + `→`    |
| Select to start of line | `cmd` + `shift` + `←`    | `shift` + `home`          |
| Select to end of line   | `cmd` + `shift` + `→`    | `shift` + `end`           |
| Select to start of text | `cmd` + `shift` + `↑`    | `ctrl` + `shift` + `home` |
| Select to end of text   | `cmd` + `shift` + `↓`    | `ctrl` + `shift` + `end`  |
| Select up one line      | `shift` + `↑`            | `shift` + `↑`             |
| Select down one line    | `shift` + `↓`            | `shift` + `↓`             |

## Other Builtin Mappings

CMD + Delete also now provides these other builtin mappings:

- `builtin:emacs_mac` the standard macOS Cocoa shortcuts for text navigation in Emacs to the best replication I can
  make.
- `builtin:emacs_windows_linux` the standard Windows/Linux shortcuts for text navigation in Emacs to the best
  replication I can make.
- `builtin:readline` the standard shortcuts for text navigation in GNU Readline to the best replication I can make.
- `builtin:vanilla` a set of mappings that functionally disables the mod and allows vanilla Minecraft behavior.

![This is a showcase of the /navmappings command and its options with "/navmappings set builtin mac" typed in.](./docs/resources/navmappings_command_showcase.png)

## Comparison to Other Similar Mods

| Feature                                                     | CMD + Delete                   | [macOS Chat Fixes](https://modrinth.com/mod/macos-chat-fixes) | [macOS fixes](https://www.curseforge.com/minecraft/mc-mods/macos-fixes) | [Better Selection](https://modrinth.com/mod/better-selection/versions) |
|:------------------------------------------------------------|:-------------------------------|:--------------------------------------------------------------|-------------------------------------------------------------------------|------------------------------------------------------------------------|
| Works in chat & most other single-line textboxes            | ✓                             | ✓                                                            | ✓                                                                      | ✓                                                                     |
| Works in signs                                              | ✓                             | ✘                                                            | ✘                                                                      | ✘                                                                     |
| Works in books                                              | ✓                             | ✘                                                            | ✓                                                                      | ✘                                                                     |
| Fixes other macOS issues not related to text navigation     | ✘                             | ✘                                                            | ✓                                                                      | ✘                                                                     |
| Loads on Windows, macOS, and Linux                          | ✓                             | ✓                                                            | ✓                                                                      | ✓                                                                     |
| Provides new functionality to users on Windows/Linux        | ✓                             | ✘                                                            | ✘                                                                      | ✓                                                                     |
| Native macOS-style word-boundary detection                  | ✓                             | ✓                                                            | ✘                                                                      | ✓                                                                     |
| Supports custom mappings JSONs                              | ✓                             | ✘                                                            | ✘                                                                      | ✘                                                                     |
| Supports using shortcuts from a different OS if needed      | ✓                             | ✘                                                            | ✘                                                                      | ✘                                                                     |
| Supports using Emacs and Readline shortcuts                 | ✓                             | ✘                                                            | ✘                                                                      | ✘                                                                     |
| Supports functionally disabling the mod if needed           | ✓                             | ✘                                                            | ✓                                                                      | ✘                                                                     |
| Supports sharing mappings via sharecodes                    | ✓                             | ✘                                                            | ✘                                                                      | ✘                                                                     |
| Platforms supported natively across Minecraft versions      | Fabric, Quilt, NeoForge, Forge | Fabric                                                        | Fabric                                                                  | Fabric                                                                 |
| Minimum supported Minecraft version across platforms        | `1.14.4`                       | `26.1`                                                        | `26.3`                                                                  | `1.19.3`                                                               |
| Declared client-side in metadata (all do nothing on server) | ✓                             | ✘                                                            | ✘                                                                      | ✓                                                                     |
| Open source                                                 | ✓                             | ✓                                                            | ✘                                                                      | ✓                                                                     |
| Declared license                                            | `Apache-2.0`                   | `LGPL-3.0-only`                                               | `All rights reserved`                                                   | `Unlicense`                                                            |
| Date of First Known Release                                 | February 6, 2026               | July 17, 2026                                                 | October 20, 2026                                                        | May 11, 2023                                                           |
| Public technical documentation                              | ✓                             | ✘                                                            | ✘                                                                      | ✘                                                                     |

> [!Note]
>
> The description of macOS Chat Fixes claims that it supports signs, but after conducting a source code review, I
determined that it did not have a mixin to actually support signs. Also, I got the idea of native OS-style word boundary
detection from macOS Chat Fixes, though I did not reuse any code. The macOS fixes section was the result of a review of
the decompiled JVM bytecode of the latest release JAR file. The Better Selection section was based off a review of its
public source code. Note that all claims were made as of December 20th, 2026.

## Licensing

- The CMD + Delete mod itself is licensed under
  the [Apache 2.0 license](https://www.apache.org/licenses/LICENSE-2.0.html).
- The CMD + Delete wiki/documentation is licensed under
  the [CC BY 4.0 license](https://creativecommons.org/licenses/by/4.0/legalcode.en).
- All builtin mappings JSON files are available under either
  the [Apache 2.0 license](https://www.apache.org/licenses/LICENSE-2.0.html) or
  the [CC BY 4.0 license](https://creativecommons.org/licenses/by/4.0/legalcode.en) (You may choose to comply with
  either
  license).
- You may include CMD + Delete in any CurseForge and/or Modrinth modpack.
