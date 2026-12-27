# Supported Minecraft Versions

CMD + Delete supports a huge variety of Minecraft versions, being primarily developed for Minecraft `26.4`-`26.4.1`.
This catalog explains the backport system, and how much they're supported.

## Rules of Versioning

Every CMD + Delete version uses [Semantic Versioning](https://semver.org) with a Minecraft version suffix and platform
suffix. Note that **the Minecraft version suffix represents the minimum supported Minecraft full release version of the
build. These follow the format
`x.y.z-(optional suffix of alpha|beta|rc).(build if suffix supplied)+mc(min mc version)-(fabric|neoforge|forge)`.

Examples include:

- `1.6.0+mc26.4-fabric`: CMD + Delete 1.6.0 (full release) for `Fabric`/`Quilt` `26.4`-`26.4.1`
- `1.5.0-beta.4+mc26.3-neoforge` CMD + Delete 1.6.0 beta 4 for `NeoForge` `26.3`

## The Specific Builds and Their Support

| Minimum Minecraft Version | Maximum Minecraft Version | Supported Mod Loaders       | Receives support beyond v1.1.0 of the mod | Git branch |
|:--------------------------|:--------------------------|:----------------------------|:------------------------------------------|:-----------|
| `26.4`                    | `26.4.1`                  | `Fabric`/`Quilt`/`NeoForge` | ✓                                        | `master`   |
| `26.3`                    | `26.3`                    | `Fabric`/`Quilt`/`NeoForge` | ✓                                        | `26.3`     |
| `26.1`                    | `26.2`                    | `Fabric`/`Quilt`/`NeoForge` | ✓                                        | `26.1`     |
| `1.21.11`                 | `1.21.11`                 | `Fabric`/`Quilt`/`NeoForge` | ✓                                        | `1.21.11`  |
| `1.21.9`                  | `1.21.10`                 | `Fabric`/`Quilt`/`NeoForge` | ✓                                        | `1.21.9`   |
| `1.21.7`                  | `1.21.8`                  | `Fabric`/`Quilt`            | ✘                                        | `1.21.7`   |
| `1.21.6`                  | `1.21.6`                  | `Fabric`/`Quilt`            | ✘                                        | `1.21.6`   |
| `1.20.5`                  | `1.21.5`                  | `Fabric`/`Quilt`/`NeoForge` | ✓                                        | `1.20.5`   |
| `1.20.3`                  | `1.20.4`                  | `Fabric`/`Quilt`            | ✘                                        | `1.20.3`   |
| `1.20.2`                  | `1.20.2`                  | `Fabric`/`Quilt`            | ✘                                        | `1.20.2`   |
| `1.20`                    | `1.20.1`                  | `Fabric`/`Quilt`/`Forge`    | ✓                                        | `1.20`     |
| `1.19.3`                  | `1.19.4`                  | `Fabric`/`Quilt`            | ✘                                        | `1.19.3`   |
| `1.19.2`                  | `1.19.2`                  | `Fabric`/`Quilt`            | ✘                                        | `1.19.2`   |
| `1.19.1`                  | `1.19.1`                  | `Fabric`/`Quilt`            | ✘                                        | `1.19.1`   |
| `1.19`                    | `1.19`                    | `Fabric`/`Quilt`            | ✘                                        | `1.19`     |
| `1.18`                    | `1.18.2`                  | `Fabric`/`Quilt`            | ✘                                        | `1.18`     |
| `1.17`                    | `1.17.1`                  | `Fabric`/`Quilt`            | ✘                                        | `1.17`     |
| `1.16.5`                  | `1.16.5`                  | `Fabric`/`Quilt`            | ✘                                        | `1.16.5`   |
| `1.16`                    | `1.16.4`                  | `Fabric`/`Quilt`            | ✘                                        | `1.16`     |
| `1.15`                    | `1.15.2`                  | `Fabric`/`Quilt`            | ✘                                        | `1.15`     |
| `1.14.4`                  | `1.14.4`                  | `Fabric`/`Quilt`            | ✘                                        | `1.14.4`   |
