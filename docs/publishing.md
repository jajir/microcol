# Writing and publishing documentation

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
   use this order. First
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
repository identity, its Pages base and pinned historical links; `serve` is an optional local preview. When completion-runner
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
unique UC IDs, coverage of every rule in the [catalogue](game-rules.md#rule-catalogue), recognized status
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
