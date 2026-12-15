# Completion callbacks for Codex

Use the host-side
[runner](../../scripts/codex/run.py) for long worker, Docker and CI commands.
It uses the already installed Python, Codex CLI, Docker and GitHub CLI. It does
not install a daemon or change a model. The independent UX player mounts host
authentication only for its container session; credentials are never baked into
an image or exported with results.

## Test progress messages

1. Base chat updates on the saved `command.log`, `result.json` and available
   test reports. Name the last evidenced phase: waiting for the local test lock,
   Docker admission/recovery, image/container preparation, compilation,
   model/JUnit tests, UI tests, or cleanup/report validation. Starting a runner
   or container does not establish that tests have started. If evidence is
   missing or stale, say that the current phase or test-start status is unknown.
2. For a delay or failure, give the run ID or log path, the concrete operation
   (for example the labelled-container `docker ps` query), observed elapsed
   time and configured timeout when available. Keep lock waiting separate from
   execution time and retain the existing acceptance budgets. Never invent a
   duration; explicitly say when it was not recorded.
3. State whether tests had started, and distinguish a command timeout from a
   failed test. A timed-out Docker command proves that this command did not
   complete in time; it does not alone prove that the Docker service stopped,
   froze or has recovered. A running Docker Desktop window is insufficient
   evidence of service health. Identify any successful later probe precisely.
4. On retry, retain the failed attempt's evidence and identify the new attempt
   and its last evidenced phase. Say “retrying startup” if the first attempt
   never reached tests. Reserve “tests are running again” for actual test
   execution evidenced in both attempts. A later successful probe or test run
   does not establish the original cause or a permanent fix.
5. Example with **illustrative, not measured values**: “Attempt A: the Docker
   container-list query timed out after 20 s (limit 20 s); the test command
   never started. Attempt B: the same query completed in 0.4 s; compilation
   has started, test execution is not yet confirmed. Cause of the first timeout
   is unknown. Evidence: <run directory>/command.log.” Explain model/JUnit as
   game-logic tests when needed; it does not mean an AI model run.
6. When the same delay recurs, compare saved phase timings and failure output
   before attributing a cause or repeating a recovery claim. Report what is
   known, what remains unknown and the next bounded diagnostic step. Preserve
   other jobs and the completion-callback workflow; do not replace it with
   repeated polling. This reporting policy changes no runner behavior.

## Local Docker test lock

1. The runner serializes local
   test **jobs** for the current user across worktrees. `docker` and `verify`
   completion commands acquire `~/.cache/akropia/docker-tests.lock` before
   starting their execution watchdog. Direct `verify.sh` and `test-runner.sh`
   use the same [OS-lock helper](../../scripts/ui-tests/local_slot.py).
   Full verification may still run its two configured UI groups inside one job.
   This is a cooperative lock, not a FIFO scheduler or a Docker-wide limit.
   An explicit user request may use the isolated
   [parallel-run procedure](#user-requested-parallel-runs) below.
2. A waiting run logs `Waiting for the local Docker test lock`; `result.json`
   records `wait_seconds` separately from `elapsed_seconds`. Only waiting is
   excluded: both execution and acceptance budgets start when the lock is acquired,
   including recovery and final cleanup. The smoke wrapper also rejects a command
   that passed internally but exceeded 420 seconds during cleanup. Recovery
   failure blocks the new command. Cancellation while waiting leaves the holder
   untouched. Worker and remote-CI modes do not take this lock.
3. `flock` releases when its holder exits, including SIGKILL. The lock descriptor
   is not inherited. Before allowing a child to execute, the helper durably
   records its separate process group and start identity. After a crash, the next
   holder terminates that recorded group before checking Docker. A reused PID,
   corrupt recovery record or unsuccessful cleanup fails closed. Never remove
   the lock file to bypass a live lock; file existence is not lock ownership.
4. Managed containers carry `org.akropia.local-test` with the local user's UID.
   Recovery retains their Docker logs in the next command log and removes only
   those containers, then confirms none remain. Unlabelled/foreign containers
   are untouched. If Docker is unavailable, no new test command starts. Existing
   per-run reports and failed evidence remain in place.
5. Keep the selected checkout stable while waiting. Request revision/status are
   dispatch-time metadata; the verifier's manifest identifies the source captured
   after admission and is authoritative for acceptance. Targeted Docker tests
   retain their existing container-time source copy. Raw Docker commands or
   direct internal `verify.py` calls bypass the lock and are not supported local
   entry points. For a foreground targeted run, use:

   ```sh
   python3 scripts/ui-tests/local_slot.py -- \
     docker compose -f compose.ui-tests.yml run --build --rm ui-tests \
     -Dtest=PageVerificationContractTest -Dsurefire.failIfNoSpecifiedTests=false
   ```

6. Serialization removes competition between cooperating local test jobs; it
   does not guarantee that an individual run fits seven minutes. Serialization itself
   does not change test selection or the acceptance budget; the current limit is
   documented below. No remote regression is watched.
7. The R-0389 rename changed the lock path, the
   `org.akropia.local-test` container label, the Compose project and the
   completion log root. Tooling from a revision before that rename uses the
   former names, so the two generations neither share the lock nor see each
   other's containers. Do not start a renamed run while a pre-rename job is
   active; the first renamed run also starts with empty Compose volumes.
   No concurrent run of the two generations has been verified as safe.
8. Host directories created before 2026-11-02 keep the former product name and
   are not moved, renamed or migrated by R-0389. Historical evidence refers to
   them with these placeholders instead of the literal former name:
   `$PRE_R0389_LOGS` is the former product directory under `~/Library/Logs/`
   (completion records, Claude handoffs, local-worker, UX, delivery and
   distribution evidence); `$PRE_R0389_SUPPORT` is the former product directory
   under `~/Library/Application Support/` (local-worker lock and worktrees);
   `$PRE_R0389_CHECKOUT` is the directory name of host checkouts and Codex
   worktrees created before the rename. Completion IDs, dates and revisions in
   the evidence identify the records; the placeholders are not active paths.
   Runs started with renamed tooling write to `~/Library/Logs/Akropia/`.

## User-requested parallel runs

1. **Agreed on 2026-10-28, R-0333:** a brief explicit
   request such as "run this in parallel", "pusť to paralelně" or "use a separate
   Docker image" authorizes an isolated concurrent run for that task. Do not ask
   for the same approval or setup details again. Without that request, retain the
   default shared lock. This permission concerns local test jobs, not cloud-agent
   delegation or remote CI.
2. Record the existing runs' identities and a brief CPU, memory and disk snapshot.
   Prepare the new run without stopping, restarting or cleaning up any other job.
   Shared resource use alone is not a reason to request permission again; report
   a concrete execution blocker if one is observed. Resource contention can still
   cause a timeout or failure, which must remain visible in the evidence.
3. Give the run a unique image tag, container name, source snapshot and result
   directory. The verifier already builds a per-run image and pins its immutable
   image ID. For targeted Compose runs, use a task-specific project/image identity
   as well. Preserve other jobs' images, volumes and ports; do not use global
   prune or project-wide teardown on shared resources.
4. Isolate both the OS lock and cleanup owner. Use a task-specific lock path and
   `org.akropia.local-test` value, propagated through `AKROPIA_LOCAL_TEST_OWNER`.
   Never delete the default lock, reuse its owner label or launch a raw command
   that skips supervision. A separate image alone cannot prevent the default
   recovery logic from removing another job's containers.
5. The current runner has no parallel-mode CLI flag. Use a task-local copy of
   `scripts/codex/run.py` and `scripts/ui-tests/local_slot.py` under ignored
   `target/`: set the copy's repository root to the chosen checkout, import its
   copied lock helper, and give that helper a unique `LOCK_PATH` and `OWNER`.
   Keep its callback, process-group recovery, deadlines and cleanup logic.
   Retain per-run image isolation for verification and add the unique Compose
   project/image identity for targeted runs. Check that cleanup selects only
   this task's owner and preserves a foreign owner before starting it. Keep these
   operational copies out of the task's commit; do not change the shared runner
   merely to enable one requested run.
6. Dispatch with the exact originating task UUID and explicit timeout. Record
   the run directory and supervisor PID, then resume from the completion callback.
   Preserve the required model → targeted UI → smoke order within this task,
   source identity, complete reports and the 420-second smoke budget. After
   cleanup, verify that other runs were left intact. If replacing this task's
   already queued run, cancel only that identified waiting job and retain its
   cancellation evidence.

## Dispatch and resume

1. Use the **exact originating desktop task UUID**, not its title, the worker's
   child session ID, or a different task. Keep the desktop app and Mac available.
2. Start the command below from the selected checkout. The runner returns its
   unique evidence directory and supervisor PID after starting a detached local
   process. Record them in the task. Do independent work or end the current turn;
   do not repeatedly query a running process, sleep and ask the model to check it,
   or create another cloud agent to monitor it.
3. The local supervisor waits without model calls. It saves the result before
   attempting one `codex queue --thread` message on success, failure, cancellation
   or timeout. A message arriving during other work belongs to the same task;
   reconcile it with that work rather than starting duplicate verification.
4. On the callback, inspect that run's `result.json`, `command.log` and referenced
   worker/test/CI evidence. Completion is **not acceptance**. Preserve actual test
   names/counts/skips, required selected suites, formatting, independent review,
   bounded worker repair and publication checks. Reuse evidence only for the
   same checked source, environment and selection.

The source identity records HEAD and working-tree status at dispatch. A dirty
checkout is not an immutable snapshot: keep relevant source stable while tests
run and check the actual diff before reusing their evidence. Docker retains its
existing clean copy and report export; this wrapper does not change test inputs.

## Worker

Use the same job directory, profile and repair budget as the
[worker operating contract](local-qwen.md#prepare-invoke-verify):

```sh
python3 scripts/codex/run.py --thread TASK_UUID --timeout 7300 worker "$worker_job"
```

Pass an agreed `--profile` and diagnosed `--escalate-reason` after the job when
needed. The original launcher still controls the two-hour attempt, four-hour
cumulative budget, model identity, lock and unload. The outer 7,300-second limit
is a failsafe with cleanup allowance, not extra inference time. A callback points
to the new attempt; a preflight failure must not be mistaken for an older success.
Application of replacements, review, tests and lock release remain caller-owned.

## Docker tests

```sh
python3 scripts/codex/run.py --thread TASK_UUID --timeout 5400 docker
```

For an already justified targeted selection, forward the same Maven arguments:

```sh
python3 scripts/codex/run.py --thread TASK_UUID --timeout 3600 docker -- \
  -Dtest=PageVerificationContractTest -Dsurefire.failIfNoSpecifiedTests=false
```

This example retains a 90-minute local diagnostic watchdog; the expanded
[full CI budget](../development-builds.md#full-functional-regression-budget) is
configured separately. A watchdog does not justify accepting
partial results or shrinking a required suite. The runner owns one uniquely named
container. Timeout/cancellation stops that container as well as its Docker client;
other containers, images and volumes are untouched. Available reports remain in
`target/docker-ui/`; `command.log` identifies the new `run-...` directory. Forced
termination may leave incomplete reports, which remain a verification blocker.

The deadline ends command execution; bounded cleanup follows before notification.
It allows 45 seconds for graceful process exit, then up to 20 seconds each for
Docker stop and removal. Delivery has its own 30-second limit.

The original foreground command remains available to human operators and CI.
The [functional contract](../functional-tests.md#docker-ui-tests), named scenarios
and container runner checks are unchanged.

## Independent UX sessions

1. The `ux` command dispatches the separate [UX playtesting runner](../ux-playtesting.md), for example `python3 scripts/codex/run.py --thread TASK_UUID --timeout 1800 ux -- check`.
2. It uses the same local Docker admission/cleanup lock and originating-task callback, but invokes no UI regression selection. Results remain in `akropia-ux-test/runs/` and are not Surefire reports or gameplay acceptance.
3. The caller records the selected model/reasoning and inner play budget when dispatching `play`. Outer completion is separate from the player's goals and evidence review.

## Pre-commit gate

For a commit requiring game tests, run the [local acceptance phases](../functional-tests.md#pre-commit-smoke)
in order: all model/JUnit tests, targeted UI for changed behavior, then smoke.
Documentation-only commits are exempt under the [local acceptance policy](../publishing.md#local-acceptance-policy);
run documentation consistency checks and strict MkDocs instead, without starting this runner.

Start the model phase, inspect its callback and complete passing reports, then
run the justified targeted selection with the Docker command above. For a
tooling-only change, run its tooling tests; no unrelated targeted UI is needed.
Finish with smoke:

```sh
python3 scripts/codex/run.py --thread TASK_UUID --timeout 600 verify -- --model
# After acceptance of model and any required targeted UI results:
python3 scripts/codex/run.py --thread TASK_UUID --timeout 480 verify -- --smoke
```

The model phase explicitly selects all `akropia-game` tests, including
`ConnectorTest`, and no UI tests. Smoke selects only the existing UI/support
checks and enforces a **420-second total acceptance budget**; it does not repeat
model tests.
Historical results keep their original limits and selections. The outer
480-second smoke watchdog allows startup, bounded cleanup and notification;
it does not extend acceptance. The model command's 600-second watchdog is a
separate execution failsafe, not part of the smoke allowance.

Record each returned directory and PID, continue independent work, then inspect
its callback's `result.json`, `command.log`, manifest and reports. Every required
phase needs complete passing reports for the source being committed. Reuse model
and targeted results while the tested source and selection stay unchanged.
A failed or incomplete phase blocks the commit. No phase starts a remote CI watcher.

## Complete local verification

Only when the user explicitly requests full regression or its repair, dispatch the [full-suite runner](../functional-tests.md#uplne-overeni-v-izolovanych-skupinach)
once; it owns both UI containers and aggregates their results:

```sh
python3 scripts/codex/run.py --thread TASK_UUID --timeout 16400 verify -- --workers 2 --timeout 5400
```

The outer deadline covers image preparation, one model phase, one concurrent UI
phase and cleanup. Optional `--timings PATH` forwards previous Surefire XML for
balancing. Record the returned supervisor PID and evidence directory. On callback,
`command.log` identifies `target/verification/run-*/summary.json`; inspect that
result, source manifest and reports before acceptance. SIGTERM lets the runner
stop/remove only its owned containers. The handoff recipient must use their own
originating chat UUID. A successful callback is not acceptance or publication.

## GitHub Actions

Only when the user requests CI work or verified publication, discover the runs
for the **full pushed commit SHA**, for example. Ordinary task completion does not
start CI watchers; see the [local acceptance policy](../publishing.md#local-acceptance-policy).

```sh
gh run list --repo jajir/microcol --commit FULL_COMMIT_SHA --event push \
  --json databaseId,workflowName,headSha,status,url
python3 scripts/codex/run.py --thread TASK_UUID --timeout 7200 ci RUN_ID \
  --commit FULL_COMMIT_SHA --repo jajir/microcol
```

Start one watcher for each required run: development delivery, Java dependency
compatibility and Pages. Bind each to its actual run ID and commit; do not watch
whatever happens to be latest. If a run is not registered yet, retry discovery
locally with a bounded wait, not a repeated model loop. The watcher validates
identity before and after `gh run watch --exit-status --interval 30` and retains
CI metadata. GitHub is still polled locally every 30 seconds, without model calls.

A watcher timeout or network error means verification is incomplete; it neither
cancels remote CI nor proves that CI itself failed. There is no automatic rerun.
On completion inspect jobs and artifacts, including intentional documentation-only
skips, and verify the published build/manifest and download link under the
[delivery contract](../development-builds.md#ci-filtering). Three successful watch
commands alone do not establish correct publication.

## Evidence, cancellation and delivery failures

Each run keeps `request.json`, `supervisor.json` (PID), `command.log`, `supervisor.log`, `result.json` and
`notification.json` in `~/Library/Logs/Akropia/completions/`. Notification status
is separate from command outcome. Cancel an owned supervisor with `kill -TERM PID`
using its recorded PID; cleanup and a cancellation callback then run. Do not kill
the worker model or arbitrary containers by name guessing.

The queue attempt is bounded to 30 seconds. If it fails, inspect
`notification.json` and the target task before manually delivering the saved
result with `codex queue --thread TASK_UUID --message ...`. Do not blindly retry:
an interrupted queue command may already have accepted the message. A successful
queue exit proves enqueueing, not that the model read the message or accepted work.

This is a local process, not a persistent service. Host shutdown, supervisor
SIGKILL, app closure and sleep are not guaranteed delivery cases. Preserve the
saved evidence and reconcile it on return. Do not add recurring model polling as
an implicit fallback or claim success when completion/delivery is unverified.

## Verification

Portable checks use temporary stub executables, never the real cloud account,
Docker containers or worker lock:

```sh
python3 -m unittest discover -s scripts/codex -p 'test_*.py'
```

## Timeout evidence (2026-10-27)

1. The runner writes structured `local-test` JSON lines
   to the existing `command.log`. Each record includes UTC time, runner PID,
   phase and event. Queue waiting, preparation, execution (build/tests) and
   cleanup are distinct. Docker steps record their command, deadline, elapsed
   time, return code and output; timeout records retain partial output.
   Existing container-log streaming is preserved. Recorded output excerpts are
   limited to 4,096 characters per stream.
2. A timed-out preparation or cleanup Docker command triggers read-only
   diagnostics: selected client path/context and host transport, load averages,
   Docker process state/CPU/RSS, client version, selected context and server
   version. Only a successful server-version probe permits one diagnostic repeat
   of the owned-container query. A successful probe does not retry tests,
   change the original outcome, restart Docker or remove additional containers.
3. Collection has an eight-second maximum, with at most two seconds per probe,
   also bounded by the remaining job budget. Existing 20-second recovery command
   limits and the 420-second smoke acceptance budget remain unchanged. Cleanup
   still runs when a job has exhausted its budget; additional diagnostic probes
   then have no time allowance. Probe failures are logged without replacing the
   original timeout. Whole environment/configuration dumps and unrelated process
   listings are excluded; URL credentials and URL query parameters are redacted.
4. Local `result.json` adds `command_started` and, for failed runs,
   `failure_phase`; a caught timeout also records
   `step_timeout_seconds`. Existing result statuses and the notification's
   evidence link format remain unchanged. A preparation timeout notification
   explicitly says the test command did not start; `execution` includes build
   preparation and does not prove that individual tests began.
