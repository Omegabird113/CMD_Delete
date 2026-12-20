# The Mappings Format and Sharecodes

You can define your own custom mappings in configuration files with the location and name:
`<minecraft install>/config/cmd_delete/mappings/<id>.json`. There's also a set of builtin JSON files within the mod's
jar. These custom mappings allow you to customize the text navigation shortcut behavior in Minecraft for your own taste,
accessibility needs, or configuration. You can also easily share any mappings for distribution via sharecodes!

This file serves as the formal specification for the Mappings Format, describing the structure and behavior of the
mappings format in detail. Note that the purpose of this document is to describe the format to end users and mappings
creators, not necessarily so third parties can re-create the format in an exact implementation. That means certain very
specific implementation details and exact behaviors are not included in this document. This mod is open source under the
Apache-2.0 license code reuse is allowed under its terms.

## Mappings Format Features

Custom mappings can:

- Use wildcard expansion where any modifier not included in a KeyCombo is treated as `true` OR `false`.
- Use [friendly keyname strings](friendly_keynames.md) defined by CMD + Delete instead of GLFW/SDL3 keycodes. If a
  keyname is not defined, you can still choose to use a raw keycode in your JSON.
- Inherit keybinds from the builtin mappings or other custom mappings by setting the top-level `inherits` value to
  `custom:<id>` to inherit a custom JSON, or `builtin:<id>` or just `<id>` to inherit a builtin JSON.
- Patch and override the mappings they inherit by setting the keybind to have `enabled` property as `false`. Note that
  CMD + Delete always removes your disabled keybinds before adding your enabled keybinds, allowing a
  patch-then-reimplement pattern to be easily done.
- Set certain boolean feature flags to control the mod's behavior.
- Enable `strict` mode (as a top-level JSON boolean) which prevents your mappings from loading if they have certain
  recoverable issues like keybind conflicts or unknown actions.

Note that:

- The format version `fv` is currently `5` and your mappings should match that.
- The `meta.id` field must exactly match the filename without the `.json` extension
- In some places, you'll see a mappings id of `""` (empty string), that refers to the default mappings behavior of
  loading either `builtin:windows_linux` or `builtin:mac` depending on the user's OS. Note that `"inherits": ""` means a
  mappings JSON does not inherit anything, so it is impossible to inherit from the default behavior.
- The parser generally enforces JSON value types strictly to avoid errors.
- Unknown fields are generally ignored, but if a field is specific to a new format version and present in mappings with
  an old format version, an exception is generally thrown. Actions of a new format version in an old format version also
  cause exceptions. Feature flags never cause exception when they are not recognized and are designed to be able to be
  changed without an FV bump. Unknown feature flags are always ignored allowing additions/removals/renamings without an
  FV bump. Outside strict mode, duplicate registrations are logged and skipped, though they cause exceptions in
  strict mode.

### Example

Minimum possible example of the mappings format, a `my-mappings.json` file:

```json
{
	"fv": 5,
	"meta": {
		"id": "my-mappings",
		"systems": [
			"mac"
		]
	},
	"actions": {
		"NAV_TEXT_START": [
			{
				"key": "home"
			}
		]
	}
}
```

Complete format example of a `sample.json` file:

```json
{
	"fv": 5,
	"inherits": "builtin:mac",
	"meta": {
		"name": "Example custom mapping",
		"author": "Omegabird113",
		"description": "This example demonstrates inheritance, patching, and more! Though, these keybinds are made up, and people wouldn't use these most likely...",
		"version": "2.1.0",
		"license": "CC-BY-4.0",
		"credits": "Thanks to you for reading this!",
		"id": "sample",
		"systems": [
			"mac",
			"windows",
			"linux"
		]
	},
	"actions": {
		"NAV_TEXT_START": [
			{
				"key": "up",
				"superCommand": true,
				"altOption": false,
				"shift": false,
				"enabled": false
			},
			{
				"key": "e",
				"superCommand": true
			},
			{
				"key": "home"
			}
		]
	},
	"flags": {
		"overrideVanillaNavigation": true,
		"crossLineSignMovement": false
	}
}
```

`builtin:mac` is being inherited from and this gets all its mappings. `builtin:mac` defines
`{"key": "up", "superCommand": true, "altOption": false, "shift": false}` for `NAV_TEXT_START`. This mappings set
disables that keybinding and replaces it with some new ones.

### Meta Fields

Below is a table explaining each `meta` field and whether it is required:

| Field name    | Type           | Required                                   | Description                                                                                                                                                                                                                                                                                            |
|:--------------|:---------------|:-------------------------------------------|:-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `id`          | `String`       | Yes                                        | The non-namespaced ID of your mappings JSON. Note that it must match the filename of the JSON (unless being imported through /navmappings) and may not contain the `/` or `\` characters.                                                                                                              |
| `systems`     | `List<String>` | Yes                                        | A metadata field of which operating systems a mappings set is designed to run on. Note that it is not enforced that a user must be using one of these systems, this field exists for metadata only. Acceptable values are `windows`, `mac`, and `linux`. Duplicate values will be removed when loaded. |
| `name`        | `String`       | No (Defaults to `Unnamed Custom Mappings`) | The display/common name of your mappings set.                                                                                                                                                                                                                                                          |
| `author`      | `String`       | No (Defaults to `unknown`)                 | The creator(s) of the mappings JSON.                                                                                                                                                                                                                                                                   |
| `description` | `String`       | No (Defaults to `No description provided`) | A detailed description of the mappings set.                                                                                                                                                                                                                                                            |
| `version`     | `String`       | No (Defaults to `unknown`)                 | The version/revision of the mappings set                                                                                                                                                                                                                                                               |
| `credits`     | `String`       | No (Defaults to `No credits provided`)     | Credits to those who helped, inspired, or were otherwise involved with the mappings set.                                                                                                                                                                                                               |
| `license`     | `String`       | No (Defaults to `unknown`)                 | The SPDX license identifier of the mappings set.                                                                                                                                                                                                                                                       |

### Actions JSON Syntax

The primary part of a Mappings JSON is the actual `actions` section mapping [NavActions](actions_list.md) to KeyCombos.

This is done using an action sub-dictionary where an Action is a key and a list of KeyCombos is the value. You cannot
use `NONE` as a key. Each KeyCombo is a `key` value of a `String` [Friendly keyname](friendly_keynames.md) or an
Integer GLFW keycode/SDL3 scancode (GLFW on any Minecraft version before `26.3 Snapshot 4` and SDL3 on any version
after, due to Mojang's decision to change the game's input library in that version), and a set of optional boolean
modifier fields, where if excluded get treated as `true` or `false` via wildcarding: `shift`, `control`, `superCommand`
(Windows Key/Super/Command depending on platform), `altOption` (Alt/Option depending on platform).

Keys can be disabled when inheritance is used by using an optional `boolean` field named `enabled` (which defaults to
`true`) in the KeyCombo and setting it to `false` to disable the key.

The way wildcarding works is that the JSON deserializer expands the list<KeyCombos> where omitted values become `true`
or `false` and it does it so that all combinations possible become keys in the key registry. In CMD + Delete code, a
KeyCombo must have all values specified, so wildcarding expands in `2^n` KeyCombos where `n` is the number of
unspecified modifiers. For example, a KeyCombo leaving all `4` modifiers unspecified becomes `16` (`2^4`) KeyCombo
registrations in the final registry.

Syntax Example (This is only an illustrative example as it uses invalid actions, keycodes, and keynames):

```json
{
	"actions": {
		"ACTION_1": [
			{
				"key": "friendly_name_1",
				"shift": false
			},
			{
				"key": "friendly_name_2"
			},
			{
				"key": 100,
				"shift": true,
				"control": false,
				"altOption": false,
				"superCommand": false
			}
		],
		"ACTION_2": [
			{
				"key": 100,
				"shift": true,
				"control": true,
				"altOption": false,
				"superCommand": false
			},
			{
				"key": 100,
				"shift": true,
				"control": false,
				"altOption": true,
				"superCommand": false
			},
			{
				"key": 100,
				"shift": true,
				"control": true,
				"altOption": true,
				"superCommand": false
			}
		]
	}
}
```

### Feature Flags

Feature flags are configurable optional boolean values within a `flags` top-level JSON object that mappings can specify.
Feature flags can be added/removed/name-changed without a change to the mappings format version. These are the available
feature flags to be used by mappings:

| Feature flag name           | Default Value | Description                                                                                                                                                                                                                                                                       |
|:----------------------------|:--------------|:----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `overrideVanillaNavigation` | `false`       | This feature flag controls whether it is possible to produce override mode actions. The reason this is a feature flag is because override actions aren't needed if you're willing to let vanilla Minecraft handle them, but if you want to override vanilla's shortcuts, you can. |
| `crossLineSignMovement`     | `true`        | When true, this changes signs from isolating each line into being a better multi-line text editor. For example, with this true, you can go to the end of a line and press the right arrow and it will take you to the next line.                                                  |
| `nativeStyleWordBoundaries` | `false`       | When true, this makes the mod use the OS's native word boundary conventions in a custom implementation instead of vanilla Minecraft's space-only boundaries for all platforms.                                                                                                    |

### Strict Mode

Strict mode can be enabled by setting a top-level optional `boolean` field named `strict` to `true` and causes the
deserializer to change its behavior on the following issues:

| Issue                                                                                                | Behavior Outside of Strict Mode          | Behavior in Strict Mode |
|:-----------------------------------------------------------------------------------------------------|:-----------------------------------------|:------------------------|
| A duplicate KeyCombo definition inside an action registration after wildcarding                      | Logs a warning                           | Throws an exception     |
| Conflicts between different actions where a KeyCombo is registered twice after wildcarding           | Logs a warning, 2nd registration skipped | Throws an exception     |
| An unknown friendly keyname is specified                                                             | Logs a warning                           | Throws an exception     |
| An unknown action name is specified                                                                  | Logs a warning                           | Throws an exception     |
| Action names or `systems` entries have leading/trailing whitespace or have the wrong capitalization. | Throws an exception                      | Throws an exception     |
| Numbers that don't adhere to the strict number RegEx but would pass `Integer.parseInt()`             | Number is accepted                       | Throws an exception     |

The strict number RegEx is `-?(0|[1-9]\d*)`.

### Inheritance

NavAction/KeyCombo pairs are inherited through an iterative process that can be basically described as repeatedly
applying the formula: `parent's enabled bindings` - `child's disabled bindings` + `child's enabled bindings`.
There is no maximum on the levels of inheritance allowed, though any cyclical
inheritance is treated as an error and the parser fails. If you try to remove a binding that doesn't exist anywhere in
the parent mappings, it does nothing. If you try to disable a binding in the wrong NavAction (one where it wasn't
registered by the parent), the removal does nothing and may leave a conflicting KeyCombo registered. Wildcarding also
applies to disabled KeyCombos like it does to enabled ones.

In steps, the inheritance algorithm is:

1. Construct an inheritance chain from the last inherited mappings (aka the end mappings set that does not inherit any
   other) to the final child.
2. Create a temporary registry with the last inherited mappings' enabled bindings.
3. Then for each next mappings set which inherits a previous in the chain:
   a. Remove all the mappings' disabled bindings first.
   b. Then add all the mappings' enabled bindings.
4. Use the final child’s metadata.

Note that strict mode and FV are properties of a mappings JSON that are lost after deserialization. This means there
would be nothing preventing mappings from inheriting from others with a different FV if multiple FVs were supported.
Also, each individual mappings set in the chain decides if it uses strict mode and that only applies to it.

Feature flags inherit the parent's feature flag if the child feature flag is not specified, otherwise, they use the
child's feature flag.

The entire contents of the `meta` object value are not inherited and are entirely determined by the last child in the
inheritance chain.

Currently, builtin mappings can use inheritance in the code, but they currently do not do so, as inheritance is
not needed and builtin mappings should themselves be a complete source of truth.

## Sharecode Syntax

### Encoding Format v2

Sharecodes follow the format of `CDS:EV2:<base64urlNoPadding(gzip(JSON))>:<hex(sha3-224(JSON))>`. Note that if `gzip`
decompresses the data and it would be `10mb` or more, an exception will be thrown (this behavior is to prevent zip bomb
exploits and means the maximum decreased sharecode is `9,999,999 bytes`). The segments are as
follows:

| Segment (in order) | Description                                                                                                                                                                                                                        |
|:-------------------|:-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `CDS`              | The prefix for a `CMD + Delete Sharecode`.                                                                                                                                                                                         |
| `EV2`              | The version of the sharecode encoding format (currently `2`). This represents how the sharecodes are encoded, and is different than the `FV` (Format Version) of the mappings JSON files which represents the JSON schema version. |
| the payload        | The `Base64url` encoded (Using the `java.util.Base64` implementation with url encoder and no padding) `gzip` compressed payload of the mappings JSON after being re-serialized without whitespace/pretty-printing by GSON.         |
| the checksum       | The `SHA3-224` checksum, in an uppercase hexadecimal format, of the uncompressed mappings JSON as UTF-8 bytes after being re-serialized without whitespace/pretty-printing by GSON.                                                |

### Encoding Format v1

Sharecodes used to follow the format of `CDS:EV1:<base58(gzip(JSON))>:<decimal(crc32(JSON))>`. This format is still
supported for decoding. 
Note that the gzip decompression cap from the `EV2` section also applies to `EV1`. The segments are as follows:

| Segment (in order) | Description                                                                                                                                                                                                                      |
|:-------------------|:---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| `CDS`              | The prefix for a `CMD + Delete Sharecode`.                                                                                                                                                                                       |
| `EV1`              | The version of the sharecode encoding format (`1` in this). This represents how the sharecodes are encoded, and is different than the `FV` (Format Version) of the mappings JSON files which represents the JSON schema version. |
| the payload        | The `Base58` encoded (using the Bitcoin Base58 alphabet) `gzip` compressed payload of the mappings JSON after being re-serialized without whitespace/pretty-printing by GSON.                                                    |
| the checksum       | The `CRC32` checksum, in an unsigned decimal number format, of the uncompressed mappings JSON as UTF-8 bytes after being re-serialized without whitespace/pretty-printing by GSON.                                               |

### Example

`builtin:mac` sharecode:
`CDS:EV2:H4sIAAAAAAAA_62WUW_aMBDHv0pk8TZA1bS98JYm2VopEJSkZdVURcY5wGriRLbDhhDffQ7QyIyEhpI3Yv_v5_-dj5O3aLFGo-99JCSnRKKR5AX0UQoSo9EWMZwCGqExJkaK85yypUB9hAu5yrha7_VIGkcxJCCh11M7MQjCaS5pxtT2lMNgXrA4gbgKNxYZVx_EC4ZKvwYuDtozVEIJMFGebuaYrGDwdXhneL5hWYP7l8G34Z3SEA4xlaLUsI1BMqaSmBcy48KQmWGNbeOLYe-R5WE0VkJ1tPopNkJCqgJ_7xdedyopUroWZdYT8zkKnV9hFISmHyrRFr3BRgUXeRlb5MCtLE0xi9_rhRPpHbNe4ESoFbGiC3n82r32UeC4XTHL7RJZ2XQmtgaMsz_sdpu3M3Wb7uPEiVznh554Akp1i8-uoGdG_cefDzqU0-WqA6udYHWzM8-3WxXgiNCgh1PqrHYFPTPaLv2rrXaCfTdrN7TVHJM3ocYQtLyuE9b_Dg9D7kpS3bU0u6pP94TV0lUzqRoVT9PL4-wcUd_SFdD2ZpOPhk9bqPfsR2ULWg-m_8m2bvhfn5A_24UX2GU5OnOtl6MCd2NaR9sNnq_p1AslsZuct27eD-6yk36up3bR1Cdky5u-aEBSO1Aq8ZNerr8XtVMzCB1Nvb6oVt3kWGFkuq4WghtC1DtrkeDl_pWVqccfpzE8Y0aTBE_wmi6xPpsJz4RwKYOALtlYyVNg1QuVKekaArlJYJbx-D5T70zMKYjjUbt_BF9c9NoKAAA:3E04D64F08386F7DE369BDE50FC099C1F1E4DCD5EF3A9EE2B6409036`
