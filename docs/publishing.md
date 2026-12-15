# Writing and publishing documentation

## R-0416 duplicate field products capture — 2026-11-05

1. On base `c6732a69`, captured [R-0416](requirements/done/R-0416.md), status `new`: one row per available product in the selected colony field, including when current-field and best-field job offers share a destination. The user's screenshot and source inspection establish the reported duplication; no runtime reproduction or gameplay fix is claimed.
2. Documentation-only acceptance passed: all 14 consistency tests, zero failures/errors/skips; name audit with zero unexplained occurrences; strict MkDocs. Review confirmed the four chapters, source diagnosis, linked acceptance scope and documentation-only changes. Logs: `target/r0416/`. The checked source snapshot excludes unrelated trade-route work; model/JUnit, Docker UI and smoke are exempt for this documentation-only capture. Remote CI, Pages and distributions are not inspected.
3. Concurrent requirement capture reused R-0416: commit `5ae5937a` contains the duplicate-products requirement under a goods-layout commit title and backlog link. Preserve R-0416 for its actual committed content; restore the original goods-layout analysis verbatim from its originating chat as [R-0418](requirements/done/R-0418.md), changing only the ID, and repair the two backlog links. R-0417 belongs to the independently captured minimap requirement. Final documentation checks cover this reconciliation as well.

## R-0412 camera overscroll decisions — 2026-11-04

1. On base `cd8816dc`, updated [R-0412](requirements/done/R-0412.md), the shared UX contract and backlog with the user's answers: half the main map viewport width/height beyond each corresponding world edge, rendered as unexplored territory with a mysterious appearance and understandable inaccessibility. The blank-paper proposal is rejected. Minimap extent and camera-center targeting remain unchanged. The answered question is removed; status remains `new` and implementation is not authorized.
2. Documentation-only acceptance: all 14 consistency tests passed with zero failures/errors/skips, name audit found zero unexplained occurrences, and strict MkDocs passed. Reviewed the four-file scope, accepted values, unchanged minimap contract, removed question and preserved `new` status; `git diff --check` passed. Logs: `target/r0412-decisions/`.
3. This documentation-only update is exempt from model/JUnit, Docker UI and smoke. Runtime appearance, gameplay and remote CI/Pages/distribution publication are not verified; historical evidence is preserved.

## R-0410 edge cases and cross-platform shortcuts — 2026-11-04

1. On base `93dc47f5`, extended the [map-control inventory](map-controls.md) with FreeCol source inspection (v0.11.6 and development revision `85f3eb9a20fa`), Civilization III / Civilization IV: Colonization manuals, Freeciv21 shortcut documentation and the Wesnoth project wiki. Distinguished selection, activation and order cancellation; the remembered FreeCol double-click activation was not confirmed in the inspected map handlers. The older manual is explicitly separated from current development behavior.
2. Added recommendations for macOS/Linux/Windows using Apple, Microsoft, GNOME and KDE references: simple map keys, one ordinary modifier, visible alternatives, configurable shortcuts, focus boundaries and system/input-layout conflicts. Updated R-0410 and the UX entry point; status remains `new`. No new gesture or gameplay rule was approved or implemented.
3. Documentation-only acceptance: 14 documentation consistency tests passed with zero failures/errors/skips, the naming audit found zero unexplained occurrences, and strict MkDocs passed. Reviewed the four-file documentation diff and rendered comparison tables; `git diff --check` passed. Logs: `target/r0410-edge-cases/`. No executable source, assets, tests or configuration changed; model/JUnit, Docker UI and smoke are exempt. No live cross-platform gameplay test or remote CI/Pages/distribution verification was performed.

## R-0412 camera overscroll capture — 2026-11-04

1. On base `4e0b7fdc`, captured [R-0412](requirements/done/R-0412.md), status `new`, and the shared UX contract: overscroll belongs only to the main view; minimap gestures continue to target the camera center within the actual world. The minimap gains no padding, and its viewport outline is clipped to the world. Exact overscroll dimensions and appearance remain proposals for later refinement. No implementation was authorized or performed.
2. Documentation-only acceptance: all 14 consistency tests passed with zero failures/errors/skips, name audit found zero unexplained occurrences, and strict MkDocs passed. Reviewed the four-file documentation scope, four requirement chapters, links and distinction between agreed minimap behavior and proposed overscroll parameters; `git diff --check` passed. Logs: `target/r0412/`.
3. This documentation-only change is exempt from model/JUnit, Docker UI and smoke tests. Runtime behavior, remote CI, Pages and game distribution publication are not verified.

## R-0411 menu icon capture — 2026-11-04

1. On base `8785df30`, captured [R-0411](requirements/done/R-0411.md), status `new`: replace the in-game Menu door/exit glyph with selected variant 01, a black three-line hamburger. Recorded the accepted direction in the graphics catalogue and retained the vector proposal and two comparison references. Implementation has not started; the generated toolbar mockup is illustrative, not a runtime screenshot or a redesign of adjacent controls.
2. Documentation-only acceptance: all 14 consistency tests passed with zero failures/errors/skips, name audit found zero unexplained occurrences, and strict MkDocs passed. Reviewed the requirement structure, links, SVG source and documentation-only diff; `git diff --check` passed. Logs: `target/r0411/`.
3. Model/JUnit, Docker UI and smoke are exempt for this documentation-only capture. Production export, runtime visual acceptance and gameplay checks remain future implementation work. Remote CI, Pages and distribution publication are not inspected or claimed verified.


## R-0410 main-map interaction inventory — 2026-11-04

1. Inspected source revision `953992ffa0fcd50e07a09f267fe73cf099bc983d` and added the [main-map inventory](map-controls.md): current gestures, unit and city operations, all 35 declared unit types, state-dependent colony access, and sourced FreeCol/Civilization VI/Old World comparisons. [R-0410](requirements/R-0410.md) remains `new`; proposed input mappings are not accepted implementation. The user's exact blocked-colony save was not reproduced.
2. Documentation-only acceptance: all 14 documentation consistency tests passed with zero failures/errors/skips, naming audit found zero unexplained occurrences, and strict MkDocs passed. Reviewed the five-file documentation scope, requirement structure, operation/type tables and source references; `git diff --check` passed. Logs: `target/r0410/`.
3. No executable source, tests, runtime assets or build configuration changed. Model/JUnit, Docker UI and smoke are exempt for this documentation-only task. Remote CI, Pages and game distributions were not inspected; this record does not establish publication or a new gameplay test pass.

## R-0402 accepted identities and unchanged calendar — 2026-11-03

1. On base `5356b7f7`, recorded the accepted answers in [R-0402](requirements/done/R-0402.md): eight local animal/color directions, the complete four-power/eight-people identity mapping with existing profiles and settlement mechanics preserved, and the homeland narrative and terminology. The user explicitly kept the calendar unchanged, including displayed dates, progression, seasons and scoring/end boundaries; expedition-year numbering was not accepted. Updated the graphics contract, R-0403 mapping, gap analysis and backlog. R-0402 chapter 4 now contains None; status remains `new`.
2. After a power interruption, reviewed the surviving uncommitted documentation and completed local acceptance: all 14 consistency tests passed with zero failures/errors/skips, name audit found zero unexplained occurrences, and strict MkDocs passed. Checked requirement structure, rendered tables and the explicit calendar exception; `git diff --check` passed. No source code, runtime assets or configuration changed.
3. This is a documentation-only refinement. Model/JUnit, Docker UI and smoke are exempt; implementation, artwork acceptance and remote CI/Pages/distribution verification were not started.


## R-0403 accepted banner answers — 2026-11-03

1. On base `6708d10a`, incorporated the user's approval into [R-0403](requirements/done/R-0403.md), the [shared graphics rule](graphics.md#vybrane-vlajky-03), R-0402/R-0405, gap analysis and backlog. Starting dimensions remain subject to visual validation; `g/t/w`, retained-task letters during waiting/pause/blocking and trade-route precedence are accepted behavior. Chapter 4 now contains None; status remains `new` and implementation is not started.
2. Documentation-only acceptance: 14 consistency tests passed with zero failures/errors/skips; naming audit found zero unexplained occurrences; strict MkDocs passed. Reviewed chapter/list structure and removed answered-question references. No executable code or runtime assets changed; model/JUnit, Docker UI and smoke are exempt. No remote CI/publication checks or actual-size graphical acceptance were performed.


## R-0405 final gameplay answers — 2026-11-03

1. On base `5f3bd836`, recorded the final two gameplay answers in [R-0405](requirements/done/R-0405.md), the shared worker rules/UX and backlog. An eligible own combat ship on the same square defends the fisherman first. Another colony’s worked square is completely covered by a gray tile in the town preview, with no terrain, worker, yield or town label; world-map presentation remains distinct. Removed resolved questions and their active references. Chapter 4 is now “None”; status remains `waiting for refinement` pending detailed implementation and named acceptance-scenario preparation.
2. Documentation-only acceptance: all 14 documentation consistency tests passed with zero failures/errors/skips, the naming audit found zero unexplained occurrences, and strict MkDocs passed. Reviewed the five-file documentation scope and ran `git diff --check`. Logs: `target/r0405-final-answers/`. Archived evidence is preserved; no gameplay implementation is claimed.
3. No code, tests, fixtures or runtime assets changed. Model/JUnit, Docker UI and smoke are exempt; remote CI, Pages and distributions are not checked.

## R-0405 fishing outcomes — 2026-11-03

1. On base `8c062dbb`, recorded accepted answers in [R-0405](requirements/done/R-0405.md), shared rules/UX, backlog and active R-0403: colony-only controls for fishermen, one-point voluntary transfers, ship-only attacks, capture into attacker cargo or drowning when full, emergency relocation to free land outside towns with zero movement, and drowning notifications. Recorded the approved receiving-colony label on the world map; kept only unanswered escort defense and the separate town-detail presentation question. This does not start gameplay implementation or mark the requirement ready.
2. Documentation-only acceptance: all 14 documentation consistency tests passed with zero failures/errors/skips, naming audit found zero unexplained occurrences, and strict MkDocs passed. Reviewed the six-file documentation scope and ran `git diff --check`. Logs: `target/r0405-fishing-outcomes/`. Historical evidence is preserved.
3. No executable code, tests, fixtures or runtime assets changed. Model/JUnit, Docker UI and smoke are exempt; remote CI, Pages publication and distributions are not checked.

## R-0405 dock fishing refinement — 2026-11-03

1. On base `dae85e17`, recorded the accepted Dock-gated local fishing interaction in [R-0405](requirements/done/R-0405.md), shared rules/UX, backlog and active R-0403. Map clicks open the receiving colony and select the same worker; job commands stay in the colony. Narrowed fishing questions to movement costs, combat and recovery after loss of colony/access. Kept overlap presentation and the unanswered scope of colony-only control open; land-worker map commands are not silently removed.
2. Documentation-only acceptance: all 14 documentation consistency tests passed with zero failures/errors/skips, the naming audit found zero unexplained occurrences, and strict MkDocs passed. Reviewed the six-file documentation diff and ran `git diff --check`. Logs: `target/r0405-fishing/`. Status remains `waiting for refinement`; no gameplay implementation or runtime assets changed.
3. Model/JUnit, Docker UI and smoke are exempt for this documentation-only refinement. Remote CI, Pages and distributions are not checked.

## R-0405 accepted answers — 2026-11-03

1. On base `8e517318`, refined [R-0405](requirements/done/R-0405.md) and its shared rules/UX, backlog and active R-0403 dependency. Normal terrain/movement costs replace the mistaken fixed return cost and same-turn field lock. Recorded explicit receiving-city selection, work-only food consumption, indoor visibility, defense and outdoor ownership after conquest. Fishing and the exact presentation of another colony's working squares remain open; status stays `waiting for refinement`.
2. Documentation-only acceptance: all 14 documentation consistency tests passed with zero failures/errors/skips; naming audit found zero unexplained occurrences; strict MkDocs passed. Final scope review and `git diff --check` cover only six documentation files. Logs: `target/r0405-answers/`. Existing archived requirement/evidence history is preserved.
3. No gameplay, tests, fixtures or runtime assets changed. Model/JUnit, Docker UI and smoke are exempt for this documentation-only refinement. Remote CI, Pages publication and distributions are not checked; the record does not claim implemented gameplay.

## R-0405 workers on map refinement — 2026-11-03

1. On base `aeaad5d3`, captured [R-0405](requirements/done/R-0405.md) as `waiting for refinement`: world-map workers, first yield on Next turn, preserved movement on assignment, one-point return and no other working square that turn. Chapter 4 owns ten unanswered questions; receiving-city, residence, combat and water-worker recommendations are proposals, not accepted rules.
2. Updated the authoritative rule/UX topics and active R-0400/R-0401/R-0403 dependencies. The historical single-field and job-picker contracts identify the future superseding behavior without rewriting past evidence. No gameplay code, tests, runtime data or assets changed.
3. Documentation acceptance passed all 14 consistency tests with zero failures/errors/skips, the name audit with zero unexplained occurrences, and strict MkDocs. Four-chapter structure and sequential numbered items were checked for all four affected requirements. Logs are retained in `target/r0405/`. Model/JUnit, Docker UI and smoke are exempt for this documentation-only refinement; runtime behavior, remote CI, Pages and distributions are not verified.

## R-0404 Continue shortcut capture — 2026-11-03

1. Captured [R-0404](requirements/done/R-0404.md), status `new`, on base `a13a5a4a`: plain `c` on the opening screen invokes available Continue without a visible shortcut label or extra notification. Requirement and backlog only describe future behavior; no game implementation was started.
2. Documentation-only acceptance passed all 14 consistency tests with zero failures/errors/skips, the name audit with zero unexplained occurrences, and strict MkDocs. Logs: `target/r0404/docs-tests.log` and `target/r0404/mkdocs.log`. Final scope review covers the requirement, backlog and this evidence.
3. Model/JUnit, Docker UI and smoke are exempt for this documentation-only change. Remote CI, Pages publication and game distributions were not checked.


## R-0403 flag selection and instruction banners — 2026-11-03

1. Captured [R-0403](requirements/done/R-0403.md), status `new`, on base `e9da757f`: replace large and small four-power flags using variant 03; every map unit gets an upper-right vertical banner, empty without an instruction and bearing the existing activity letter otherwise. Updated R-0402, the graphical contract, gap analysis and backlog to remove the superseded open selection. No runtime source or assets changed.
2. Documentation-only acceptance: all 14 consistency tests passed with zero failures/errors/skips; name audit found zero unexplained occurrences; strict MkDocs passed. Game/model/UI/smoke and remote publication checks are outside this documentation-only capture. Production SVG and actual-size visual acceptance remain future work.

## R-0402 standing pen style and flag proposals — 2026-11-03

1. The user reaffirmed a permanent project-wide style: black ballpoint lines around 2 logical UI pixels, hand-irregular geometry and solid flat fills. `AGENTS.md` now requires carrying this rule into every graphics prompt and handoff; the authoritative detail remains in [the visual brief](graphics.md#soucasne-zadani-vzhledu).
2. [R-0402](requirements/done/R-0402.md) remains `new`. It records B1, separate large/small drawings, a light lion matching all other animals on darker ochre, and upper-right vertical letter flags in the ship/servant/rider proposals. [Five sheets and their complete prompts](graphics.md#vlajky-b1-a-ukazky-jednotek-3-listopadu-2026) are saved as design references. The images were generated with the built-in ImageGen tool; no game assets were replaced.
3. Visual inspection confirmed four nation rows, two animal-flag sizes and three units with right-side letter tags in each of five sheets. These are enlarged raster proposals; residual generated tonal variation and optical stroke differences are not accepted as production style. Exact solid fills, black 2-pixel lines, SVG paths and actual map-size readability still require production verification after selection.
4. Documentation-only acceptance on base `5c4ed315`: 14 documentation consistency tests passed with zero failures/errors/skips; name audit found zero unexplained occurrences; strict MkDocs passed. Rendered-page review verified the five linked images, prompt archive and updated requirement. No model/JUnit, Docker UI or smoke is required for this scope; no remote CI, Pages publication or game distribution was inspected.

## R-0402 Greek identities requirement — 2026-11-02

1. [R-0402](requirements/done/R-0402.md), status `new`, captures the user's accepted four Greek city-states, eight local peoples, narrative characteristics and initial Greek flag directions. Final artwork and palette remain the next design step; gameplay implementation is not started.
2. Documentation-only scope: requirement, backlog and shared rules/graphics links, plus this evidence. Base revision `b1ad4726`; no executable source, runtime assets, fixtures or configuration changed.
3. Local acceptance: 14 documentation consistency tests passed with zero failures/errors/skips; the name audit found zero unexplained occurrences; strict MkDocs passed. Review checks the four chapters and both roster tables in rendered HTML.
4. Model/JUnit, Docker UI and smoke are exempt for this documentation-only scope. Remote CI, Pages publication and game distributions are not inspected or claimed verified.

The project website is [jajir.github.io/microcol](https://jajir.github.io/microcol/).
It publishes only the Markdown documentation and assets from `docs/` on `main`,
directly at that address. MkDocs renders the pages and builds navigation and
search; GitHub Actions deploys the result. Publishing documentation does not
build `akropia-site`, compile the game, run Maven tests, or create game distributions.
The separate [development delivery workflow](development-builds.md) builds and
publishes the game from the same pushed `main` revision when the change is not
limited to `docs/`; [docs-only filtering](development-builds.md#ci-filtering)
keeps the current game download unchanged.

## R-0389 Akropia rename requirement — 2026-11-01

1. [R-0389](requirements/done/R-0389.md), status `new`, captures the confirmed
   Akropia spelling and complete rename of product text, technical identities,
   file paths and documentation. Necessary references to the unchanged GitHub
   repository remain the sole naming exception. Implementation has not started.
2. This change contains only the requirement, backlog entry and this evidence.
   Unrelated working-tree edits in `docs/ux.md` and `docs/functional-tests.md`
   are excluded. Validation uses an export of the complete staged tree based
   on `fc3c4090619f289cb35b05bafc36e602b32275b3`.
3. All nine documentation consistency checks and the strict MkDocs build passed
   with zero test failures, errors or skips. Logs: `target/r0389/docs-tests.log`
   and `target/r0389/mkdocs.log`; the checked tree is recorded in
   `target/r0389/acceptance.json`.
4. Model/JUnit, Docker UI and smoke do not apply to this documentation-only
   change. Runtime behavior, remote CI, Pages and game distribution publication
   were not verified; future implementation retains its required acceptance.

## R-0383 load screen requirement — 2026-10-31

1. [R-0383](requirements/done/R-0383.md), status `new`, separately owns the approved
   left save list and right map preview/details, explicit Load action, empty and
   error states, keyboard access and small-window behavior. R-0382 retains save
   creation, summary meanings and the JSON container; R-0377 retains the frame
   and navigation. No agreed feature was removed or implemented by this split.
2. This is documentation only: the new requirement, active requirement boundaries,
   backlog and shared save/load contract. Unrelated working-tree edits in
   `docs/ux.md` and `docs/functional-tests.md` are excluded from the commit.
3. All nine documentation consistency checks passed in 0.013 s with zero
   failures, errors or skips; log: `target/r0383/docs-tests.log`. Strict MkDocs
   passed on an export of the staged tree, excluding unrelated working changes;
   log: `target/r0383/mkdocs.log`. Rendered HTML review confirmed the four
   chapters, `new` status and links to the owning requirements. The final build
   including this evidence is retained in `target/r0383/mkdocs-final.log`.
4. Model/JUnit, Docker UI and smoke do not apply to this documentation-only
   change. Runtime behavior, remote CI, Pages and game distributions are not
   verified by this task; future implementation keeps its normal acceptance gates.

## R-0382 save preview requirement — 2026-10-31

1. [R-0382](requirements/done/R-0382.md), status `new`, captures the approved save/load
   preview and ZIP container proposal. The user explicitly retained the existing
   game state → persistence data model → JSON conversion and its validated reverse.
   Implementation has not been selected or performed.
2. Scope is documentation only: the new requirement, A04 backlog entry, shared
   save/load contract and boundary with active R-0377. Unrelated working-tree
   edits in `docs/ux.md` and `docs/functional-tests.md` are excluded.
3. At the user's request, no model/JUnit, Docker UI, smoke, tooling or documentation
   consistency tests and no strict MkDocs build are run for this delivery. Review
   is limited to the source text and commit diff; no normal local acceptance is
   claimed. Future implementation retains its required acceptance checks.
4. Remote CI, Pages and game distributions are not inspected or claimed verified.

## R-0381 voyage spacing reference — 2026-10-31

1. [R-0381](requirements/done/R-0381.md) captures the user's selection of variant C: slightly lower Europe voyage groups and compact heading-to-ship spacing. Status is `new`; the approved design reference is saved with the documentation. No gameplay implementation or runtime asset changed.
2. The user explicitly requested requirement capture and push without tests. No model/JUnit, UI, smoke or documentation consistency tests are run; strict MkDocs is also omitted for this documentation-only delivery. Future implementation keeps its normal acceptance requirements.
3. The requirement, backlog and graphics catalog describe the selected design as proposed behavior. No runtime verification, remote CI result, Pages deployment or game distribution is claimed.

## Requirement status decisions — 2026-10-31

1. At the user’s explicit request, the [backlog](requirements/backlog.md) marks R-0304, R-0313 and R-0321 as `done`, and R-0209, R-0222, R-0223, R-0224, R-0226, R-0229, R-0230 and R-0233 as `canceled`. The repeated R-0230 entry is applied once.
2. This documentation-only change moves the analyses to their status directories, repairs links and removes canceled questions from the active refinement index. Earlier implementation and acceptance records remain unchanged; no gameplay work or new acceptance result is claimed.
3. All tests, documentation consistency checks and strict MkDocs are omitted under the user’s explicit instruction for this task. Remote CI, Pages and game distributions are not checked.

## R-0378 Europe purchase requirement — 2026-10-31

1. [R-0378](requirements/done/R-0378.md) captures the requested confirmation and explanation
   of European goods purchases, based on the user's screenshot and source inspection
   at `97f8463ee7b8fbc513fbd842ecdda555ae2dc0c4`. Status remains `new`; implementation
   has not been selected or performed.
2. Scope is documentation only: the requirement, backlog, shared UX guidance and
   the related active screen-design requirement. No executable source, tests,
   runtime assets, fixtures or build/CI configuration changes.
3. The user explicitly requested this requirement to be pushed without all tests.
   Model/JUnit, Docker UI, smoke, documentation consistency tests and strict MkDocs
   are not run for this delivery. Source and diff review do not constitute normal
   local acceptance; the exception applies only to this documentation task.
4. Remote CI, Pages publication and game distributions are not inspected or claimed
   as verified. Future gameplay implementation retains its normal acceptance gates.

## R-0333 parallel-test instructions — 2026-10-28

1. [R-0333](requirements/done/R-0333.md), based on `0b339cbf5328c23624a0ea877b3ec4e3bbf7740c`,
   records an explicit user-requested exception to default local test serialization.
   `AGENTS.md` points to the authoritative
   [procedure](ai/completion-callbacks.md#user-requested-parallel-runs). It covers
   per-run image/container identities, separate locks and cleanup ownership,
   source/evidence isolation and unchanged completion/acceptance requirements.
2. This change contains only textual instructions, the requirement and its links.
   No executable runner, test, image, build/runtime or CI configuration changes.
   The R-0332 concurrency evidence remains historical; no new Docker job is started.
3. All nine documentation consistency tests and the strict MkDocs build passed;
   final scope review confirms a documentation-only change. Model/JUnit, UI,
   smoke and tooling tests are not required or rerun. Remote CI and publication
   are not requested.

## R-0337 game-view bar proposal — 2026-10-29

1. [R-0337](requirements/done/R-0337.md) records the requested terminology and fixed
   toolbar-height proposal, based on source inspection at `9bbd2c42` and the
   user's Congress/Europe screenshots. The [UX proposal](ux.md#herni-pohledy-a-vyska-list-navrh-2026-10-29)
   distinguishes the existing 72 px minimum from proposed fixed dimensions and
   explains narrow windows, long messages and display scaling. Status remains `new`.
2. Scope is documentation only: requirement, shared UX guidance, the related
   design requirement and backlog links. No Java, CSS, assets, fixtures, scripts
   or build configuration change. Game implementation and runtime acceptance
   remain future work.
3. Nine documentation consistency tests passed with zero failures/errors/skips.
   The initial strict build failed while draft cross-references were incomplete;
   corrected links passed the strict MkDocs build (3.82 s). Rendered HTML review
   checked the `new` status, four ordered chapters and UX/evidence anchors after
   correcting the inspection path to the configured `.html` output. Model/JUnit,
   UI, smoke and tooling tests do not apply to this documentation-only change.
   Remote CI and publication verification were not requested.
4. Follow-up on 2026-10-29: the user explicitly chose independent top/bottom
   heights with common left/right alignment. The current UX and requirement
   incorporate that decision; the earlier equal-height proposal is superseded.
   Three in-conversation alternatives, Úsporný (72/48), Vzdušný (88/64) and
   Seskupený (80/56), offer separate height controls and shared side padding.
   The central content is schematic and does not redesign the actual harbor.
5. Browser inspection checked all three alternatives, contextual help on action
   focus/click, the actual independent bar heights and matching text/edge
   coordinates. A narrow-preview overflow found during review was repaired;
   all three then fit a 360 px browser viewport (326 px product width), keeping
   the actions, gold and year visible with zero horizontal overflow. This is
   prototype evidence, not JavaFX or player-test acceptance. Nine documentation
   checks and strict MkDocs passed again; no game code or runtime assets changed.

## Editing workflow

1. Update the relevant page in `docs/` alongside the implementation or configuration
   change. Keep one authoritative page per topic and link to it from other pages.
2. Add a new page when the topic needs one. Give it a descriptive first-level
   heading; MkDocs automatically includes Markdown pages in the navigation. Add
   an entry to [the homepage](index.md) for major topics.
3. Use relative Markdown links between documentation pages and relative paths
   for assets. Links to repository files outside `docs/` remain relative in the
   source; the build converts them to GitHub links for the published revision.
4. Record whether a statement is configured, proposed, or actually verified.
   Date environment observations and test evidence; do not imply that historical
   checks were rerun. Use the existing page's language consistently.
5. Build with `--strict`, review the rendered page, then commit the completed
   task's sources and push `main` through the agreed project workflow. This is
   the normal task completion step, without a separate publication request.
   Preserve unrelated working-tree changes. Generated HTML belongs in ignored
   `target/`, never in a source commit.

Only committed and pushed files are published by CI. Local previews can include
uncommitted files, so check `git status` before interpreting a preview as the
next deployed version.

`main` is the single development, integration and publication branch. This
replaces the earlier `develop` → `main` promotion workflow. Existing historical
branches need not be deleted; they are not required for ordinary development.
Never force-push to publish. Task completion follows the local acceptance policy below.

## Local acceptance policy

**Expanded batch amendment (2026-11-01):** for the [expanded development batch](requirements/backlog.md#expanded-development-batch-2026-11-01), the user explicitly authorized grouping/reordering work and deferring smoke or other test phases until the end. Focused checks may run during implementation; complete model/JUnit, all affected Docker UI selections and one fixed smoke/support run remain final combined-source acceptance obligations. Intermediate integration is provisional and must not be reported as verified completion. Keep failed evidence, the existing narrow FRIGATE exception, manual-only native macOS policy and the 420-second smoke budget. This is a task-specific scheduling exception, not a permanent reduction of test coverage or authorization to skip final verification.


**R-0390 exception (2026-11-01):** the user explicitly instructed this task to ignore the known FRIGATE opaque-ink failure, complete/fix smoke and push the selected Greek harbor artwork. This exception covers only the unchanged `UnitArtworkTest.allTypesAndStatesHaveDistinctBoldArtworkInsideTransparentMargins` failure at 45 px for R-0390. Keep the icon, assertion and failed evidence unchanged; all other required checks and the 420-second smoke budget remain in force.


**Ordered-batch exception (2026-11-01):** the user explicitly permits integration for the R-0378 → R-0377 → R-0376 → R-0228 → R-0227 → R-0225 → R-0221 → R-0216 → R-0211 → R-0382 → R-0383 batch despite the independently reproduced baseline `UnitArtworkTest.allTypesAndStatesHaveDistinctBoldArtworkInsideTransparentMargins` FRIGATE opaque-ink failure at 45 px. Preserve the artwork, test and failed reports; continue running the full model selection. This exception covers only that existing failure, not new failures, errors or skips. Smoke runs once at the end of this batch as already requested. Native macOS UI execution remains manual-only.

**Manual macOS checks (amended 2026-11-01):** native macOS UI execution is optional and runs only when explicitly requested. It is not part of routine targeted UI, smoke, regression, or local acceptance, including changes to platform shortcuts. Routine UI verification uses Docker/Linux; model/JUnit tests cover platform-selection logic. Host desktop availability must not gate ordinary work. Historical native results remain evidence, not recurring requirements. This does not change native distribution packaging checks.


1. **Amended on 2026-10-24 by explicit user instruction:** documentation-only
   commits do **not** require model/JUnit or Docker/Xvfb smoke tests. The exception
   includes requirement analyses, documentation, documentation-only illustrations
   and textual project instructions such as `AGENTS.md`. Review the actual proposed
   commit: executable code, tests, runtime assets/data, build/runtime configuration
   or CI configuration changes require the game gate, even when mixed with docs.
   File extension alone does not establish the exception. Preserve unrelated
   working-tree changes; do not include them in a documentation commit.
2. For a documentation-only commit, run the documentation consistency tests and
   strict MkDocs build below, then review the diff. Run tooling tests when the
   relevant tooling changes, not merely its documentation. For every other commit,
   use this order, agreed on 2026-10-26 in [R-0303](requirements/done/R-0303.md): first
   run and debug **all model/JUnit tests** with `bash scripts/ui-tests/verify.sh --model`,
   then run targeted Docker/Xvfb UI scenarios for the changed behavior, then run
   `bash scripts/ui-tests/verify.sh --smoke`, and only then review and integrate
   into `main`. Smoke runs existing non-`TC_` support tests and the ten
   [selected UI scenarios](functional-tests.md#pre-commit-smoke), without repeating
   model tests. Complete fresh reports from every required phase must show zero
   failures, errors or skips; smoke must finish within **420 seconds** including
   preparation and cleanup. Failure, missing reports or timeout blocks the commit.
   Tooling-only changes also run the affected tooling tests; no unrelated targeted
   player scenario is required. Apply shared formatting to changed Java and run
   documentation checks for changed docs. Reuse passing model/targeted results for
   unchanged tested source and selection; smoke alone does not establish acceptance.
   Evidence/status/link-only closure after an accepted game gate needs fresh
   documentation checks, not another identical game run. Test the executable source
   being committed; executable or test-selection changes invalidate prior game
   evidence. Full local UI regression is not the ordinary pre-commit gate.
3. Ordinary work finishes after the applicable local checks, review, commit and push to
   `main`. In the final response, report the checked source revision, selected
   checks, counts, duration, report location and remaining limitations. Keep
   per-run results in the automated reports, including for documentation-only
   work. Do not append a run log to this page or the test guide. Update the
   [coverage catalogue](use-cases.md#jak-seznam-pouzivat) when the scenarios
   or expectations change. A requirement may become `done` after its agreed outcome
   and these required local checks pass. This is **local acceptance**, not a
   claim that the full regression passed or that publication was verified.
4. **Amended on 2026-10-30:** full regression runs nightly for relevant main
   changes or on explicit manual dispatch, under the
   [nightly CI contract](development-builds.md#ci-filtering). Pushes retain
   model compatibility and documentation checks. Do not wait for, watch, inspect, rerun,
   diagnose or repair CI automatically, even at the start of the next task.
   Pending or failed remote tests do not block new development or reopen the
   locally accepted task. Only an explicit user request starts regression
   investigation/repair or publication verification, including overnight work.
   Do not create recurring monitors or impose an automatic repair deadline.
5. Publication still requires the existing successful checks for the **exact
   published commit**. A failing regression prevents promotion of that game
   build; the previous published build remains available. Pages has its own
   documentation gates. A local pass or push proves neither publication.
6. **Amended on 2026-11-15:** a regression-repair request alone does not
   authorize running the full local regression suite. Run it only when the
   user explicitly requests full local execution. Use the GitHub report as
   the inventory of failures, group shared causes, and run each affected test
   with its functional neighborhood after repair. Account for every reported
   failure with targeted evidence; do not use a full local run to discover
   failures. Required model/JUnit and smoke checks remain unchanged. Record
   selected scenarios and actual results separately from full-regression
   evidence. Never reclassify historical failures, timeouts or partial runs as
   successful; keep local smoke, full regression and publication evidence
   separate. The smoke time budget is a requirement, not a guarantee about
   an unmeasured machine or a cold dependency download.

## Local preview and validation

From the repository root, with Python 3.9 or newer:

```sh
python3 -m venv target/docs-venv
target/docs-venv/bin/python -m pip install -r requirements-docs.txt
target/docs-venv/bin/python -m unittest discover -s scripts/docs -p 'test_*.py'
target/docs-venv/bin/python scripts/docs/name_audit.py
target/docs-venv/bin/python -m mkdocs build --strict
target/docs-venv/bin/python -m mkdocs serve
```

The documentation-only acceptance checks are `scripts/docs` discovery,
`python scripts/docs/name_audit.py` and `mkdocs build --strict`. The audit
reports every occurrence of the former product name outside the GitHub
repository identity, its Pages base and pinned historical links (R-0389); `serve` is an optional local preview. When completion-runner
or local-worker tooling changes, also run its corresponding test suite:

```sh
target/docs-venv/bin/python -m unittest discover -s scripts/codex -p 'test_*.py'
target/docs-venv/bin/python -m unittest discover -s scripts/local-worker -p 'test_*.py'
```

Open the address printed by `serve` (normally `http://127.0.0.1:8000/`
followed by the repository path from `site_url`). The complete static website is in
`target/docs-site/`, with its homepage at `target/docs-site/index.html`.
CI publishes this directory directly, without adding Maven pages.

[mkdocs.yml](../mkdocs.yml) owns the site settings;
[requirements-docs.txt](../requirements-docs.txt) pins MkDocs. The small
[link hook](../scripts/docs/hooks.py) preserves source-code references when the
Markdown moves from the repository to the website. Missing repository targets
fail the build; MkDocs checks documentation and asset links and heading anchors.
Do not suppress a link failure merely to make publication pass.

The same unittest discovery also checks the [use-case catalogue](use-cases.md):
unique UC IDs, coverage of every rule in the gap analysis, recognized status
and question IDs, separate gameplay/setup/regression scopes, and agreement
with the stated catalogue and gameplay-gate totals. These are document
consistency checks, not gameplay acceptance tests.

## Automatic publication

[The documentation workflow](../.github/workflows/docs.yml) runs:

- On **every push to `main`**, with no path filter, including code-only
  changes. A local commit without a push cannot trigger GitHub Actions. Several
  commits in one push produce one build of the resulting branch state.
- On pull requests targeting `main`, as a build check without deployment.
- When the full development regression is requested or completes, including a
  failure, to refresh the [test counts and report](test-results.md).
- Manually through **Actions → Publish documentation → Run workflow**, selecting
  `main` when deployment is intended.

The build uses Python 3.12, installs the pinned documentation tools, and executes
the completion-runner and local worker launcher tests (without inference), the repository-link checks
and `python -m mkdocs build --strict`. It
uploads `target/docs-site/` as the Pages artifact. The dependent deployment job
publishes only successful builds from `main` at `https://jajir.github.io/microcol/`. Source-code links in
a published page point to that build's commit rather than a moving branch. The
page's source/edit shortcut points to `main`, where changes are prepared;
local previews also use `main` for source links unless `DOCS_REVISION`
is set explicitly.

The workflow uses GitHub's built-in token and Pages OIDC permissions; no personal
access token or Maven publishing credentials are needed. Publication failures
leave the previously deployed site available. Concurrent runs are serialized;
GitHub may replace an older pending run with a newer push, so the guarantee is
publication of the latest successful `main` state, not a permanent website
for every intermediate commit.

Follow runs and errors in
[GitHub Actions](https://github.com/jajir/microcol/actions/workflows/docs.yml).
A successful build alone is not proof of publication: check the deployment job
and the resulting page. For a new deployment, confirm that the changed text and
its repository links correspond to the intended commit.

The same Pages build reads the latest main regression artifact with the built-in
`actions: read` token, appends the public report to its documentation source copy,
and includes two generated SVG badges in the deployment. These outputs are never
committed. A missing or invalid artifact produces explicit unknown results; test
failure does not prevent the independent report deployment. See the
[test-result contract](test-results.md).

## GitHub Pages configuration

In **Settings → Pages → Build and deployment**, select **GitHub Actions** as the
source. Keep HTTPS enabled. The repository must allow Actions, and any deployment
rules for the `github-pages` environment must permit `main` without manual
approval if publication is to remain automatic. Restrict that environment's
deployment branch policy to `main` to match the workflow's publication rule.

These settings are repository settings, not part of the YAML. They need to be
repeated if this setup is copied into a different repository. GitHub documents
the artifact, permissions, and deployment requirements in
[Using custom workflows with GitHub Pages](https://docs.github.com/en/pages/getting-started-with-github-pages/using-custom-workflows-with-github-pages).

## Retained Maven source module

Keep [`akropia-site`](../akropia-site/) at its existing repository path. Its
APT pages, report configuration, and PlantUML sources remain a useful foundation
for game development and design ideas, even where the content is outdated.
Do not remove or relocate the source module without a user request.

The Pages workflow excludes this module and previously generated Maven pages.
It neither builds the module nor copies a website snapshot from `gh-pages`.
The retained `gh-pages` branch is not a publication source while Pages uses
GitHub Actions. The published homepage and all current documentation come from
`docs/`; they are no longer served under a separate `/akropia/docs/` prefix.

See [Modules and build outputs](modules.md) for the retained module's role. Do not use
`mvn site-deploy` or `mkdocs gh-deploy` for current documentation publication;
the Actions workflow is the single publishing route. Do not duplicate new
documentation in APT just to make it visible on the web.

## Requirement status directories — 2026-10-15

1. [R-0114](requirements/done/R-0114.md) implements the
   [status-to-location rule](requirements/README.md#file-locations). The 41
   inactive original records move to `done/` (29) and `canceled/` (12), with
   their scope, statuses, decisions and historical evidence preserved. The
   completed R-0114 itself also belongs in `done/`; `deferred/` has an index
   ready for future postponed work. The final set has 105 unique R IDs,
   including 63 active requirements, 30 completed and 12 canceled.
2. The caller's direct audit compared the relocation against the pre-move
   source: all 41 original archived records retain their non-link text, and
   all 2,986 parsed link targets across 129 documentation/instruction pages
   remain equivalent after relocation. It also checked unique IDs, all four
   chapters, status/path agreement and the reserved R-0041–R-0049 gap. Review
   scripts and snapshots are local evidence under
   `target/requirement-status-review/`, not shipped tooling.
3. The documented commands passed: 21 local-worker launcher tests (without
   inference), nine documentation tests and `python -m mkdocs build --strict`.
   Browser review checked the rendered location table, archived R-0050 and
   the new CI request R-0113. No Java, game fixture, workflow or gameplay
   behavior changed; no local Maven/UI suite was needed for this documentation
   acceptance.
4. [R-0113](requirements/done/R-0113.md) captures the requested documentation-only
   CI exception as `new`; it is not configured by this change. The current
   workflows still run after this push. Publication must be checked for the
   resulting commit in [Pages](https://github.com/jajir/microcol/actions/workflows/docs.yml)
   and [development delivery](https://github.com/jajir/microcol/actions/workflows/dev-builds.yml).

## Provisional rule decisions — 2026-10-15

1. [R-0115](requirements/done/R-0115.md) records the documentation-only adoption
   of [Q-01–Q-11](gap-analysis.md#accepted-game-rules). The register
   distinguishes the user's fixed 1490 start, explicit manual rules, pinned
   FreeCol research precedents and provisional Akropia estimates. Remaining
   balance/fidelity questions have nonblocking revisit conditions.
2. The change links 51 active requirements without changing their statuses.
   A direct audit preserves all 119 UC implementation states and changes 89
   Q-blocked verification states to not-yet-run, retaining each Q reference and
   existing test evidence. It checks the eleven adopted Q IDs, four requirement
   chapters, and arithmetic examples for support, scoring, production, growth,
   immigration, rush prices and voyage duration. Local audit material is under
   `target/rule-decisions-2026-10-15/`; it is not shipped gameplay verification.
3. The documented checks passed: 21 local-worker launcher tests without
   inference, nine documentation tests, and strict MkDocs build. Browser review
   checked the rendered difficulty table/list numbering and the linked R-0100
   decision/status. Review corrected draft inconsistencies before acceptance;
   these checks validate documentation, not the balance or runtime behavior of
   unimplemented rules. No Java, game fixture or workflow changed in this task,
   so no local Maven/UI run was needed. Unrelated functional-test/R-0112 edits
   remain outside this commit.
4. Publication must be checked for the resulting commit in both
   [Pages](https://github.com/jajir/microcol/actions/workflows/docs.yml) and
   [development delivery](https://github.com/jajir/microcol/actions/workflows/dev-builds.yml).
   This refinement does not implement the proposed documentation-only CI exception
   in [R-0113](requirements/done/R-0113.md).

## Answered-question cleanup — 2026-10-15

1. [R-0116](requirements/done/R-0116.md) replaces the answered-question register
   with [accepted game rules](gap-analysis.md#accepted-game-rules). The 51
   active consumers of the retired questions use topical links and retain their
   adopted behavior. R-0054 also loses its resolved coastal-question entry;
   remaining verification work stays in implementation steps. The
   [workflow](requirements/README.md#incorporate-answers) applies the same rule
   to future answers and narrows partial answers to missing information.
2. The direct audit preserves all eleven sections' numeric values, formulas and
   tables, all 230 rule IDs/implementation states and all 119 UC implementation
   and verification states. All 62 pre-existing active requirements retain their
   statuses; none refers to a retired question. Archived records retain their
   non-link text. All requirement files keep four chapters and their correct
   status directory; incoming links use the new topic headings. Local snapshots
   and audit scripts are under `target/answered-question-cleanup/`.
3. The documented checks passed: 21 local-worker launcher tests without inference,
   nine documentation tests, and strict MkDocs build. Browser review checked the
   rendered accepted-rule section and R-0100's topical behavior link and empty
   open-question chapter. A bounded review checked value preservation and retained
   unanswered details; stale catalogue decision requests were corrected before
   acceptance. No game code, fixtures or CI configuration changed; local Maven/UI
   execution was not needed for this documentation-only change. Balance and
   gameplay implementation remain unverified by these documentation checks.
4. Publication is checked for the resulting main commit in
   [Pages](https://github.com/jajir/microcol/actions/workflows/docs.yml) and
   [development delivery](https://github.com/jajir/microcol/actions/workflows/dev-builds.yml).
   The proposed documentation-only CI exception remains in [R-0113](requirements/done/R-0113.md).

## Documentation-only CI — 2026-10-15

1. [R-0113](requirements/done/R-0113.md) implements the
   [CI filtering contract](development-builds.md#ci-filtering). Local acceptance
   passed 13 classifier tests, 21 launcher tests, nine documentation tests and
   strict MkDocs. Workflow review preserved existing events, jobs, matrices,
   permissions, steps and release dependencies.
2. Implementation commit `48d6cfadae3445fe03d98dd1e82c749b0133987d` correctly
   requested full game work. [Development run 38747926082](https://github.com/jajir/microcol/actions/runs/38747926082)
   passed all jobs and published [dev-80-48d6cfadae34](https://github.com/jajir/microcol/releases/tag/dev-80-48d6cfadae34).
   The downloaded development-channel manifest identifies that exact build and
   commit. All three platform packages passed; the full Linux run has 1153 game
   tests and 152 UI-module cases, with zero failures/errors/skips. Launcher-only
   evidence has 32 passing checks; downloaded Linux and Apple Silicon native
   evidence each has 1153 game tests and 33 build/package checks, without skips.
3. [Java compatibility run 38747926164](https://github.com/jajir/microcol/actions/runs/38747926164)
   passed all four Windows/Linux × Java 11/17 jobs.
   [Pages run 38747926000](https://github.com/jajir/microcol/actions/runs/38747926000)
   deployed successfully; the live delivery page contains the CI-filtering rule
   and classifier source link pinned to the implementation commit.
4. Documentation-only commit `a9b27a060aa04f43dbf356a893d98e0beece46d7`
   passed [Pages build and deployment](https://github.com/jajir/microcol/actions/runs/38751061997).
   Its [development workflow](https://github.com/jajir/microcol/actions/runs/38751061658)
   has a successful `changes` job and explicitly skipped functional, native,
   launcher-check and publish jobs. Its [compatibility workflow](https://github.com/jajir/microcol/actions/runs/38751061825)
   has a successful `changes` job and explicitly skipped `game` job. Both
   workflows concluded successfully; no game matrix or release was launched.
5. The development-channel manifest downloaded before and after that docs-only
   push is byte-identical and still identifies `dev-80-48d6cfadae34` from
   `48d6cfadae3445fe03d98dd1e82c749b0133987d`. The live publishing page contains
   the release evidence and source links pinned to the documentation commit.
   This observed result closes R-0113; future documentation commits retain the
   same distinction between their published documentation revision and the
   unchanged game build. Local logs/downloads are under `target/r113/`.

## Current catalogue correction — 2026-10-17

1. [R-0117](requirements/done/R-0117.md) reconciles eleven named rows against
   source `57e16d91` and existing dated functional evidence. It removes claims
   that delivered setup, immigration, fortification, production and purchase
   behavior is absent, while retaining native and dependent-rule gaps.
2. Nine documentation tests and the strict MkDocs build passed. The launcher
   unit checks also passed without inference. Rendered HTML text checks confirmed
   the correction notice, remaining Tory/tax scope, unattended church output,
   ship/artillery pricing and historical-count distinction. All 230 catalogue
   IDs and their expected-rule text remain unchanged.
3. No gameplay code, fixtures or settings changed. No game tests were rerun
   for this documentation correction; linked gameplay evidence remains dated
   to its actual execution. This is not a fresh audit of the whole catalogue.
   Pages deployment and documentation-only game-job skips are verified after
   pushing; the game build from `57e16d91` has its independent CI gate.

## Capture affiliation decision — 2026-10-17

1. The user accepted [R-0100](requirements/done/R-0100.md)'s proposed capture rule.
   The [shared support rule](gap-analysis.md#support-production-and-congress)
   now assigns preserved liberty to the European colonial conqueror and uses
   that nation's Bolivar bonus; Crown occupation retains the last colonial
   affiliation. R-0096, R-0101, R-0102 and R-0105 incorporate the answer.
   R-0100's answered question is removed; requirement statuses stay unchanged.
2. Local validation passed 21 local-worker launcher tests without inference,
   nine documentation tests and strict MkDocs. Browser review confirmed the
   rendered R-0100 decision, topical links and empty open-question chapter.
   This is documentation acceptance; no gameplay implementation or runtime
   verification is claimed. Unrelated R-0070 edits are excluded from publication.
3. Publication is checked separately in [Pages](https://github.com/jajir/microcol/actions/workflows/docs.yml)
   and the [documentation-only CI contract](development-builds.md#ci-filtering);
   this change does not request a new game distribution.

## Five gameplay decisions incorporated — 2026-10-17

1. The user answered [R-0070](requirements/done/R-0070.md),
   [R-0086](requirements/done/R-0086.md), [R-0089](requirements/done/R-0089.md),
   [R-0090](requirements/done/R-0090.md) and [R-0096](requirements/done/R-0096.md).
   Their shared rule topics, behavior, design and UC acceptance descriptions
   now incorporate the answers; all five open-question chapters contain None.
   R-0091/R-0092 inherit the workforce decision and R-0100 the Revere resident-exit
   consequence. R-0091's separate trade choice remains open.
2. All requirement statuses match the starting working copy. R-0070's existing
   local refinement draft is included with its answer; no requirement becomes
   ready or done through this documentation update. Archived requirements and
   historical evidence remain unchanged.
3. Local acceptance passed 21 local-worker launcher tests without inference,
   nine documentation tests and strict MkDocs. Browser review checked the five
   rendered behavior sections and cleared questions; a direct audit checked
   status preservation and R-0091's remaining decision. No gameplay code or
   fixtures changed and no gameplay verification is claimed. Publication is
   checked separately through [Pages](https://github.com/jajir/microcol/actions/workflows/docs.yml)
   and the [docs-only filtering contract](development-builds.md#ci-filtering).

## First five pioneer requirement captures — 2026-10-17

1. [R-0118](requirements/done/R-0118.md)–[R-0122](requirements/done/R-0122.md)
   capture five A05 outcomes: colony tools, plowing, clearing, road construction
   and road production bonuses. The [backlog coverage note](requirements/backlog.md#a05)
   distinguishes existing ownership and prerequisites. All five remain `new`;
   this preparation does not authorize gameplay implementation. Clearing's
   changed recipient/capacity and road terrain eligibility remain refinement
   questions. Existing agreed quantities and timings are retained.
2. One Sol medium agent prepared the bounded drafts; the caller reviewed scope,
   source observations and acceptance, requested targeted corrections and added
   the clearing continuity question. No local inference or additional cloud
   agents were used. No Codex quota saving is claimed from this single batch.
3. Local acceptance passed 21 launcher unit tests without inference, nine
   documentation tests and strict MkDocs. A direct audit checked unique IDs,
   all four chapters, `new` status, rendered HTML content for all five pages,
   and unchanged contents of every pre-existing requirement. The initial HTML
   audit used directory URLs; rerunning against the configured `.html` outputs
   passed. PION-006's source assessment now credits existing hardy-pioneer plow
   timing; no gameplay or UC verification is claimed by that correction.
4. No Java, fixtures or game configuration changed; game tests were not rerun.
   Publication is verified separately through Pages and the documentation-only
   CI filtering contract; this change requests no new game distribution.

## Pioneer capacity and road decisions — 2026-10-17

1. The user's answers now govern [R-0120](requirements/done/R-0120.md),
   [R-0121](requirements/done/R-0121.md) and the related road-yield boundary in
   [R-0122](requirements/done/R-0122.md), with matching shared work rules and
   UC-020/021 acceptance. Clearing uses capacity at completion, permanently
   discards excess and queues a next-turn notification; expansion permits
   subsequent lumber to fit, without restoring discarded goods. Roads allow
   all non-sea terrain. Only the recipient colony's disappearance or ownership
   change remains unanswered in R-0120. Requirement statuses stay `new`.
2. One Sol medium worker incorporated the decisions; caller review preserved
   the existing UC-020 yield acceptance and manual rule wording. Local checks
   passed 21 launcher unit tests without inference, nine documentation tests,
   strict MkDocs and rendered decision/structure checks for the three analyses.
   These are documentation checks, not gameplay acceptance.
3. Concurrent R-0086 work remains outside this change, including separate hunks
   in the shared rule and use-case catalogues. Publication verifies Pages and
   documentation-only game-job skips separately; no new game build is requested.

## Clearing recipient decision — 2026-10-17

1. The user accepted resolving the recipient at completion in
   [R-0120](requirements/done/R-0120.md): choose the nearest currently owned colony
   within two squares, tie by ID; if none qualifies, clear the forest and spend
   tools normally, discard all lumber and notify next turn. The starting preview
   is an expectation, with no second confirmation at completion. The shared
   work rule and UC-020 now agree; the last question is removed, status stays
   `new`. This is an accepted Akropia rule, not verified original-game parity.
2. A bounded Sol medium edit and caller review retained existing terrain-yield,
   cancellation, capacity and persistence acceptance. Local checks passed 21
   launcher unit tests without inference, nine documentation tests, strict
   MkDocs and rendered R-0120 structure/behavior checks. No game implementation
   or gameplay test run is claimed. Pages and docs-only skips are checked after
   publication; this documentation change requests no new game distribution.

## Remaining-scope capture: world and orders — 2026-10-17

1. The user requested capture of the whole remaining documented scope, followed
   by consolidated open points. The [coverage checkpoint](requirements/coverage.md)
   explicitly remains incomplete. R-0123–R-0131 capture terrain identity/output,
   shared movement cost, rivers, resources/depletion, rumors, go-to and disband.
   All nine remain `new`; no gameplay implementation or readiness is implied.
2. One reused Sol medium worker drafted bounded batches; main review removed
   duplicate cancellation scope and credited R-0093's delivered terrain defense.
   The rule catalogue now distinguishes that correction from its older audit.
   Existing active requirements only gain dependency links; statuses are retained.
3. Local checks passed 21 launcher tests without model inference and nine
   documentation tests. Strict MkDocs and rendered structure/link checks cover
   this capture. These are documentation checks, not gameplay acceptance.
   Publication checks Pages and intentional documentation-only game-job skips;
   this checkpoint requests no new game build.
4. Checkpoint `ffae3396` published successfully: Pages run
   [39034409915](https://github.com/jajir/microcol/actions/runs/39034409915)
   passed build/deploy; development run 39034409863 and compatibility run
   39034409842 passed their change filters and intentionally skipped game jobs.
   Live R-0131/coverage pages contain the new text and the live rule catalogue
   pins repository links to that exact commit. The downloaded `dev` manifest
   was byte-identical before/after and still identifies
   [dev-109-0b0cb0593df4](https://github.com/jajir/microcol/releases/tag/dev-109-0b0cb0593df4),
   source `0b0cb0593df4326754f1111f60ad63f1fde64f09`. Newer recorded game-release
   evidence does not change that observed automatic-channel value.

## Remaining-scope capture: cargo, routes and markets — 2026-10-17

1. R-0132–R-0145 capture fourteen A06 outcomes: seven cargo residuals,
   four route stages, national price pressure, the Dutch factor and economic
   trade accounts/report. All remain `new`; [coverage](requirements/coverage.md)
   still explicitly requires the other areas and complete acceptance matrices.
2. The same Sol medium worker drafted bounded batches. Main review retained
   delivered sentry, wagon and artillery slices, removed a hypothetical future
   passenger question, limited each quick load to one hold, and checked route
   no-movement cycles and fractional Dutch pressure. Targeted current source
   and R-0020 evidence showed TRADE-004/005 already fixed, so no duplicate
   quote implementation requirements were allocated. The catalogue credits
   those delivered paths; whole trade-matrix acceptance is still separate.
3. Documentation validation covers 21 launcher tests without inference, nine
   catalogue/link tests, strict MkDocs and rendered four-chapter/new-status
   checks for all fourteen analyses. No gameplay implementation or fresh
   gameplay acceptance is claimed. Pages and documentation-only CI filtering
   are verified independently after push.
4. Checkpoint `8f3ce118` passed Pages build/deploy in
   [39034817496](https://github.com/jajir/microcol/actions/runs/39034817496).
   Development run 39034817498 and compatibility run 39034817524 passed their
   change filters with game jobs intentionally skipped. Live R-0145/coverage
   pages and the rule catalogue's commit-pinned links were verified. The first
   live-text probe used an inaccurate expected phrase; checking the actual
   published quote-correction text passed. The downloaded automatic `dev`
   manifest remains byte-identical to the pre-capture manifest, identifying
   `dev-109-0b0cb0593df4`; this documentation publication created no game build.

## Remaining-scope capture: economy and native foundations — 2026-10-17

1. R-0146–R-0156 capture eleven outcomes: commons, skill clearing, native
   teaching/converts, native identities/turns, homeland rights, relations,
   accessible alarm and raid policy. All remain `new`. Minuit, Pocahontas,
   Sepulveda and France belong to the affected rule owners, with explicit
   before/after acceptance, rather than duplicate modifier implementations.
2. Main reviewed two Sol medium batches against shared decisions, added the
   arms-sale fractional counter, removed circular land/state preparation and
   retained the unmet real-native-combat prerequisite. Existing production,
   building constants and founding guards are credited. Questions retain only
   missing policy; capture does not authorize native gameplay implementation.
3. Local documentation checks passed 21 launcher tests without inference, nine
   catalogue/link tests, strict MkDocs and rendered status/four-chapter checks.
   Concurrent R-0086 closure is separate. Pages deployment and intentional
   documentation-only game-job skips are checked after publication; no new
   gameplay or gameplay-test evidence is claimed.
4. Checkpoint `80b0e180` passed Pages build/deploy in
   [39035436604](https://github.com/jajir/microcol/actions/runs/39035436604).
   Development run 39035436577 and compatibility run 39035436625 passed their
   change filters and intentionally skipped game jobs. Live R-0156/coverage
   and rule-catalogue commit links were verified. The downloaded automatic
   `dev` manifest is unchanged (`dev-109-0b0cb0593df4`). Only this task's
   source changes were committed; concurrent R-0086 closure and link moves
   were left in the worktree for their owner.

## Native interaction requirement capture — 2026-10-17

1. R-0157–R-0166 capture native visits, trade, tribute and missionary actions.
   Existing teaching, conversion and expert-role requirements link to their
   new owners. All ten remain `new`; unresolved policies remain explicit.
2. Local validation passed 21 launcher tests without inference, 9 documentation
   tests and strict MkDocs. All ten rendered pages were checked for status,
   four chapters and capture-only qualification. No gameplay code changed;
   no gameplay acceptance is claimed. Publication is verified after push.
3. Checkpoint `c16c9a76` passed Pages build/deploy in
   [39035869043](https://github.com/jajir/microcol/actions/runs/39035869043).
   Development run 39035868935 and compatibility run 39035868921 passed
   their change filters and intentionally skipped game jobs. Live R-0166,
   coverage and commit-pinned rule links were verified. The automatic `dev`
   manifest remains byte-identical (`dev-109-0b0cb0593df4`).

## European diplomacy and AI requirement capture — 2026-10-17

1. R-0167–R-0172 capture foreign trade/reporting, mercenaries and bounded
   land, naval and continuing colony objectives. R-0090–R-0092 keep their
   original scope and unresolved policy decisions. All six new records remain
   `new`; this is documentation preparation, not gameplay implementation.
2. Local verification passed 21 launcher tests without inference, 9 documentation
   tests, strict MkDocs and six rendered status/four-chapter/capture checks.
   The separately completed R-0086 closure is already in baseline `abb80ef0`.
   Publication and the unchanged automatic game channel are checked after push.
3. Checkpoint `eb0fc95d` passed Pages build/deploy in
   [39036058555](https://github.com/jajir/microcol/actions/runs/39036058555).
   Development run 39036058660 and compatibility run 39036058593 passed
   change filters and intentionally skipped game jobs. Live R-0172/coverage
   and commit-pinned catalogue links were verified. The automatic `dev`
   manifest stayed byte-identical at `dev-109-0b0cb0593df4`.

## Remaining combat requirement capture — 2026-10-17

1. R-0173–R-0179 capture native combat/conquest/treasure, naval patrols,
   coastal batteries, royal combat roles and Drake. Existing requirement
   dependencies now identify the actual owners. All seven remain `new`.
2. Shared ambush and treasure transport text was reconciled with the existing
   manual extraction (`target/r19-r31/manual.txt`, PDF pages 37, 82 and 135).
   This is review of an earlier extraction, not a fresh rendered-PDF inspection.
   It resolves the printed terrain values and two treasure transport routes;
   battlefield selection, reward deductions and other unstated policies remain
   explicit questions with one authoritative requirement owner.
3. Local validation passed 21 launcher tests without inference, 9 documentation
   tests, strict MkDocs and seven rendered status/four-chapter/capture checks.
   No gameplay code or runtime acceptance changed. Publication is checked
   separately after push.
4. Checkpoint `b0e57cac` passed Pages build/deploy in
   [39036373656](https://github.com/jajir/microcol/actions/runs/39036373656).
   Development run 39036373586 and compatibility run 39036373800 passed
   filters and intentionally skipped game jobs. Live R-0179/coverage and
   commit-pinned catalogue/treasure text were verified (the first phrase probe
   used a curly apostrophe; corrected HTML-decoded text matched). The automatic
   `dev` manifest stayed identical at `dev-109-0b0cb0593df4`.

## Political and end-game requirement capture — 2026-10-17

1. R-0180–R-0197 capture remaining founder effects, the REF and intervention,
   Europe closure, revolutionary outcomes, dates and score/Hall-of-Fame work.
   All eighteen remain `new`; existing founder and political owners are reused.
   Native/royal defeat outcomes remain explicit questions in their combat owners,
   since ordinary colonist downgrade rules do not establish these new roles.
2. Local verification passed 21 launcher tests without inference, 9 documentation
   tests, strict MkDocs and eighteen rendered status/four-chapter/capture checks.
   Publication is checked after push. No gameplay code or acceptance changed.
3. Checkpoint `03d086ea` passed Pages build/deploy in
   [39036745472](https://github.com/jajir/microcol/actions/runs/39036745472).
   Development run 39036745479 and compatibility run 39036745471 passed
   filters and intentionally skipped game jobs. Live R-0197/coverage and
   commit-pinned catalogue links were verified. The automatic `dev` manifest
   remained byte-identical at `dev-109-0b0cb0593df4`.

## Reports and acceptance capture — 2026-10-17

1. R-0198–R-0221 capture remaining reports, details/help/tutorial, nine
   verification matrices, four integrated journeys and the geographic America
   world. All remain `new`; existing delivered behavior is preserved.
2. Local verification passed 21 launcher tests without inference, 9 documentation
   tests and strict MkDocs. The 24 rendered requirements retain their four
   chapters, status and capture-only qualification. No gameplay code changed
   and no runtime acceptance is claimed. Publication is verified after push.
3. Checkpoint `c38aec86` passed Pages build/deploy in
   [39037366417](https://github.com/jajir/microcol/actions/runs/39037366417).
   Development run 39037366487 and compatibility run 39037366504 passed
   filters and intentionally skipped game jobs. Live R-0221 was fetched and
   the automatic `dev` manifest remained byte-identical at
   `dev-109-0b0cb0593df4`.

## Final remaining-scope capture — 2026-10-17

1. R-0222–R-0241 capture shared UX, graphics, audio, quality and stable/Steam
   delivery. Together R-0123–R-0241 add 119 requirements, all `new`;
   implementation remains separately selected. Existing delivered slices and
   the five pioneer captures are retained.
2. Final semantic reconciliation assigns 230 rule IDs, 119 UCs (116 Hra,
   two Nastavení, one Regrese), nine matrices, nine report families, four
   journeys and P01–P32. The coverage ledgers distinguish existing behavior,
   missing acceptance and new outcomes. The index groups 56 active refinement
   topics, deduplicating generator placement and other shared questions.
3. Local verification: 21 launcher tests without inference and 9 documentation
   tests passed during this capture; final strict MkDocs and checks of all
   119 new analyses' status, four chapters and sequential numbering passed.
   Source catalogue IDs and public ledger counts match. Rendered output was
   checked for the new analyses and ledger/index pages. No gameplay code
   changed, and no gameplay/UI runtime acceptance or Steam action is claimed.
   Publication is checked separately after push.
4. Final capture `c3859fe4` passed Pages build/deploy in
   [39037824530](https://github.com/jajir/microcol/actions/runs/39037824530).
   Development run 39037824639 and compatibility run 39037824591 passed
   filters and intentionally skipped game jobs. Seven live pages verified the
   coverage, open-point index, three ledgers, R-0241 and commit-pinned catalogue.
   The automatic `dev` manifest remained byte-identical at
   [dev-109-0b0cb0593df4](https://github.com/jajir/microcol/releases/tag/dev-109-0b0cb0593df4).
   This evidence-only follow-up does not change the captured scope.

## Claude batch 1 publication — 2026-10-17

1. The first ten requirements were integrated on `main` as
   [`333de9b6bf8f`](https://github.com/jajir/microcol/commit/333de9b6bf8f33b3b0fc73b936051d216c9728b0):
   R-0118, R-0133, R-0132, R-0179, R-0184, R-0147, R-0119, R-0120,
   R-0136 and R-0090. [Local acceptance](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L16231)
   records the initial legacy failures and their passing corrections.
2. [Development run 171](https://github.com/jajir/microcol/actions/runs/39066465318)
   completed successfully: **2,072 model tests and 320 functional/contract
   checks**, zero failures/errors/skips. All three native platforms, launcher
   checks and publication passed.
   [Documentation](https://github.com/jajir/microcol/actions/runs/39066465226)
   and [dependency compatibility](https://github.com/jajir/microcol/actions/runs/39066465348)
   also passed for the same source revision.
3. The downloaded `dev/manifest.tsv` names **`dev-171-333de9b6bf8f`** and
   the exact source SHA above. The [immutable release](https://github.com/jajir/microcol/releases/tag/dev-171-333de9b6bf8f)
   contains nonempty macOS ARM64/Intel and Linux distributions. The existing
   [macOS Dev launcher](https://github.com/jajir/microcol/releases/tag/dev), then
   published under the former product name, selects this build at its next startup. This verification did not launch a
   native desktop play session; native packaging/smoke evidence belongs to CI.
4. R-0070 and later second-batch work are excluded from this build. A later
   documentation-only commit recording this evidence does not replace the game
   distribution; its Pages deployment and intentionally skipped game jobs are
   checked separately under the filtering contract.


## Minimal graphics manual — 2026-10-18

1. [R-0242](requirements/done/R-0242.md) records the agreed hand-drawn visual
   direction, initial palette, controls, typography, materials and consistent
   final-size strokes in the existing [graphics manual](graphics.md#minimalisticky-graficky-manual).
   R-0222/R-0224/R-0225 consume these decisions and remain `new`.
2. Local acceptance passed **21 launcher tests** without model inference,
   **nine documentation tests** and **strict MkDocs**. Browser preview inspection
   checked the manual's table layout; rendered content and relative links were
   reviewed. SVG semantics were checked against the linked W3C specification.
3. Only documentation changed. No game artwork, font, Java, CSS or export tool
   changed; runtime/HiDPI acceptance and a visual specimen sheet remain future
   work. Main-agent editing kept the requirement and shared design decisions
   together; no worker run or measured token saving is claimed.
4. Publication is verified independently after push through Pages deployment
   and the docs-only CI filters. The pre-change automatic game manifest names
   [dev-171-333de9b6bf8f](https://github.com/jajir/microcol/releases/tag/dev-171-333de9b6bf8f);
   this documentation change requests no new game distribution.

## Requirement answer reconciliation — 2026-10-20

1. [R-0255](requirements/done/R-0255.md) records the user’s answers to 38 topics through R-0219 in the authoritative rules and the behavior/design of their active consumers. Existing gameplay statuses and archived evidence remain unchanged. Only three narrow questions remain in that range: tools returned on disbanding, equipment overflow, and paid native pursuit range; the lifetime is already agreed at 20 native turns.
2. Local verification passed 19 completion-runner tests, 21 worker-tool tests without inference, nine documentation checks and strict MkDocs. Source/render checks verified all 38 answer anchors, four chapters for each owner, preserved owner statuses and chapter-4 questions only in R-0131/R-0166 among those answered owners. No gameplay implementation, Java build or local UI test was run.
3. Under the local-acceptance policy merged during this task, remote publication is not watched or claimed; this change does not request a new game distribution. The concurrent R-0254 workflow-policy record is preserved; this reconciliation uses R-0255.

## Refinement follow-up closure — 2026-10-20

1. [R-0256](requirements/done/R-0256.md) records acceptance of all three remaining follow-ups: actual tools return on disbanding, explicitly confirmed warehouse excess loss, and paid native pursuit beyond the ordinary radius for 20 native turns. Shared rules and affected active behavior/design consume these decisions; gameplay statuses and archived history remain unchanged.
2. Local verification passed 19 completion-runner tests, 21 worker-tool tests without inference, nine documentation checks and strict MkDocs. Review checked the affected rules, links, four-chapter structure and absence of remaining chapter-4 questions in active requirements through R-0219.
3. Documentation only: no gameplay implementation or local UI regression ran. Remote CI/publication was not watched or verified under the local-acceptance policy.

## Visual contract 2026-10-24

1. [R-0260](requirements/done/R-0260.md) records the shared Playpen Sans Regular 14,
   ballpoint-stroke and flat-fill palette agreement in the [graphics manual](graphics.md).
   The user-supplied TIFF is preserved visually as a PNG reference; the game and
   runtime assets are unchanged. Active graphics, controls, export, help and
   store-art requirements consume the same contract without changing readiness.
2. Local acceptance on 2026-10-24 used base revision `148a77af` plus this
   documentation change in an isolated checkout. The mandatory Docker/Xvfb
   `--smoke` gate passed all 4,720 model/JUnit tests, ten selected UI scenarios
   and nine support checks: 4,739 tests, zero failures, errors or skips, in
   286.426 seconds against the 300-second budget. Complete reports and the
   source manifest are preserved locally under
   `target/verification/run-l2fjomct/`; completion record:
   `$PRE_R0389_LOGS/completions/20261024T161047Z-0a97e661a446/`.
3. All 19 completion-runner, 21 local-worker and nine documentation checks
   passed, as did strict MkDocs. The generated graphics page embeds an
   existing PNG reference at the correct relative path. Closing the status,
   moving this record and repairing links required fresh documentation checks;
   executable sources and test selection did not change after the gate.
4. This is acceptance of the written agreement and its reference asset, not
   evidence of a completed runtime redesign or full regression. Remote CI and
   publication were not inspected.


## Documentation-only acceptance — 2026-10-24

1. [R-0264](requirements/done/R-0264.md) records the user's explicit exception
   for documentation-only commits. Instructions, the policy, runner guidance and
   active capture requirements now agree. Runtime code, test runners, CI and
   publication gates are unchanged.
2. This documentation change also captures the fixed Original World target in
   [R-0263](requirements/done/R-0263.md); its map implementation remains unselected.
   All nine documentation consistency tests and strict MkDocs passed under the
   amended policy. The earlier game-test run dispatched for R-0263 predates this
   exception and is separate evidence, not a game-test requirement for this commit.
3. Remote CI and publication are not inspected. A successful local check or push
   does not establish that Pages or a game distribution was published.


## R-0270 control classification — 2026-10-25

1. [R-0270](requirements/done/R-0270.md) captures the requested separation of game-wide
   controls and selected-unit commands, including conditional/cancellation variants.
   The inventory was inspected at `fb6ee004765c15253691fb26ba456dc447b2784e`;
   no runtime implementation or player verification is claimed.
2. All nine documentation consistency tests passed (0.014 s). The strict MkDocs
   build failed because the concurrently authored, unrelated `R-0269.md` links to
   a not-yet-present `r-0269-illustrated-terrain-help-2026-10-25` anchor in
   `functional-tests.md`; see local log `target/r0270-mkdocs.log`. No commit or
   push was made for this capture. Unrelated working-tree edits are preserved.
   Model/JUnit and Docker smoke are not required for this documentation-only scope.
3. Remote CI and publication are not inspected or verified.
4. The user subsequently selected implementation. R-0270 is now done after
   the affected UI checks and mandatory local acceptance; exact selections,
   failed attempts, repairs and passing counts are recorded in the
   [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L17896).
   This local acceptance does not verify remote regression or publication.

### Colony marker proposals — 2026-10-25

1. [R-0280](requirements/done/R-0280.md) and the [colony gallery](graphics-colony-proposals.md) record ten compact visual proposals after the user rejected oversized illustrations. Source inspection used `33d56b1e`; only documentation and its illustrations belong to this change.
2. The original screenshot copy is byte-identical. Geometry checks passed for all 120 size/defense markers, including transparent margins within every 45 × 45 px cell. Ten full-screen compositions export at 1195 × 967 px; ten comparison crops retain the same 1× scale. Pixel comparison passed for all ten compositions: no pixels outside the four intended marker/name regions changed against the same rendered source. Visual review checked the full map and all ten crops, including label clipping. Rendered HTML contains both illustrations; the requirement retains `new` and its four chapters.
3. Nine documentation consistency tests passed with zero failures, errors or skips. The first strict MkDocs run rejected an unsupported custom-anchor suffix on this evidence heading; removing it restored the normal heading anchor. The corrected strict build passed; its log is `target/colony-proposals/mkdocs.log`. No runtime assets, Java, tests or configuration are changed by this task; model/JUnit and Docker/Xvfb smoke are exempt for this documentation-only commit.
4. Selection, gameplay implementation and verification of remote CI or publication are not part of this visual exploration. Unrelated working-tree changes are preserved.

### Colony house-count follow-up — 2026-10-25

1. Continuing [R-0280](requirements/done/R-0280.md) from source `7064666a`, the user approved the compact visual direction and explicitly permitted slight tile overhang while asking for one-, two- and three-house experiments. The [updated gallery](graphics-colony-proposals.md#dalsi-zkouska-jeden-dva-a-tri-domky) contains three arrangements A–C, two native-scale comparisons and three full-screen compositions. The earlier ten alternatives and their evidence remain unchanged.
2. Source and raster checks passed for all 36 house-count/defense combinations: exactly one, two or three house geometries, unchanged 1.35 px pen stroke, up to 4 px horizontal overhang and no vertical overhang. All three full-screen compositions preserve pixels outside the intended marker/name regions. Visual review checked both comparison sheets and the full B screenshot. These checks validate documentation artwork, not gameplay behavior.
3. All nine documentation consistency checks passed with zero failures, errors or skips; strict MkDocs passed. Logs are `target/colony-proposals/growth-doc-tests.log` and `target/colony-proposals/growth-mkdocs.log`. Rendered HTML contains both new comparisons and the updated visual rule. This change contains documentation and documentation-only SVG/PNG assets; model/JUnit and Docker/Xvfb smoke are exempt. Runtime implementation, population thresholds and remote publication verification remain outside this task.

## Unit map proposals — 2026-10-25

1. [R-0285](requirements/done/R-0285.md) and the [unit gallery](graphics-unit-proposals.md) preserve the current resource-based inventory and ten alternative unit families. The source inventory was checked against `cbbe0abb`: 35 unit types, four additional colonist equipment pictures and one damaged artillery picture. The proposal does not change runtime assets or gameplay.
2. Visual review covered the current overview, all ten final generated sheets and the comparison at 45 × 45 px preview size. All sheets contain U01–U35 and E01–E05; family 02 uses nine and seven entries in its final two rows. The comparison contains 50 small viewports and ten 2× colonist viewports. Cropping was corrected to exclude labels and to follow family 02's different row layout. These are concept previews, not screenshots of an implemented game change.
3. All nine documentation consistency tests passed with zero failures, errors or skips, and the strict MkDocs build passed. Source checks confirmed 35 unique unit identities, 40 legend entries, ten distinct PNG files, complete prompt records and the fixed preview geometry. Rendered HTML includes the current overview, comparison, ten complete sheets and linked legend. Logs belong to `target/unit-proposals/`. The documentation-only scope is exempt from model/JUnit and Docker/Xvfb smoke checks under the local acceptance policy. No tooling or runtime files change.
4. The requirement remains `new` while the user selects a visual direction. Final SVG cleanup, equipment precedence, in-game readability, local gameplay acceptance and publication are not established by this study. Remote CI and Pages are not inspected for this task.

## R-0296 question-mark proposals — 2026-10-26

1. Scope: [R-0296](requirements/done/R-0296.md), three documentation-only vector alternatives and a [comparison](graphics-assets/question-marks-2026-10-26/comparison.png). Source inspection used `0a85fe547218dd4e23107ef91acbe30e3486fdf7`; current map contours supply the 1.6-pixel line and terrain ink color. The current Playpen Sans glyph and the terrain comparison motifs come from the repository sources.
2. Visual review checked all three enlarged symbols, rounded caps and dots, readable labels, and the 45-pixel schematic map samples. The preview clearly distinguishes proposed artwork from a game screenshot. Runtime code, runtime assets, gameplay and tests are unchanged.
3. The exact staged proposal scope passed all nine documentation consistency checks and strict MkDocs. XML checks confirmed all three standalone alternatives have a 45-pixel view box, 1.6-pixel rounded strokes and the shared terrain ink color. Logs are retained under `target/r0296/`. Model/JUnit and Docker/Xvfb smoke were not run under the documentation-only exemption; these assets are not runtime artwork. Remote CI and publication were not inspected.

## R-0298 save-load navigation — 2026-10-26

1. The [navigation proposal](save-load-navigation.md) and [R-0298](requirements/done/R-0298.md)
   capture the requested screen map without implementing gameplay. Five local
   PlantUML sources and SVG illustrations cover menu/game screens, manual saving,
   loading/recovery/deletion and protection of unsaved progress. Existing
   checkpoint frequency and retirement remain separate authoritative contracts.
2. PlantUML 1.2026.1 rendered all five sources successfully. Visual review of
   the raster previews checked Czech text, branches, error routes and returns;
   clickable SVGs provide full-size diagrams in the rendered page. This is
   documentation design review, not a player study or game execution.
3. All nine documentation consistency tests passed with zero failures, errors
   or skips, and the strict MkDocs build passed on an export of exactly the
   proposed documentation commit (base `f55ce30216b2aa253a4502ac7c922470d5024619`).
   The task's acceptance export and logs are under `target/r0298/`. Only this
   task's documentation belongs in the commit; unrelated working changes remain
   outside it. Model/JUnit and Docker/Xvfb smoke are exempt for this documentation
   scope. Remote CI and publication are not inspected or claimed.

## Settings design proposals — 2026-10-27

1. [R-0309](requirements/done/R-0309.md) offers three alternatives for all existing
   Settings controls: Papírový formulář, Dva listy and Kompaktní seznam. The
   screenshots are browser mockups with sample values, not game screenshots.
   The user has not selected a design or authorized its implementation.
2. Browser inspection checked all three layouts at 1024-pixel viewport width
   and their stacked layout at 360 pixels (328 pixels of preview content,
   without horizontal overflow). Language selection updated Czech/English
   labels; checking the grid changed its visible state; a keyboard step changed
   volume from 60 to 70 percent and back. These are preview checks, not JavaFX
   or game acceptance. The mockups do not modify game preferences.
3. Nine documentation consistency checks and strict MkDocs passed on the
   acceptance export in `target/settings-proposals/acceptance/`. Evidence
   is retained in `target/settings-proposals/docs-tests.log` and `mkdocs.log`.
   The earlier whole-working-tree build failed on an unfinished R-0310 anchor;
   that result is preserved in `mkdocs-working-tree.log`, separately from the
   accepted proposal documentation.
   The proposal sources were included in concurrent integration `7299ae07`;
   this documentation follow-up links the completed R-0307 dependency and
   records the proposal checks. No Settings runtime source changed for R-0309.
   Model/JUnit and Docker/Xvfb are exempt for this documentation-only scope.
   Remote CI and publication have not been inspected or claimed here.
## R-0311 developer mode proposal — 2026-10-27

1. [R-0311](requirements/done/R-0311.md) captures a proposed runtime developer
   preference, F3 shortcut and hover coordinates. Source inspection used
   `d7308d49149eea9ab476966dee6968090a32f907`; the existing launch flag also
   controls CSSFX and hidden menu behavior. The requirement keeps the proposed
   display preference separate. No runtime implementation was requested by
   this advice/capture task.
2. All nine documentation consistency checks passed with zero failures,
   errors or skips, and strict MkDocs passed. Acceptance uses a scoped export
   of the base revision plus only R-0311, its backlog entry and this record,
   excluding concurrent R-0310 work. Logs are retained in
   `target/r0311/docs-tests.log` and `target/r0311/mkdocs.log`; the export is
   `target/r0311/acceptance/`. Model/JUnit and Docker/Xvfb checks are exempt
   for this documentation-only change. Remote CI and publication were not
   inspected; the push does not prove publication.

## Lake animation proposals — 2026-10-27

1. [R-0314](requirements/done/R-0314.md) captures seven expanding-ring and seven
   small-wave proposals in the supplied map screenshot. Source inspection used
   `121b08aa`; the [graphics catalogue](graphics.md#animace-jezera-navrhy-27-rijna-2026)
   preserves the original crop and fourteen animated GIFs. These are composited
   design previews. No game source, runtime asset, test or configuration changes.
2. Headless browser checks passed for all fourteen moving variants, six-second
   loop boundaries, matching restored-water colour, unchanged fish, play/pause,
   1×/2× scale, 320 px layout without horizontal overflow and zero browser errors.
   Every GIF retains the complete 6000 ms cycle; 75 input frames encode to 64–75
   frames because identical frames are merged. The preview was visually reviewed
   at desktop width. Evidence is retained in `target/r0314/browser-verification.json`.
3. Initial preview review detected a colour-profile mismatch in the restored
   water, corrected by sampling the browser-rendered screenshot. Export checks
   then identified an incorrect fixed frame-count assertion and a missing
   per-frame delay list. The export now verifies retained movement and total
   duration. All preview/export checks were rerun successfully; the failed
   diagnostics remain in `target/r0314/initial-diagnostics.txt`.
4. Model/JUnit and Docker/Xvfb checks are exempt for this documentation-only
   proposal scope. Browser verification does not establish JavaFX rendering,
   gameplay acceptance or user selection. Remote CI and publication were not
   inspected; a push does not prove publication.
5. All nine documentation consistency checks passed with zero failures, errors
   or skips, and the strict MkDocs build passed. Logs are retained in
   `target/r0314/docs-tests.log` and `target/r0314/mkdocs.log`. The committed
   scope contains only documentation sources and proposal images.


## R-0318 unknown preview analysis — 2026-10-27

1. [R-0318](requirements/done/R-0318.md) records the user's screenshot, source
   analysis at `c9d172e18375dc891edf2bb8fdf3e8414f3bda84` and a proposed shared
   fog painter. The requirement remains `new`; the broader limitations of
   discovered-tile previews are identified without authorizing implementation.
2. The task changes only the requirement, backlog link and this evidence.
   No gameplay code, tests, runtime assets or configuration changed. Model/JUnit
   and Docker/Xvfb checks are exempt for this documentation-only scope.
3. All nine documentation consistency checks passed with zero failures, errors
   or skips; strict MkDocs passed. Rendered requirement review checked its four
   chapters, `new` status, source links and separation of proposed behavior from
   verified facts. Logs are retained in `target/r0318/docs-tests.log` and
   `target/r0318/mkdocs.log`. No runtime reproduction, remote CI inspection or
   publication verification is claimed.

## R-0321 screen design proposals — 2026-10-27

1. [R-0321](requirements/done/R-0321.md) captures three proposed layouts for each of
   ten screen families, based on source revision
   `d318a0508266708c61e79b92af7f8a744fdb8be0` and the saved R-0307 screenshots.
   The requirement remains `new`: choosing a screen precedes detailed refinement
   and implementation. Sample values in the conversational prototypes are not
   game-state observations or new rules.
2. The documentation-only commit contains the requirement, its backlog link and
   this evidence. Nine documentation consistency checks passed without failures,
   errors or skips, and strict MkDocs passed. Rendered-source review checked the
   four chapters, status, relative links and all thirty named proposals.
3. Local browser checks covered ten screens, three variants and three viewport
   widths (1024, 360 and 320 pixels): 90 layout/content checks and six interaction
   checks passed without JavaScript errors. Manual screenshot review covered
   statistics, Congress and colony designs. Local prototypes and check output
   are in `target/screen-designs-2026-10-27/`; they are conversation material,
   not game runtime assets or published documentation.
4. No JavaFX gameplay implementation or player observation is claimed.
   Model/JUnit and Docker/Xvfb phases are exempt for this documentation-only
   scope. Remote regression and publication were not inspected.

## R-0325 help refinement proposals — 2026-10-27

1. [R-0325](requirements/done/R-0325.md) captures the user's annotated follow-up to
   full-window Help at `d45d059b`: title in the header, no common outer frame,
   search limited to the left index, a higher article, and hand-drawn search
   and vertical-scroll controls. Status remains `waiting for refinement` until
   a variant is selected. This task implements no JavaFX change.
2. Three conversational mockups compare Přímá úprava, Otevřený atlas and
   Dvojstrana. All retain Playpen Sans Regular 14, the current unit artwork,
   the top OK action and bottom status. The Czech reference prose is abbreviated
   sample content for layout comparison, not new or independently verified rules.
3. Final browser checks passed 12 layout groups (three designs at 1024, 736, 360
   and 320 pixels), three interaction groups (search including body text, no
   results, topic selection, scrollbar and preview return) and four native
   carousel-navigation checks. There were no JavaScript errors in the layout/
   interaction run. Visual review covered all three desktop designs and the
   narrow Otevřený atlas. The narrow layout is a conversational preview, not a
   change to the game's minimum supported window size.
4. Prototype/check files are under `target/help-designs-2026-10-27/`; they are
   conversation material, not runtime assets or published documentation. The
   same reviewed fragment is retained in this task's visualization directory.
5. This commit contains documentation only. Nine documentation consistency tests
   and strict MkDocs passed; logs are `target/help-designs-2026-10-27/docs-tests.log`
   and `target/help-designs-2026-10-27/mkdocs.log`. Review checked the four-chapter
   requirement, status, links, the five shared requested adjustments and three
   alternatives. Model/JUnit and Docker/Xvfb tests are exempt for this scope.
   No gameplay implementation, player study, remote CI inspection or publication
   verification is claimed.

## R-0328 help background proposal — 2026-10-28

1. [R-0328](requirements/done/R-0328.md) captures a preview-only color request on base
   `94a591ff`. The generated edit in the conversation shows an ivory middle
   background matching the header/footer, preserving the arrangement of the
   search/index and article. It is not a game screenshot or pixel-exact font/color
   evidence. The intended runtime color is `#FFF9EC`.
2. No executable source, tests, runtime assets/data or configuration changed.
   Documentation consistency and strict MkDocs are the applicable acceptance;
   model/JUnit and UI tests are not required for this documentation-only scope.
3. The preview remains outside runtime assets. Implementation, remote regression
   and distribution publication are not claimed or checked.
4. Documentation acceptance passed: nine consistency checks and strict MkDocs.
   Logs are retained in `target/r0328/docs-tests.log` and `target/r0328/mkdocs.log`.

## R-0328 help background implementation — 2026-10-28

1. The user explicitly requested implementation and push **without tests** after
   reviewing the preview. This task-specific instruction overrides ordinary local
   acceptance for this change; it does not change the default workflow.
2. On base `248acfcf`, Help-local CSS changes the middle page/viewport and vertical
   scrollbar backgrounds to `#FFF9EC`. Shared styles, inner panel colors and layout
   are unchanged. The diff was reviewed; no Java files or test scenarios changed.
3. Model/JUnit, targeted Docker UI, smoke, documentation tests and strict MkDocs
   were not run for this implementation. The earlier documentation-only pass
   remains evidence for the proposal only. No new game screenshot, runtime visual
   acceptance, remote CI result or published distribution is claimed.

## R-0329 help border proposals — 2026-10-28

1. [R-0329](requirements/done/R-0329.md) captures the user's request for proposals only,
   based on the supplied Help screenshot and source `3e5d70ae`. Four designs retain
   the same topic index and three-unit sample while comparing sketched frames,
   removal of alternating row fills, a single divider and fewer table decorations.
   The original unit and coin artwork and Playpen Sans Regular 14 are reused.
2. The conversation preview is a separate prototype, not a screenshot of changed
   game code. Its narrow layout and design toggles do not introduce game settings
   or alter minimum game-window dimensions. Other topic text is explicitly only a
   layout placeholder; the three unit entries and Movement excerpt retain the
   existing reference wording.
3. Final browser checks passed **16 layout groups** (four variants at 1024, 736,
   360 and 320 px), **four interaction groups** (search, no results, topic changes
   and scrolling) and **six native carousel navigation steps**, with no JavaScript
   errors. Results are retained in `target/help-borders-2026-10-28/checks.json`.
   Visual review corrected an inherited preview font override before the final
   checks. One intermediate check used a stale wrapper after regeneration required
   `--force`; its failed log remains `check-stale-preview.log` and is not acceptance.
4. Visual review covers the final desktop and narrow variants. No runtime source,
   test scenario, asset/data or build configuration changed. Documentation
   consistency and strict MkDocs are the applicable checks; model/JUnit and Docker
   UI acceptance are not required for this documentation-only commit. Remote CI,
   a published distribution and player-study results are not claimed or inspected.

5. Final documentation acceptance passed nine consistency checks and strict
   MkDocs. Logs are retained in `target/help-borders-2026-10-28/docs-tests.log`
   and `target/help-borders-2026-10-28/mkdocs.log`.

## R-0330 coast join analysis — 2026-10-28

1. [R-0330](requirements/done/R-0330.md) is an investigation and static preview on
   `3e5d70ae15a9df20d28d8513e0201115088d93b5`. No executable source, runtime
   asset, fixture or configuration was changed. The four proposed contour edits
   exist only in the temporary export and documentation comparison.
2. Re-exporting the original SVG at 648 × 432 produced **zero different pixels**
   against the committed runtime atlas. Removing the four initial edge segments
   changed **44 atlas pixels**, including unused gutters, and **16 pixels inside
   runtime crops**, all within cells `(8,1)`, `(9,1)`, `(8,2)` and `(9,2)`.
   Every other runtime crop is pixel-identical. Assertions and counts are saved
   in `target/r0330/preview-check.json`; source/export reproductions are alongside it.
3. Visual review checked the [comparison](graphics-assets/coast-joins-2026-10-28/comparison.png)
   with and without the grid. It reproduces atlas cropping, 180° rotation and
   the grass tint; it is not a JavaFX screenshot or gameplay acceptance.
   An initial self-check incorrectly treated atlas gutters as runtime tiles;
   the corrected check distinguishes both and retains the complete changed-pixel
   counts. No product source was changed to make that check pass.
4. All **9 documentation consistency tests passed**, with zero failures, errors
   or skips; **strict MkDocs passed**. Logs are retained in
   `target/r0330/docs-tests.log` and `target/r0330/mkdocs.log`. Model/JUnit,
   Docker/Xvfb UI and smoke were not run for this documentation-only change;
   future runtime implementation still needs those phases. Remote CI and
   publication were not inspected.


## R-0329 Help frame implementation — 2026-10-28

1. Following the [prototype comparison](#r-0329-help-border-proposals-2026-10-28),
   the user selected **Frames without stripes** for implementation. The runtime
   change is confined to Help CSS: two curved native-panel contours, uniform
   ordinary topic backgrounds and wrapped long names. Layout, sand selection,
   underline, article tables, original artwork and native input remain.
2. Local [acceptance evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L19369)
   records 4,782 passing model/JUnit tests and 17 passing targeted UI/source-contract
   checks. Three older Congress expectations were updated to the existing
   full-window/card behavior uncovered by the shared journey; gameplay assertions
   remain. Earlier failed attempts are retained and are not relabeled successful.
3. Review covers the actual English full/small/Units and Czech screenshots,
   the scoped CSS/test diff and Java formatting. Final smoke passed 21 checks
   in 209.300 s, below the 420 s budget, with zero failures/errors/skips. Runtime
   source hashes match final UI/smoke snapshots; model inputs are unchanged.
   Remote CI and publication are not requested or claimed.

4. Final documentation acceptance passed all nine consistency tests and strict
   MkDocs. Logs: `target/r0329/docs-tests-final.log` and
   `target/r0329/docs-build-final.log`. R-0329 is complete and archived under
   `requirements/done/`; no generated site output is committed.

## R-0340 harbor palette proposals — 2026-10-29

1. Documentation-only scope on base `a69755e0`: seven independent built-in ImageGen palette edits, exact prompt records and the [proposal comparison](graphics.md#barevne-varianty-pristavu-podle-hlavni-mapy-29-rijna-2026). The two user-provided screenshots define composition and map palette. Runtime code, assets, tests and configuration are unchanged.
2. The main agent visually inspected all seven generated full frames: distinct muted sea/sky/stone/vegetation families, retained layout and pen drawing, and no intentional recolouring of goods or shared controls. These are concept images, not executed game captures or pixel-identity proof. No variant has been selected.
3. A task-local comparison retains all seven full-frame previews and both source references; previews are encoded as WebP only for delivery, while PNG originals and exact prompts are preserved in docs. Browser review passed all seven alternatives at 1024 px and 360 px: exactly one visible design per step, all nine images loaded, references expand, and no horizontal overflow. The inline fragment is 851,156 bytes; the full-size originals remain separate. Evidence is retained under `target/harbor-palettes/`.
4. Documentation consistency passed **9 checks**, zero failures/errors/skips; strict MkDocs passed. The requirement is closed for proposal delivery only. Model/JUnit and Docker smoke are exempt for this documentation-only scope. No remote CI or publication is inspected.


## R-0341 game heading proposal — 2026-10-29

1. [R-0341](requirements/done/R-0341.md) captures the request for shared left-hand game headings and the map title `mappa mundi`. The conversation preview uses Playpen Sans regular at 28 px, a 72-pixel top bar and 16-pixel side insets, retaining the existing map and toolbar artwork. These are proposal values, not a claim of implemented JavaFX behavior.
2. The standalone preview was inspected in headless Chromium at content widths 328, 1068 and 1528 pixels. The heading explanation appeared on hover and keyboard focus and restored the ordinary status message on pointer exit. Checks observed a 72-pixel header, matching 16-pixel insets, the loaded embedded font and no outer horizontal overflow or script errors; the wide layout retained button labels and narrower layouts used icons. The optional title-size control changes only the preview.
3. The fragment remains in this conversation as `mappa-mundi.html`; it is under the 1 MB inline limit and embeds its image/font resources. The repository change contains requirement, UX, backlog and evidence Markdown only. Source base is `0dab5d82`; game code, assets and behavior are unchanged.
4. Diff checks and the strict MkDocs build passed. No game tests were run for this documentation-only proposal. Remote CI, Pages deployment and distributions were not inspected; preview inspection is not game acceptance or a player study.
5. The subsequent approved implementation uses the exact spelling **Mappa Mundi** and incorporates the shared content-width limit from R-0342. Its actual JavaFX screenshots and local acceptance are recorded in [functional evidence](https://github.com/jajir/microcol/blob/a9ef0afa65acf455b4c7ca4f2bd36260bc3bba10/docs/functional-tests.md?plain=1#L6449); the preceding items remain the history of the earlier preview.

## R-0350 minimap proposals — 2026-10-30

1. Design-only scope: [R-0350](requirements/done/R-0350.md), seven generated PNG proposals and their [gallery](graphics.md#minimapa-sedm-navrhu-30-rijna-2026). They use the user-supplied game screenshot as a visual reference. The active requirement remains new; the task does not implement minimap navigation or establish exact world-coordinate mapping.
2. The seven selected images and the local comparison gallery were visually inspected. A discarded draft changed the large map shoreline; its selected replacement restores the main-map style. Preview output remains in `target/minimap-proposals-2026-10-30/`, outside the committed sources.
3. The working-tree strict build stopped at an existing link to `PanelConstructionSimple.java`, removed by concurrent, uncommitted colony work. This failed result is preserved in `target/minimap-proposals-2026-10-30/mkdocs-working-tree.log`. Acceptance is checked on a source snapshot of the proposed documentation-only commit, excluding that unrelated work. On that snapshot based on `75a75a4e`, all nine documentation consistency tests passed with zero failures, errors or skips, and strict MkDocs passed. Logs are retained in `target/minimap-proposals-2026-10-30/docs-tests.log` and `mkdocs.log`. The task changes documentation and documentation-only images; model/JUnit and Docker/Xvfb are exempt under the local acceptance policy. Unrelated colony implementation changes are excluded. Remote CI and publication are not inspected.

## R-0350 minimap scale proposals — 2026-10-30

1. Follow-up design-only scope: [seven additional minimap reductions](graphics.md#minimapa-sedm-meritek-30-rijna-2026), their final prompts and an update to the existing active [R-0350](requirements/done/R-0350.md). Target world-to-view width ratios are 3, 4, 5, 6, 8, 10 and 12. They are approximate prompt targets; the static screenshots do not establish an exact rendering scale or actual terrain beyond the reference view.
2. All seven selected images were visually inspected. Two discarded drafts used a portrait viewport; their selected replacements have a horizontal rectangle. The comparison retains the same minimap footprint and shows a progressively smaller viewport. A local HTML comparison is kept under `target/minimap-scales-2026-10-30/`; generated HTML is not committed. No runtime rendering, navigation, game assets or tests change.
3. Documentation acceptance is checked on a source snapshot of the proposed commit, excluding unrelated uncommitted colony implementation. On the snapshot based on `a1ff4220`, all nine documentation consistency tests passed with zero failures, errors or skips, and strict MkDocs passed. Logs are retained as `target/minimap-scales-2026-10-30/docs-tests.log` and `mkdocs.log`. Model/JUnit and Docker/Xvfb are exempt for this documentation-only scope. Remote CI and publication are not inspected.


## R-0353 building-tier proposals — 2026-10-30

1. Documentation-only scope: [R-0353](requirements/done/R-0353.md), [five complete concept sets](graphics.md#budovy-pet-navrhu-od-pristresku-k-manufakture-30-rijna-2026), ten final PNG sheets, their exact built-in ImageGen prompts, family/type mapping and one retained pre-refinement reference. The current runtime SVG/PNG assets and executable code are unchanged. No implementation is authorized by selecting a visual preference alone.
2. Source base: `000779d58163b024a4306376e7fdc42724261500`. Final documentation acceptance uses an index snapshot on `7563baa6`, including only this task’s documentation patch and excluding the unrelated untracked R-0355 analysis. The user explicitly chose all 41 forms in every proposal. Each of five sets has 22 craft illustrations on sheet A and 19 civic/storage/stable/defense/maritime illustrations on sheet B, totaling 205. The map was checked against all 41 `ConstructionType` identities and their actual upgrade chains; two-level and single-level families keep their empty cells.
3. Visual review covered every final sheet: eight rows, three ordered stage columns, open basic work shelters, simple one-storey intermediate workshops, larger multi-storey final industrial buildings, appropriate professional objects and recognizable non-industrial equivalents. One targeted edit replaced the church-like university in set 1 with a secular academic building; the original is retained under `reference/`. The other cells remain present. Generated sheets are 1086 × 1448 pixels (set 3B: 1086 × 1449), so the larger requested prompt dimensions are not claimed as delivered resolution.
4. These are static design references, not SVG production assets, runtime screenshots, historical reconstruction or evidence of readability at final game icon size. Existing local acceptance policy exempts this documentation-only scope from model/JUnit, Docker UI and smoke runs. Documentation consistency, strict MkDocs and gallery review are the local completion checks; remote CI/Pages/distribution publication is not inspected.

5. Local validation passed **9 documentation consistency tests** and a strict MkDocs build. Logs are `target/r0353/docs-tests.log` and `target/r0353/mkdocs.log`. In-app browser review at a 1280-pixel viewport verified all five expand/collapse controls and all ten loaded final images; the page had no horizontal overflow. Individual poster content was reviewed directly at its delivered size. No final-size runtime or mobile gallery usability claim is made. Final documentation-only diff review and model identity/chain coverage checks passed.
6. The first partial index snapshot omitted non-document repository-link targets (including `akropia-site/`), so that snapshot's strict build failed during link checking. The setup log remains `target/r0353/mkdocs-incomplete-snapshot.log`. The final check uses a complete index snapshot, still excluding unrelated untracked files; no link or validation rule was weakened.
## R-0356 minimap refinement proposals — 2026-10-30

1. Documentation-only proposal scope on baseline `8d1c44b4`: [R-0356](requirements/done/R-0356.md), three PNG mockups, the user-supplied reference, exact built-in ImageGen prompts and a comparison in [graphics](graphics.md#minimapa-nadpis-a-hladkost-pobrezi-30-rijna-2026). No runtime source, assets, data, tests or build configuration change.
2. All three generated outputs were visually inspected. Each retains the map frame and rectangular camera indicator, shows the exact heading “Minimap”, and omits the dashed focus decoration and bottom hint. The two derived alternatives visibly distinguish rounded corners from flowing contours while retaining the map's main shape, terrain colors and gray unexplored area. These are visual proposals, not measured geometry, real-font rendering, runtime screenshots or player-test evidence. Final selection remains pending.
3. Documentation consistency and strict MkDocs are the applicable acceptance checks. Model/JUnit, Docker UI and smoke are exempt for this documentation-only scope. No remote CI, Pages deployment or game distribution is inspected or claimed.
4. Local checks passed: **9 documentation consistency tests**, zero failures/errors/skips, and **strict MkDocs**. Logs are retained in `target/r0356/docs-tests.log` and `target/r0356/mkdocs.log`. The final diff contains only documentation and design references; no runtime acceptance is claimed.

## R-0357 flat building proposals — 2026-10-30

1. Documentation-only scope on baseline `c25c6991`: [R-0357](requirements/done/R-0357.md), [five further complete concept sets](graphics.md#budovy-pet-jednodussich-navrhu-podle-hlavni-mapy-30-rijna-2026), ten final PNG sheets, the user-supplied main-map reference, exact ImageGen prompts and family/type mapping. No runtime source, assets, data, tests or build configuration change. Unrelated R-0358 work is excluded from acceptance and commit.
2. The previous round's architectural content was accepted as useful, but its detailed rendering was rejected as unsuitable for the map. Directions 6–10 use sparse outlines, simple masses and limited flat-color treatment. All final sheets are 1024 × 1536 pixels; they are raster design references, not production SVG or evidence of readability at game icon size. Subtle generated color unevenness is not a waiver of the production solid-fill contract.
3. All ten sheets were visually reviewed: 22 craft forms on A and 19 other forms on B, 41 per direction and 205 total. Programmatic mapping agrees with all 41 current `ConstructionType` identities and 16 exact upgrade chains, including missing levels. Direction 10 was revised to reduce line weight and colored areas; both original sheets remain in `reference/`, with exact edit prompts and final file hashes in `prompts.json`.
4. Required local checks for this scope are documentation consistency, strict MkDocs and gallery review. Model/JUnit, Docker UI and smoke are not required for documentation-only proposals. Nine documentation consistency tests and strict MkDocs passed; no remote CI, Pages or distribution publication is inspected.
5. In-app browser review at a 1280-pixel viewport verified all five expand/collapse controls and all ten loaded final sheets; no horizontal page overflow was observed. Individual poster content was reviewed at delivered size. Final acceptance uses a complete index snapshot excluding unrelated working-tree changes; logs are `target/r0357/docs-tests.log`, `target/r0357/mkdocs.log`, and `target/r0357/coverage.log`. No runtime or mobile-size readability claim is made.

## R-0363 production icon proposals — 2026-10-30

1. [R-0363](requirements/done/R-0363.md) supplies nine hand-authored SVG proposals and transparent PNG exports, a labeled comparison and a small-size sheet. Source inspection at `b17302c0` identified the three circled production goods as the legacy bell, cross and hammer aliases; no runtime file is changed. [Gallery and export command](graphics.md#zvony-krize-a-kladiva-tri-navrhy-30-rijna-2026).
2. Structural and export checks passed for all nine distinct vector-only sources: no bitmap/external references, nine byte-identical repeated 256 px exports, and transparent boundaries at 256, 45, 30, 25 and 15 px (45 size checks). Manual visual inspection covers all alternatives, readable production numbers and comparison with existing goods. At 15 px fine details merge; the silhouettes are the primary cue. These are static proposals, not in-game acceptance or a player study.
3. An initial checking script incorrectly required three paths per drawing; simple cross geometry needs only two. That arbitrary assumption was removed while retaining checks for actual vector geometry and named structure. A subsequent check caught an antialiased edge touching the 15 px mallet canvas; the mallet was inset and all 45 final size checks passed. Final check details are retained in `target/r0363/icon-checks.json`.
4. Documentation consistency and strict MkDocs are required for this documentation-only scope. Model/JUnit, Docker UI and smoke are exempt under the local acceptance policy. No remote CI, Pages or distribution publication is inspected or claimed.

5. Local documentation acceptance passed **9 consistency tests**, zero failures/errors/skips, and **strict MkDocs**. The complete source snapshot based on `b17302c0` excludes unrelated colony changes; logs are `target/r0363/docs-tests.log` and `target/r0363/mkdocs.log`. In-app browser review at 1280 px confirmed both loaded preview images and all nine SVG links. The final commit contains documentation and documentation-only illustrations.

## R-0366 compact building proposals — 2026-10-30

1. Scope: [R-0366](requirements/done/R-0366.md), three documentation-only layout screenshots in the [graphics gallery](graphics.md#kompaktni-budovy-tri-navrhy-30-rijna-2026). Existing artwork comes from `b94e1f8017f19e0277da748d73d8b29e42f3379e`; game source, runtime assets, tests and build configuration are unchanged.
2. Headless Chromium verified all three conversation-preview variants at 768, 520 and 360 px viewport widths: sixteen buildings, three nonzero production values, twenty-four worker positions, one worker and seven unbuilt labels per variant. All images loaded, the carousel switched correctly, no horizontal overflow or JavaScript error occurred. Visual inspection covered the three reference screenshots and the narrow vertical arrangements. The three-column horizontal layout is an alternative shape, not a claim of lower total height.
3. The first preview check addressed hidden picker buttons and was interrupted while waiting; changing the check to the visible next arrow exercised the actual carousel. The corrected final nine combinations passed. Local checking code, screenshots and detailed output are retained in `target/r0366/`; this is preview verification, not JavaFX gameplay acceptance.
4. Documentation consistency and strict MkDocs are the required acceptance for this documentation-only scope. Model/JUnit, Docker UI and smoke are exempt. Remote CI, Pages and distribution publication are not inspected or claimed.

5. Final documentation acceptance passed nine consistency tests with zero failures/errors/skips and strict MkDocs. Logs: `target/r0366/docs-tests.log` and `target/r0366/mkdocs.log`. Scope review confirmed documentation and proposal screenshots only.

## R-0367 building alignment proposals — 2026-10-30

1. Scope: [R-0367](requirements/done/R-0367.md), two documentation-only follow-up layouts and [screenshots](graphics.md#zarovnani-budov-dva-navazujici-navrhy-30-rijna-2026), based on `5348e66aefe8c25d002bd28af111e5fb5c7d2ad3`. Runtime artwork, game source, configuration and tests are unchanged.
2. Headless Chromium passed both variants at 768, 520 and 320 px viewport widths: six combinations, each with sixteen buildings, twenty-four worker positions, one worker, three production values and seven unbuilt labels. All images loaded; visible carousel controls switched the variants; no horizontal overflow or JavaScript error occurred. Geometry checks confirmed centered/right-aligned building boxes and a separate output column at the right edge with the quantity below its icon. Reference and narrow screenshots were inspected visually. Logs and checking code are retained in `target/r0367/`.
3. This is proposal verification, not gameplay acceptance. Documentation consistency tests and strict MkDocs are the required local gates; model/JUnit, Docker UI and smoke are exempt for the documentation-only scope. No remote CI or publication check is requested or claimed.

4. Local documentation acceptance passed nine consistency tests with zero failures/errors/skips and strict MkDocs. Logs: `target/r0367/docs-tests.log` and `target/r0367/mkdocs.log`. Final review covers documentation and two proposal screenshots only.

## R-0368 left building alignment — 2026-10-30

1. Scope: [R-0368](requirements/done/R-0368.md), one documentation-only [left-aligned proposal](graphics.md#obsah-vlevo-produkce-vpravo), prepared on `26d207ea612a5b2d3434566f73b17de6aa850a7c`. The existing centered/right-aligned previews remain available; no runtime assets, gameplay source, tests or configuration changed.
2. Headless Chromium passed three variants at 768, 520 and 320 px viewport widths: nine combinations with sixteen buildings, twenty-four worker positions, one worker, three production values and seven unbuilt labels each. Geometry checks confirmed the new left alignment and separated right-edge production with quantity below icon. Images loaded, switching worked, and no horizontal overflow or JavaScript error occurred. Reference and narrow screenshots of the new variant were visually inspected. Checks and logs are retained in `target/r0368/`.
3. Documentation consistency tests and strict MkDocs are the required local gates for this proposal. Model/JUnit, Docker UI and smoke are exempt for documentation-only scope. Game integration and remote publication verification are outside this request.

4. Local acceptance passed nine documentation consistency tests with zero failures/errors/skips and strict MkDocs. Logs: `target/r0368/docs-tests.log` and `target/r0368/mkdocs.log`. Final review confirmed documentation and one proposal screenshot only.

## R-0369 adjacent building production — 2026-10-30

1. Scope: [R-0369](requirements/done/R-0369.md), one documentation-only [proposal screenshot](graphics.md#zbozi-hned-vedle-budovy), based on `e47f822fd08c054b32325b9a933a65ee5255d7a4`. Production moves beside the illustration; the previous right-edge placement remains available for comparison. Runtime artwork, gameplay source, tests and configuration are unchanged.
2. Headless Chromium passed two variants at 768, 520 and 320 px viewport widths: six combinations, each retaining sixteen buildings, twenty-four worker positions, one worker, three output values and seven unbuilt labels. Geometry checks verified a 12 px gap between the image element and the new output block, quantity below icon and retained left alignment. All assets loaded, the carousel switched correctly, and no horizontal overflow or JavaScript error occurred. The new reference and narrow screenshots were visually inspected. Checking code and logs remain in `target/r0369/`.
3. Documentation consistency and strict MkDocs are the local acceptance gates for this documentation-only scope. Model/JUnit, Docker UI and smoke are exempt. No game integration or remote publication verification is claimed.

4. Local documentation acceptance passed nine consistency tests with zero failures/errors/skips and strict MkDocs. Logs: `target/r0369/docs-tests.log` and `target/r0369/mkdocs.log`. Final review confirmed documentation and one proposal screenshot only.

## R-0370 building spacing comparison — 2026-10-30

1. Scope: [R-0370](requirements/done/R-0370.md), one documentation-only [comparison image](graphics.md#tri-velikosti-svislych-mezer-vedle-sebe), based on `5b8eebdb0a1fc3093e3cc757ef72f39fadfd7471`. Three panels reuse the latest proposal with progressively tighter vertical gaps; artwork and game source remain unchanged.
2. Headless Chromium passed all three panels at 1056, 768 and 320 px viewport widths: nine combinations retaining sixteen buildings, twenty-four worker positions, one worker, three output values and seven unbuilt labels each. The wide view shows all three side by side; narrow views stack. Geometry checks confirm unchanged picture/worker sizes, decreasing picture/name and name/worker gaps, adjacent production, loaded assets and no horizontal overflow or JavaScript error. Reference and narrow screenshots were visually inspected. Checks and logs remain in `target/r0370/`.
3. Visual review prompted a 2 px increase in the tightest name row to keep the measured text bounds clear of the illustration. Final checks above cover the revised layout. This is proposal verification, not JavaFX gameplay acceptance.
4. Documentation consistency tests and strict MkDocs are the local acceptance gates. Model/JUnit, Docker UI and smoke are exempt for documentation-only scope. Game integration and remote publication verification were not performed.
5. Final local acceptance passed nine documentation consistency tests with zero failures/errors/skips and strict MkDocs. Logs: `target/r0370/docs-tests.log` and `target/r0370/mkdocs.log`. Scope review confirmed documentation and one proposal screenshot only.

## R-0421 route editor proposal — 2026-11-06

1. [R-0421](requirements/done/R-0421.md) captures the requested three-tab editor and the user's decisions about a route-wide waiting mode, fixed loading order, removing stop/goods-count limits and omitting a one-off departure action. This is a proposal and refinement record, not gameplay implementation or player observation.
2. The conversation preview reuses all sixteen genuine goods vector sources in colony order, adapting their outlines to black and approximately two logical pixels in the preview only. Runtime assets are unchanged. The committed [Stations](assets/route-editor-2026-11-06/stations.png), [Carriers](assets/route-editor-2026-11-06/carriers.png) and [Goods](assets/route-editor-2026-11-06/goods.png) screenshots are documentation references. All three were visually inspected.
3. Headless browser checks passed all nine tab/viewport combinations at 1024, 736 and 320 pixels, goods cycling, route-wide mode, carrier addition/removal, station addition/reordering, matrix synchronization and cancel restoration. Sixteen vector icons loaded; no page overflow or JavaScript errors occurred. The goods table scrolls horizontally at narrow widths. Initial browser launch used an unavailable default executable; selecting the existing cached headless Chromium resolved the setup failure. Evidence: `target/r0421/preview-check.log` and `target/r0421/verify-preview.cjs`.
4. This change contains documentation and proposal screenshots only. Model/JUnit, Docker gameplay UI and smoke phases are exempt under the documentation-only policy; preview checks are not substitutes for future gameplay acceptance. Remote CI, Pages and distributions were not inspected.
5. Local documentation acceptance passed: all 14 consistency tests, zero failures/errors/skips; naming audit zero unexplained occurrences; strict MkDocs build passed. A repeated preview check also covers five stations, demonstrating removal of the previous four-stop UI limit. Reviewed scope contains only the requirement, shared rule/UX/backlog/evidence updates and three proposal screenshots. Logs are in `target/r0421/`; unrelated backlog reordering remains outside this change.

### R-0421 final design answers — 2026-11-06

1. The user answered all three remaining questions: fixed unloading priority, completion of partial holds with ignored cargo preserved and unload-only departure, and home-port buy/sell instructions including waiting for funds. Updated the [authoritative rule](gap-analysis.md#route-editor-2026-11-06), [R-0421](requirements/done/R-0421.md) behavior/design, UX and backlog; chapter 4 now contains `None`. Status remains `new`, without gameplay implementation authorization.
2. Documentation-only acceptance on the source based on `3750dfa1`: all 14 consistency tests passed with zero failures/errors/skips; naming audit found zero unexplained occurrences; strict MkDocs passed. Logs: `target/r0421-decisions/`. Review covers five documentation files and preserves unrelated backlog reordering. No executable sources, runtime assets or preview files changed; model/JUnit, Docker UI and smoke are exempt. Remote CI and publication were not inspected.
