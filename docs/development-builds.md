# Akropia Dev: automatic development updates

Development, integration and publication use **`main`**. After a completed task
has been checked, its changes are committed and pushed as part of the normal
workflow. Pushes containing changes outside `docs/` start native distribution
builds automatically. Documentation-only pushes publish the website and retain
the current game download under the [CI filtering contract](#ci-filtering). The game
becomes available after the build and publication checks finish; saving a file
or creating a local commit alone does not publish it.

The **Akropia Dev** launcher checks for the latest successful development build
when opened, downloads it if necessary, and starts the game. Install the launcher
once on the computer where you play. That computer does not need the source
checkout, Maven, a separately installed Java runtime, or access to the development
Mac mini.

## Downloads

- [Akropia Dev for macOS](https://github.com/jajir/microcol/releases/download/dev/Akropia-Dev-macos.zip)
  (pending publication)
- [Akropia Dev for Linux](https://github.com/jajir/microcol/releases/download/dev/Akropia-Dev-linux.tar.gz)
  (pending publication)
- [Development channel and current build](https://github.com/jajir/microcol/releases/tag/dev)
- [Build progress and failures](https://github.com/jajir/microcol/actions/workflows/dev-builds.yml)

The two Akropia launcher links name assets that the next verified publication
after [R-0389](requirements/done/R-0389.md) creates; until that publication is
verified they do not resolve. Builds and launchers published before the rename
remain in the development channel under the former product name; an installed
launcher from that time does not look for the Akropia assets, so install the new
launcher once it is published.

The macOS launcher selects Apple Silicon or Intel automatically. Linux builds
currently target x86-64. The release page also links to DMG and DEB installers
for manual installation. The launcher uses a ZIP of the Mac application or the
portable Linux archive, so ordinary updates do not require mounting a disk image
or replacing a system package.

## Install once, then open the game

On **macOS**, download and extract the launcher ZIP, then move **Akropia Dev.app**
to Applications (or your personal Applications folder). Open that app whenever
you want to test the current game. The included **Akropia Dev.command** is an
alternative that displays download progress and errors in Terminal.

On **Linux x86-64**, extract the launcher archive and run:

```sh
./akropia-dev/install.sh
```

This installs into your user account and adds **Akropia Dev** to the application
menu; it does not require `sudo`. You can also run the extracted
`akropia-dev/akropia-dev` directly. Linux needs Bash, curl, tar, sha256sum and the
usual JavaFX desktop libraries, including GTK 3. Java is bundled with the game.

The first start needs internet access and downloads roughly 60 MB. Later starts
download a game archive only when its build ID changes. If a first download
fails, reconnect and open the launcher again. On macOS, a failed Finder launch
shows a dialog and adds one short record (time and exit status, no console
text) to `~/Library/Logs/Akropia/akropia.log`; the launcher's console output
is not kept, so no player or save text is copied. That log is bounded to three
files of 5 MiB and also holds the game's own failure records, see
[local diagnostics](diagnostics.md#macos-launcher).

The command-line launcher supports:

| Option | Behavior |
| --- | --- |
| `--check` | Show the available build without installing it. |
| `--update-only` | Download and install the current build without starting the game. |
| `--status` | Show current/previous builds and the local storage location. |
| `--rollback` | Select the previous installed build and hold back the rejected build until a different one appears. Open the launcher again to play. |
| `--version` | Show the bootstrap launcher's version. |

On macOS, pass these options to `Akropia Dev.command`; the installed Linux
command is normally `~/.local/share/akropia-dev/launcher/akropia-dev`.

## What happens after a change

1. A locally checked change is pushed to `main`; model compatibility and
   documentation checks run. Full regression and game delivery run at 02:17 UTC
   when relevant changes exist, or through an explicit manual workflow run on
   main. Manual runs default to tests only; select the publication option for
   game delivery. This is 03:17 in Prague in winter and 04:17 in summer; GitHub may delay
   scheduled execution. See [CI selection](#ci-filtering) and the
   [latest test report](test-results.md). Ordinary development does not wait for
   or inspect remote CI results.
2. GitHub Actions checks the launcher and publication logic and runs the
   [functional player scenarios](functional-tests.md), then uses JDK 25 and
   Maven to build the macOS ARM64, macOS Intel and Linux x86-64 packages from the
   same source commit. Failed builds do not become the current development build.
3. Successful outputs are uploaded to a separate prerelease identified by
   `dev-<run-number>-<commit-prefix>`. Published per-build assets are not replaced
   with files from another commit.
4. Only after those outputs are available does publication update the small
   manifest in the `dev` release. Publication is serialized and checks source
   freshness, so an older workflow finishing later cannot roll the channel back.
5. On its next launch, Akropia Dev checks that manifest and selects the archive
   matching the local operating system and CPU. It verifies the SHA-256 checksum,
   extracts into a new build directory and then switches the current installation.

A running copy is not overwritten. If the update cannot be downloaded or
validated, an existing cached installation remains available. The previous
installation is retained for rollback. This does not prove that every new game
feature is bug-free: publication checks establish a tested build, while gameplay
still needs testing.

The launcher checks at startup. It does not install a background polling service
or interrupt a running game when another commit is published. The initial
launcher is a separate bootstrap download; game updates do not silently replace
its own code.

Ordinary tasks finish under the [local acceptance policy](publishing.md#local-acceptance-policy),
without waiting for CI. When the user explicitly requests verified publication, use the [completion watcher](ai/completion-callbacks.md#github-actions)
for each exact pushed-commit run. Its callback resumes verification; it never
replaces job/artifact/manifest checks or reruns/cancels remote CI automatically.

## Full functional regression budget

[R-0375](requirements/done/R-0375.md), agreed on 2026-10-31, gives each full test
group **four hours (14,400 seconds)**. The verifier shares a **255-minute
(15,300-second)** deadline across setup, model/UI execution and cleanup. The
Actions job has **270 minutes**, reserving a further 15 minutes for summaries
and artifact uploads before GitHub terminates it. CI uses one UI worker:

```sh
bash scripts/ui-tests/verify.sh --workers 1 --timeout 14400 --total-timeout 15300
```

The container links each module's usual Surefire directory to the mounted
result path before running tests on its clean source snapshot. Completed XML survives interruption;
a currently written file may be incomplete. The report counts other valid XML
and retains failure/incomplete status. Screenshots and the exit marker still
have final export checks. A longer budget does not fix gameplay failures or
waive complete reports and exact-revision distribution gates.

The former 90-minute CI limit from [R-0249](requirements/done/R-0249.md) and
60-minute limit from [R-0247](requirements/done/R-0247.md) remain historical.
Local verifier defaults remain 5,400 seconds per build/test group unless given
an explicit budget; local smoke always has a maximum total of 420 seconds.
Native packaging and targeted stability campaigns retain their budgets.

## Run full tests manually

1. Open [Actions → Full regression tests](https://github.com/jajir/microcol/actions/workflows/dev-builds.yml).
2. Select **Run workflow** and branch **main**.
3. Leave **Package and publish development builds after tests pass** unchecked.
   This is the default: run model/JUnit and complete UI/support tests, generate
   their summaries and refresh the public report; skip packaging and game publication.
4. Select **Run workflow**. Follow **Functional player scenarios**, its job summary,
   `test-summary-<attempt>` and `tests-functional-<attempt>` artifacts, or the
   [public test report](test-results.md).
5. Check the publication option only when deliberately requesting game delivery.
   All existing platform and exact-revision gates then apply. Scheduled nightly
   runs retain publication after successful tests and platform checks.

Preparing this workflow does not run full regression. A manual run is explicit
and unconditional; the nightly schedule retains its change filter.

## CI filtering

1. **Agreed on 2026-10-30, [R-0364](requirements/done/R-0364.md):** the development
   workflow has one daily schedule at 02:17 UTC and manual dispatch. It does not
   run on every push. Only main is eligible. One full run finishes at a time;
   only the newest pending request is retained.
2. **Amended on 2026-11-30:** a scheduled run may skip game testing, packaging and
   publication only when the latest actual regression has a completed successful
   functional job and valid passing summaries for both model/JUnit and full UI/support.
   It then compares the entire revision range: an unchanged revision or a complete
   difference containing only paths under `docs/` can be skipped. Earlier code
   changes cannot be hidden by a final documentation-only commit. Failed, canceled,
   incomplete or missing results (including expired summaries) require another full
   run even when the revision is unchanged. Explicitly skipped functional jobs are
   not new baselines; an older success never hides a newer failed attempt. Manual
   dispatch always runs the tests. The planning log and workflow summary explain
   the decision and link the preceding actual attempt; a skip states that no tests
   ran in that invocation and does not claim a new pass.
3. The existing [push classifier](../scripts/ci/game_changes.py) still controls
   the Java compatibility matrix. Unknown/non-doc paths, invalid comparison data
   and manual runs require those checks. The nightly adapter is
   [regression.py](../scripts/ci/regression.py); unknown plan errors fail the job
   rather than claiming a verified skip. No additional UI subset is substituted
   for the complete nightly selection.
4. Full regression reuses the frozen-source Docker verifier with all model/JUnit
   tests, including ConnectorTest, and one complete UI/support group. Native
   packaging and launcher checks start only after the full regression passes,
   for scheduled runs or when manual publication is explicitly selected.
   The [expanded time budgets](#full-functional-regression-budget) and all
   exact-revision publication gates apply. If main advances before promotion, the publisher retains the
   previous distribution; the completed test result still describes its own SHA.
5. The README links two [public test-count badges and a report](test-results.md).
   Both groups come from the same most recent attempted full regression, including
   failures. The separate push-model badge links the compatibility checks. Pages
   refreshes on pushes and full-run start/completion; no test-result commit is
   written to main. Summary artifacts last 90 days; detailed evidence lasts
   14 days. Missing/expired evidence, skips, cancellation and untested newer main
   are never presented as complete current success. Each rerun has its own summary
   and detailed artifact names, preserving failed attempts.
6. Ordinary tasks still finish with local acceptance. Do not watch or repair
   remote CI without explicit instruction. A push, scheduled run, green old badge
   or local smoke pass does not prove a new distribution or website was published.
   Historical evidence, including the former every-push policy, remains unchanged.

### Regression status correction — 2026-11-30

1. The planner now requires a successful functional job and complete passing
   model/UI summaries before skipping an unchanged revision. The README replaces
   the generic workflow-status badge with a history link; the actual result badges
   remain authoritative. Existing failed attempts retain their original results.
2. Local acceptance on base `41650ce9ad73` plus this change: all 28 CI-tooling tests
   passed, including retry/skip decisions and report generation. All 4,936
   model/JUnit tests passed in a 155.994-second verification; the fixed smoke
   selection passed all 23 cases (10 player scenarios and 13 support checks) in
   281.605 seconds, within the 420-second budget. Both phases had zero failures,
   errors or skips. Reports: `target/verification/run-p_un14lf/` (model) and
   `target/verification/run-4jyrouxp/` (smoke). Tested script sources match the change.
3. This is tooling and reporting acceptance. No full local or remote regression
   was dispatched, and Pages publication was not verified. The six UI errors from
   the [27 November regression](https://github.com/jajir/microcol/actions/runs/45928072937)
   remain unresolved; this change does not claim a full regression pass.

## Build identity and saved games

Each development build has an immutable release tag and source commit. The game
version remains the Maven version, such as `0.7.0-SNAPSHOT`, and the Settings
version display includes the CI build ID. Use that ID when reporting a problem;
the shared snapshot version alone does not identify the tested change.

Application downloads and saved games live in different directories. Updating
an application does not delete `~/.akropia`, where the game stores its files.
The current development and manually installed game use the same saved-game
location. Before testing changes that affect save compatibility, back up important
saves. Returning to an older binary does not reverse a newer save-file format.

Downloaded applications are stored in
`~/Library/Application Support/Akropia Dev/versions/` on macOS and
`${XDG_DATA_HOME:-~/.local/share}/akropia-dev/versions/` on Linux. Builds are kept
in separate directories and are not automatically deleted, because a running
game may still use an older directory. To reclaim space, close all game instances,
use `--status` to identify current and previous builds, and remove only older
build directories you no longer need. Do not remove the launcher or `state.tsv`.

## macOS trust and signing

These development packages currently have **no Developer ID signature or Apple
notarization**. macOS may require you to approve the launcher and a downloaded
build in System Settings → Privacy & Security after attempting to open it.
Follow [Apple's instructions for opening a trusted app](https://support.apple.com/en-us/102445).
The launcher does not disable Gatekeeper or remove quarantine attributes.

Automatic building and updating do not require a paid Apple account. Developer ID
signing and notarization can be added to the CI build later to improve the
installation experience; the user's personal testing computer does not need its
own developer membership. An Apple Developer account or TestFlight is not the
update transport used here.

## Implementation and operation

The [development workflow](../.github/workflows/dev-builds.yml) runs Maven builds
and then publishes their verified outputs. Packaging belongs to the native Maven
modules and [akropia-launcher](../akropia-launcher/pom.xml): Assembly creates
ZIP/TAR downloads, resource configuration supplies metadata and icons, and AntRun
creates SHA-256 sidecars. Each module writes its release assets into
`target/dev-assets/`; GitHub Actions collects those files without repackaging them.

[akropia-build-tests](../akropia-build-tests/pom.xml) runs Java/JUnit checks of
the actual launcher packages and publication behavior. Its native profiles run
Failsafe checks after the game packages exist, including archive permissions and
paths, real game test counts, the bundled JVM, and Linux startup under Xvfb.
The workflow calls `mvn verify` so these checks must pass before upload.

A separate required `functional` job runs `akropia-test` and its game dependency
inside the same Docker image used for local UI tests, on JDK 25 with TestFX
and native Glass under Xvfb with Openbox. It includes all numbered player
scenarios, uploads
fresh Surefire reports as `tests-functional-<attempt>` even on failure, and gates the
`publish` job alongside build-tool and native checks. The exact commands and
scenario maintenance rules are in the [functional test contract](functional-tests.md).

The [publisher](../scripts/distribution/publish.sh) uses Bash, `gh` and `jq` to
check Maven's checksums, assemble the cross-platform manifest, upload releases,
and promote the current development build. GitHub publication stays outside
Maven's local packaging lifecycle. The publisher preserves completed build
assets on retries, verifies remote checksums, and updates the stable manifest
only after every platform is available and the source is still current.
The `.sha256` sidecars are build inputs for this verification; published releases
include the consolidated `SHA256SUMS` and the unchanged launcher manifest format.

The [launcher sources](../scripts/launcher/) own update and launch behavior on
the player's computer. Their download URLs and manifest contract remain stable
across the migration to Maven. The game distribution workflow needs no Python;
the separate documentation workflow uses MkDocs. See
[Building distributions](distribution.md) for local Maven commands and outputs.

GitHub-hosted runners perform these builds, not a persistent runner on the Mac
mini. Builds have read access to the repository; only the publication job receives
write access to release contents. No personal access token is installed on a
player's computer. Downloads use the public GitHub releases over HTTPS.

The `dev` release is the stable channel address; it is marked as a prerelease.
Use its explicit link rather than GitHub's generic “latest release” shortcut.
The manifest identifies all three platforms from the same build and contains
only data; the launcher never executes manifest contents as shell code.
Checksums detect incomplete or mismatched downloads; trust still depends on the
project's GitHub account and release publishing permissions.

Documentation has its own [Pages workflow](publishing.md). A successful website
deployment does not establish that native packages were published. Check both
workflow results for the pushed commit before reporting a task as published.

## Verification

### Maven migration

On **11 October 2026**, the migrated pipeline passed on macOS 27 ARM64 and in
an isolated Ubuntu 24.04 x86-64 container, using Maven 3.9.12 and JDK 17. Each
native verification run passed **601 game tests**, **31 build-tool unit tests**,
**one launcher-package integration test**, and **one native integration test**,
with no failures, errors or skipped cases. The native checks validated archive
layout and executable modes, installer signatures and SHA-256 sidecars, and
executed the Java runtime extracted from the archive. Linux additionally opened
a usable production game window under Xvfb.

A clean `mvn -pl akropia-build-tests -am test` separately passed its 31 behavior
tests without prebuilt archives. `verify` then packaged and checked both
bootstraps through Failsafe. Launcher packaging also passed a repeated run that
removed stale output. The documentation passed six link-hook tests and a strict
build of the staged source tree. Local logs and reports are retained under
`$PRE_R0389_LOGS/maven-distribution/2026-10-11/`.

The disposable Linux test host required `jq`, `unzip` and `x11-utils` in addition
to its existing packaging libraries; CI declares these dependencies explicitly.
These local results do not establish publication or Intel Mac compatibility:
check the corresponding commit's three-platform Actions run and development
channel before treating it as a delivered update. Gameplay, audio and the
legacy TestFX suite were outside these packaging checks.

### Initial delivery

Local checks on **11 October 2026** used macOS 27 ARM64, JDK 17.0.18 and Maven
3.9.12. The integrated Mac distribution build passed **601 game tests**. The
publication contract passed **13 tests**, the launcher passed **12** download/cache/
rollback fixture tests, and the documentation passed six link tests plus a strict
MkDocs build. The actual Mac app archive passed the launcher's checksum,
extraction and executable checks. A disposable Ubuntu x86-64 container opened
the extracted Linux game under Xvfb and observed its application window and
production-mode startup.

These local checks are separate from GitHub publication. For a specific commit,
follow its [Actions run](https://github.com/jajir/microcol/actions/workflows/dev-builds.yml)
and the build/commit recorded in the [development channel](https://github.com/jajir/microcol/releases/tag/dev).
A successful native build with a failed publishing job is not an available update.
Local evidence is retained under `$PRE_R0389_LOGS/dev-delivery/2026-10-11/`
and `$PRE_R0389_LOGS/dev-ci-smoke/`.

The user subsequently confirmed that Akropia Dev opened the game on their
MacBook after approving it in macOS. This is a user-reported launch result;
full gameplay and audio are not covered by the automated checks. The packages
remain unsigned and unnotarized.

## Backlog batch publication — 2026-10-19

1. [Build 187](https://github.com/jajir/microcol/releases/tag/dev-187-d54d7ec69adc) publishes the ten-requirement batch at commit `d54d7ec69adc675bb74a2568b45059ba78bdd26d`, including the portable Windows diagnostic test fixture.
2. [Run 39285105777](https://github.com/jajir/microcol/actions/runs/39285105777) passed checks, full functional scenarios, Linux x86-64 and both macOS architecture packages, and publication. The release contains all three archives, installers and checksums; the `dev` manifest names that exact build and commit.
3. Compatibility run `39285105764` reports success; Windows/JDK 11 logs explicitly verify 2,585 passing model tests and packaging. Documentation run `39285105732` completed both build and deployment successfully.
4. Build 186 remains available separately; its freshness guard correctly left the channel unchanged while the newer source was pending. A transient GitHub TLS timeout interrupted the build-187 watcher, not CI; reconnecting verified the same run without restarting it.
