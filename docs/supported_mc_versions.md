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
- `1.5.0-beta.4+mc26.3-neoforge` CMD + Delete 1.5.0 beta 4 for `NeoForge` `26.3`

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

> **Historical Note**:
>
> Versions before the `1.5.0` multi-platform architecture rewrite did not support `Forge`/`NeoForge` natively though the
> `1.20.5`-`1.21.5` and `1.20`-`1.20.1` builds still claimed support via Sinytra Connector as a hard dependency. That
> means before that version, only `1.21.1` was supported for `NeoForge` and only `1.20.1` for `Forge`.

### More Details on Support

The latest Minecraft full release version, on the `master` branch, is where the vast majority of development time is
spent. It is the core of the mod that new features and bug fixes are developed on first unless it's a bug fix for a
specific backport version. Note that all supported versions should have complete feature parity with the latest version
as this is a text editing mod, so Minecraft internals are not very limiting to it.

Version `1.1.0` of the mod is an incredibly important version when it comes to Minecraft version support. It was the
first ever version of this mod to have backport branches. Over the span of a few weeks, I ported 1.1.0 from Minecraft
`26.1.2` to `1.14.4` working in reverse sequential order to make a perfectly functional version of this mod work on
every version of Minecraft over about 7 years. As you can see, I made a lot of backport builds and many of those change
too much from modern Minecraft and/or have so little usage that they do not justify maintaining support. Versions
without support that are on the list only have CMD + Delete `1.1.0` available. **Versions that do not have support will
never receive any updates in terms of features and likely would only receive game-breaking bug fixes if found**.

Every version that is supported and is not the `master` branch receives what I call *Convenience Support*. That means
that they will generally keep receiving full feature parity with the master branch and every full release will include
that build. This will end when a build becomes too far from Minecraft and/or too unpopular such that I no longer can
conveniently support it. Most of my current support was one-time work and just a bunch of git merges now on each
release, but if a build becomes unjustified, I will stop supporting it. This does mean that in the future some
unsupported versions may have a cutoff other than v1.1.0. Note that pre-release builds don't have ensured support as I
may choose not to go through with backports to save time, though I will generally try to get all supported backports on
any full release.
