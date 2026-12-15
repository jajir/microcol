## Game session ownership — 26 November 2026

The game module now owns ordinary sessions in `org.akropia.model.game` and
save persistence in `org.akropia.model.game.po`. Campaign screens, mission
registries and campaign progress storage have been removed. The former three
campaign worlds are test resources only, named `fixture-arrival-world`,
`fixture-army-world` and `fixture-developed-world`, in both the game unit-test
module resources and the functional-test module resources. They are no longer
part of the shipped game resources. Module boundaries and distribution
packaging stay unchanged.

# Maven modules and build outputs

Akropia has one parent POM and nine child modules. Seven are shared modules;
the macOS or Linux profile selects the matching native distribution module on
that host. The distribution pipeline assembles the game, makes it a Java module,
links a Java runtime, and packages the result with `jpackage` and Maven Assembly.

This overview describes the configuration as of 11 October 2026. Output paths
below describe configured products; [distribution verification](distribution.md#verification-evidence)
records actual build and launch evidence. The linked POMs remain the source of
truth, and [Building macOS and Linux distributions](distribution.md) owns the
build commands and release limitations.

Since [R-0389](requirements/done/R-0389.md) every module directory and artifact uses the
`akropia-` prefix, the parent is `org.akropia:akropia-root`, Java packages start
with `org.akropia` and the Java module is `akropia.game`. Only links that address
the unrenamed GitHub repository and its Pages site keep the former name.

For responsibilities inside the game and test modules, use the
[Java package map](architecture.md). It distinguishes game rules, player state,
AI decisions, UI, persistence and the existing cross-layer exceptions.

The optional `ux-playtesting` Maven profile adds [akropia-ux-test](../akropia-ux-test/pom.xml). It owns the isolated Codex desktop player, its tooling checks and Docker lifecycle. It produces independent evidence in `akropia-ux-test/runs/`, outside Maven clean and ordinary regression. It has no game-model or TestFX dependency. See [UX playtesting](ux-playtesting.md).
Player profiles are separately selectable; each run exports a structured report, a portable HTML gallery and a ZIP with evidence and saved games. See [profile selection](ux-playtesting.md#profily-hracu-20-listopadu-2026).


## Module overview

`<version>` in filenames means the Maven project version, currently
`0.7.0-SNAPSHOT`. Paths are relative to the repository root.

| Module | Responsibility | Main configured outputs |
| --- | --- | --- |
| [akropia-root](../pom.xml) | Parent and reactor: shared versions, compiler settings, plugin configuration, and the list of modules. Packaging is `pom`. | Parent POM; no application binary. |
| [akropia-game](../akropia-game/pom.xml) | Game logic, JavaFX UI, resources, unit tests, the [ArchUnit model boundary](architecture.md#automaticka-hranice-modelu) (test scope only), and the `org.akropia.diagnostics` [local failure log](diagnostics.md) (bounded to three files of 5 MiB under the platform log directory, outside saved games). | `akropia-game/target/akropia-game-<version>.jar`; `akropia-game-<version>-jar-with-dependencies.jar`, `-sources.jar`, and `-javadoc.jar` in the same directory. |
| [akropia-test](../akropia-test/pom.xml) | GUI and integration tests using TestFX and Monocle, plus shared test support. | `akropia-test/target/akropia-test-<version>.jar` for main-source support code; test results in `akropia-test/target/surefire-reports/`. This is not another game distribution. |
| [akropia-module](../akropia-module/pom.xml) | Converts the game JAR with dependencies into the explicit Java module `akropia.game`. | `akropia-module/target/akropia-module-<version>.jar`, containing the game, dependencies, and `module-info.class`. |
| [akropia-dist](../akropia-dist/pom.xml) | Uses the modular game to create a linked image with its own Java runtime. | `akropia-dist/target/dist/`, including `bin/launcher` on Unix; also a helper `akropia-dist-<version>.jar` in `target/`. |
| [akropia-dist-macos](../akropia-dist-macos/pom.xml) | Packages the linked runtime as a macOS application, disk image and updater ZIP. Selected on macOS; packaging is `pom`. | `akropia-dist-macos/target/app-image/Akropia.app`, DMG in `target/packages/`, and ZIP/DMG assets with SHA-256 sidecars in `target/dev-assets/`. |
| [akropia-dist-linux](../akropia-dist-linux/pom.xml) | Packages the linked runtime as a Linux application, Debian installer, and portable archive. Selected on Linux; packaging is `pom`. | `akropia-dist-linux/target/app-image/Akropia/`, DEB in `target/packages/`, portable TAR, and TAR/DEB assets with SHA-256 sidecars in `target/dev-assets/`. |
| [akropia-launcher](../akropia-launcher/pom.xml) | Assembles the existing Bash updater, wrapper, metadata and icons into platform-independent bootstrap downloads. Packaging is `pom`; no game or Java runtime is bundled here. The macOS wrapper discards console output and adds only a fixed failure record to the [local diagnostic log](diagnostics.md#macos-launcher). | `akropia-launcher/target/dev-assets/Akropia-Dev-macos.zip`, `Akropia-Dev-linux.tar.gz`, and SHA-256 sidecars. |
| [akropia-build-tests](../akropia-build-tests/pom.xml) | Java/JUnit checks for updater behavior and release publication; optional native package verification, Linux startup tests, and packaged diagnostic checks (start record, startup-failure record, record privacy and size). | `target/surefire-reports/`, `target/failsafe-reports/` and `target/native-smoke/` within the module. Its helper JAR is not a player download. |
| [akropia-site](../akropia-site/pom.xml) | Legacy Maven website built from APT pages, static resources, and PlantUML diagrams. Packaging is `pom`. | `akropia-site/target/site/` during the Maven `site` lifecycle. No game binary. |

## From game code to a distribution

The shared [local Docker test lock](../scripts/ui-tests/local_slot.py) serializes
host-side test jobs across worktrees and recovers their process groups and owned
containers. Completion supervision and the direct UI-test shell entry points use
it; it is development tooling, not game runtime or a background service. See the
[operating contract](ai/completion-callbacks.md#local-docker-test-lock).

The [completion runner](../scripts/codex/run.py) is host-side development tooling,
outside Maven and game packages. It supervises existing worker/Docker/CI commands
and queues a result to the originating Codex task. Per-run request, logs, result
and notification records remain in the operator log directory. Its standard-library
tests run in documentation CI; [operations](ai/completion-callbacks.md) owns usage
and limits. It does not perform acceptance, change model profiles or publish builds.

The [local worker launcher](../scripts/local-worker/worker.py) is development
tooling outside the Maven modules. Its [profile](../.codex/local-worker/profile.json)
and [Modelfile](../.codex/local-worker/Modelfile) configure medium/64k execution.
The launcher supports diagnosed high/64k escalation without resetting task budgets;
explicit [GPT-OSS high](../.codex/local-worker/gpt-oss-high/profile.json),
[GPT-OSS high with 64k output](../.codex/local-worker/gpt-oss-high-64k/profile.json) and
[Qwen comparison profiles](../.codex/local-worker/qwen2.5-coder-14b/profile.json)
use the same launcher and acceptance contract. Model capability checks reject
unsupported reasoning levels. The
per-attempt prompts, responses, runtime samples and application records stay in
the operator's log directory, never in game distributions. Its standard-library
tests run with the documentation checks. See [worker operations](ai/local-qwen.md)
for the contract and measured results.

```text
akropia-game: JAR with dependencies
    -> akropia-module: modular JAR
        -> akropia-dist: application + Java runtime + launcher
            -> akropia-dist-macos: Akropia.app + DMG + ZIP
            -> akropia-dist-linux: application directory + DEB + tar.gz

akropia-game -> akropia-test: GUI and integration tests
akropia-launcher: Mac and Linux Akropia Dev bootstrap archives
akropia-launcher + optional native package -> akropia-build-tests: verification
akropia-site: separate legacy website lifecycle
```

### Game and test products

The game module creates its JAR with dependencies in `prepare-package`, using
the Maven Assembly Plugin. Its manifest names `org.akropia.Akropia` as the
main class and `akropia.game` as the automatic module name. The ordinary JAR,
source archive, and Javadoc archive are created during packaging. The JaCoCo
report is also bound to `package` and writes to `target/site/jacoco/` when test
execution data is available. Surefire results are in `target/surefire-reports/`.

The JavaFX and Exec plugins provide developer launch commands in the game
module; those commands do not create an installer. The optional `sass` profile
is also a development tool: it writes CSS into `src/main/resources/gui/` and is
not enabled in a normal build.

The test module's `local` (default) and `ci` profiles both select the `ci` and
`local` test tags. Surefire includes all `TC_...` scenario classes and fails
when no tests are selected. The complete TestFX suite uses native Glass under
Xvfb/Openbox on Linux/JDK 25 in the shared Docker environment, locally and in
CI. Each container run exports logs and reports into a separate
`target/docker-ui/run-XXXXXX/` directory; module Surefire reports are under
`akropia-game/surefire-reports/` and `akropia-test/surefire-reports/` there.
This test image is not a player distribution. Monocle 17.0.10 supports targeted
headless checks, but cannot exercise the modified goods drag used by TC05/TC06.
Each test copies its initial settings
to `target/test-homes/`, preserving the source fixtures and personal settings.
The development workflow requires the functional job before publication.
See the [functional test contract](functional-tests.md) for the stable scenario
structure, commands and verification evidence. Compiled test classes are separate
from the helper JAR.

### Modular JAR

The module project copies the game JAR with dependencies during
`generate-resources`. During `process-resources`,
[compile.groovy](../akropia-module/src/main/groovy/compile.groovy) compiles
[module-info.java](../akropia-module/src/main/java/module-info.java) against
that JAR using Maven's JDK and the shared Java release setting, currently 25.
The script passes arguments without shell splitting and stops on compiler errors.
The Shade Plugin inserts the compiled descriptor into the final JAR during
`package`, replacing dependency descriptors.

The combined descriptor retains Log4j's runtime service consumers and providers
(logging provider, property sources, thread information, context data and watch
services). Their original descriptors are removed by shading; omitting these
declarations prevents the upgraded logger from starting as a named module.
Both the assembled game JAR and the module JAR declare `Multi-Release: true`
to retain the bundled libraries' versioned classes and support JDK 25 linking.

The JAR plugin recreates the input before each shading run, so repeated packaging
does not reuse the previous shaded output. The
`original-akropia-module-<version>.jar` backup is an intermediate product, not
another distribution. Generating `dependency-reduced-pom.xml` is disabled.

### Runtime image and native packaging

The distribution module copies the modular game into `target/modules/` and runs
Maven's JDK `jlink` through the Exec Plugin in `prepare-package`. It deletes the
old output first and waits for a successful link. The image is `target/dist/`,
with launcher name `launcher` and main class
`akropia.game/org.akropia.Akropia`. The linked roots are `akropia.game` and
`java.naming`; the runtime includes their required Java modules. Debug data,
headers, and man pages are omitted.

This step is part of the normal build; the old `travis-ci` profile no longer
controls it. `akropia-dist` also produces its helper JAR, and installing this
artifact is no longer skipped.

Each native module depends on `akropia-dist`, which orders the reactor when
building with `-am`. During `package`, it invokes `jpackage` first for the
application image and then for the DMG or DEB, reusing the linked runtime.
Both modules use Maven Assembly to create updater archives, retaining executable
launchers and runtime helpers. Maven also prepares release filenames and SHA-256
sidecars under each module's `target/dev-assets/`. The modules check the host OS, require
JDK 25, and clear previous application/installer output before creating it again.

Linux installer versions use the numeric Maven version without the snapshot
qualifier. macOS adds one to the major version because `jpackage` rejects a zero
major; the game version stays unchanged. See the exact mapping and paths in
[distribution outputs](distribution.md#outputs-and-player-launch). The Linux
archive retains the full Maven version and CPU architecture in its name.
Maven packaging remains local to `target/`; no release upload is part of this
lifecycle. The separate [development delivery workflow](development-builds.md)
builds and publishes outputs after conditional nightly full regression
on `main`, or on explicit manual dispatch. The shared
[CI filtering contract](development-builds.md#ci-filtering) retains the current
game distribution for documentation-only pushes.

### Launcher packaging and distribution checks

`akropia-launcher` uses ordinary Maven resource and assembly configuration to
package the shell sources from `scripts/launcher/`. The Mac bundle's `Info.plist`
is a source file; it does not need a metadata-generation script. AntRun checksum
tasks generate SHA-256 sidecars. These build-time files let the publisher verify
that uploaded assets are the exact Maven outputs.

`akropia-build-tests` runs behavior tests through Surefire during `test`. Its
launcher module dependency orders packaging before Failsafe inspects the actual
bootstrap downloads during `verify`. The `verify-macos` and `verify-linux` profiles
add the corresponding native module dependency and its Failsafe integration
test. Use `verify` to execute the archive checks; stopping at `package`
does not run Failsafe verification. The profiles are separate from the legacy
TestFX suite in `akropia-test`. See [the distribution commands](distribution.md#build-commands).

GitHub publication is a separate, explicitly invoked shell operation using `gh`.
The game distribution build, launcher checks and packaged-game tests do not need
Python. The documentation website continues to use MkDocs.

## Website versus application builds

`package` and `install` belong to the application build lifecycle. Maven website
generation uses the separate `site` lifecycle. In `akropia-site`, the inputs are
under `src/site/`; PlantUML reads `src/site/plantuml/**/*.txt` and also writes to
`target/site/`. The game and test modules have their own Maven report
configuration.

Keep `akropia-site` in its existing location. Its documentation remains a useful
design and development reference even where it is outdated. GitHub Actions
publishes only the Markdown documentation from `docs/` at `https://jajir.github.io/microcol/`;
`akropia-site` and previously generated Maven pages are excluded from publication.

The legacy GitHub site plugin is bound to `site-deploy`; `mvn site` alone does not
invoke it. These Maven website sources and report plugins are separate from the
Markdown documentation in `docs/`, whose current publishing workflow is described
in [Writing and publishing documentation](publishing.md). Publishing documentation
does not create or validate game distributions.

## Distribution boundaries

Local acceptance runs `scripts/ui-tests/verify.sh --model` for every model/JUnit
check, targeted UI scenarios for changed player behavior, and then `--smoke`
for support tests and the ten methods in `scripts/ui-tests/smoke.json`. Smoke does
not repeat model tests. With neither selection flag, the verifier performs the
complete regression, reused by nightly CI with one UI worker. It adds no Maven
module or game package. Frozen source, manifests, logs/XML/screenshots and
aggregate results remain in `target/verification/run-*/`; `scope` distinguishes
`model`, `precommit` and `full`. These are verification outputs, not distributable
artifacts. See the [smoke contract](functional-tests.md#pre-commit-smoke).

The linked runtime disables license-notice deduplication so updater archives
contain regular license files rather than symlinks, retaining all notices.

Application sources and the module descriptor target Java 25; local launch,
Docker/CI and native packaging use JDK 25 with JavaFX 25.0.5. Packages are specific to the build OS and
CPU architecture. A configured package format is not proof of compatibility with
all machines running that OS; see the
[distribution scope and remaining release work](distribution.md#distribution-scope-and-remaining-release-work)
for signing, Linux system libraries and platform validation, and
[development delivery](development-builds.md) for automatic publication.

The legacy [release guide](../akropia-site/src/site/apt/release.apt) describes
Java 8 and historical outputs. Keep it as a development reference; use the
current distribution page for the Maven packaging commands and outputs.

Native actors remain within `akropia-game`: the shared model owns native player/unit identity and turn boundaries, AI handles actionless native turns, and GUI renders only known identities. `akropia-test` covers the player-visible turn and Continue paths. No new module or build output is introduced; see the [package responsibility map](architecture.md) and [R-0151 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17027).

Rival trade remains in `akropia-game`: AI selects the bounded objective, while the model owns persistent identity, voyage and trade transactions. `akropia-test` verifies the real rival cycle and Continue. No module or build output was added; see [R-0091 evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17057).

The production rival factory stays in `akropia-game`; the passive replacement exists only in `akropia-test` for TC101 human-expedition isolation. Default gameplay and AI-specific tests retain real rivals. See [regression evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17063).

R-0065 work in progress (2026-10-21): `akropia-game` owns generated-world settings and geography/native population in `model.generation`, assembled through the existing scenario-loading path. `akropia-test` owns the setup/start/Continue scenario TC122. Targeted tests and visual review passed ([evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17084)); full batch regression remains pending. Build output responsibilities are unchanged.


## Main regression report outputs

[R-0364](requirements/done/R-0364.md) adds no game module or package. The existing
Docker verifier owns frozen source, inventory and validated model/UI reports.
`scripts/ci/regression.py` selects scheduled work and converts those results to
`target/test-status/summary.json`, a public Markdown report and two vector badges.
The single MkDocs Pages workflow publishes the report alongside documentation;
these generated results are not source commits or game distribution assets.
See [test-result semantics](test-results.md) and [nightly CI](development-builds.md#ci-filtering).

[R-0375](requirements/done/R-0375.md) keeps the same model/UI artifacts and adds no
game module. The Docker runner links each usual `target/surefire-reports`
directory to `<results>/<module>/surefire-reports` before invoking Maven on a
clean source snapshot. Completed XML and screenshots written there survive
interruption. Ordinary Maven invocations keep their default report directories.
Manual full regression defaults to tests only; nightly or explicitly selected publication retains the distribution gates.

Ukázky hlavního menu z první dodávky R-0454 jsou součástí `akropia-game`:
prostředky `demos/first-colony` obsahují autorský stav a JSON režii.
Nepřidává se nový modul ani formát hráčského uložení.

Ladicí okno Demo Studio je rovněž součástí `akropia-game`, spouštěnou
parametry stejné JavaFX aplikace; nevzniká další distribuční artefakt.
Ovládání a vstupy popisuje [architektura přehrávače](architecture.md#ladici-okno-scen-25-listopadu-2026).
