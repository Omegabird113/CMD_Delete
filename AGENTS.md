# CMD + Delete Minecraft Mod Instructions for AI Agents

CMD + Delete is a Minecraft Java edition mod which fixes macOS text shortcuts and has grown to be a full text editing
framework.

## Version support

Each Minecraft backport is its own git branch. Master is currently 26.4-26.4.1 on Java 25.

The git branch and `+mc` mod version suffix are named off of the minimum Minecraft version supported on the branch and
the maximum version supported is the one primarily tested.

Here are the currently supported branches: `master` (main/default branch), `26.3`, `26.1`, `1.21.11`, `1.21.9`,
`1.20.5` (max version is `1.21.5`), and `1.20` (max version is `1.20.1` and this branch uses forge instead of NeoForge).

Note that you should always verify your git branch and gradle.properties for exact info.

## Useful Gradle Tasks

- `common:build` - builds core code & runs core tests
- `<platform>:build` - builds platform's code
- `<platform>:runClient` - runs a platform's client
- `fabric:runCiClient`/`neoforge:runClient -Dcmd_delete.ci.stopMinecraftAfterLoad=true`/
  `forge:runClient -Dcmd_delete.ci.stopMinecraftAfterLoad=true` - commands to run a client that stops after initializing
  the mod (this is ideal to test basic loading but not real mixin/in-game logic).

`<platform>` can normally be `fabric` or `neoforge` except on `1.20` branch where it can be `fabric` or `forge`.

## Contribution Workflow

All agents, when writing changes, should follow the workflow of:

1. Read all necessary files to understand how to make a change.
2. Read `CONTRIBUTING.md` for rules and a style guide.
3. Read from the user-facing technical documentation in the `docs/` directory if needed or it would help.
4. Make the changes within your sandbox.
5. Use tools to check for IntelliJ warnings and run the IntelliJ formatter if possible.
6. Run the `common:build` gradle task to run the JUnit test suite and ensure Javac passes.
7. If Mixin code or platform-specific code was touched or the user asks, run a client task to test Minecraft.
8. Verify over again that you have completed all tasks the user asked for and that you are confident that your code
   works as intended.
9. Look at the `git status` & `git diff` commands to remove unwanted changes you are responsible for.
10. Submit the changes for review to the user.

## Agent Specific Rules

- NEVER TOUCH PROJECT SETUP, THE JDK OF THE USER, OUTSIDE THINGS ON THE COMPUTER, OR DEPENDENCIES WITHOUT EXPLICIT PRIOR
  PERMISSION OF THE USER. Note that you may set up your own or change your jdk/gradle settings as needed within your own sandbox.
- Make sure you conform to the project's existing style and style guide.
- Avoid generating user facing texts or assets other than minor docs changes with the associated
  implementation changes or things approved by a user.

## Other Stuff

- The docs are built with Zensical.
- The license is Apache-2.0 for code, CC BY 4.0 for docs, & Apache-2.0 or CC BY 4.0 at user's choice of which to comply
  with for builtin mappings.
- GitHub is the hosting platform for code, for issues, for PRs, and for the docs site via GitHub pages.
- GitHub workflows are used heavily and may need modified if you are asked to make tooling changes or do a Minecraft version port.
- Use `./gradlew` for Gradle commands in bash-based shells and `gradlew` on Windows. 
