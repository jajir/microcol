# Codex, Claude Code and the local development worker

## Execution choice — 2026-10-18

| Choice | When to use it |
| --- | --- |
| Codex | Default for a request without an explicit alternative; preserve the user's selected model and reasoning. |
| Claude Code | When the user requests Claude for that task, using the existing Claude workflow and selected model. |
| Local model | When the user requests local execution, using the configured GPT-OSS worker and the limits below. |

For example, “implement R-NNNN” selects Codex; “use Claude for R-NNNN” selects
Claude Code; “use the local model for R-NNNN” selects the local worker. The choice
continues through that task and its follow-ups. A task-specific choice does not
change the default for later new requests. Only an explicit general policy change
does that. Do not switch to another option silently after a failure or install a
missing runtime as an implicit fallback.

Every choice retains the same requirements, required tests, caller review,
repair limits, [completion callbacks](completion-callbacks.md) and publication.
Choosing an executor does not request parallel agents or change its model or reasoning settings.

[Headroom](headroom.md) is separate from this choice: it is configured and verified
for the supported Codex CLI and Claude Code routes. Routing of the already open
Codex desktop task remains unverified. The local Ollama worker keeps its separate
provider. The host is the **16 GB Mac mini**; the page and log directory retain
`local-qwen` in their paths to preserve existing links and evidence.

When the local model is selected, ordinary jobs use **GPT-OSS 20B medium,
context 98304 and a 65536-token generation allowance**. After a diagnosed
failure the same job can move to high/64k within the original budgets.
Use the [completion runner](completion-callbacks.md) for long attempts.

## Cloud-token priority and medium-to-high policy — 2026-10-14

The following procedure applies when the user selects the local model.

1. [AGENTS.md](../../AGENTS.md#ai-execution-choice) owns the project priority: saving
   cloud tokens takes precedence over speed and unnecessary parallel cloud work.
   Apply it in the current task, not only future sessions. Use local workers for
   suitable bounded work; do trivial edits directly when delegation costs more.
   Additional cloud agents need a stated reason based on expected total-token
   savings or a concrete quality concern, not elapsed-time savings alone.
2. Reuse known context, send exact relevant code and acceptance criteria, and
   return concise diffs/results/failures rather than full logs. Avoid duplicate
   cloud implementation, repeated broad discovery and redundant reviews. Keep
   required checks and independent acceptance; local generation is not itself a
   measured saving once caller preparation/review/repair costs are included.
3. Start with the default medium/64k profile. Correct caller setup or unclear
   instructions first. Target simple code errors with a focused repair. If medium
   still cannot solve the task or exhausts generation, escalate with the command
   below before consuming the remaining repair/time allowance. No additional user
   approval is needed for this in-scope transition.
4. Escalation is a caller decision, not an unattended retry service. Preserve the
   same job, worktree, task scope and acceptance checks. The launcher allows only
   medium to high with all other profile fields unchanged, records the reason,
   checks the same installed digest and retains cumulative time/attempt counts.
   High repairs must keep selecting the high profile. No downgrade, unrelated
   profile change or new-directory budget reset is allowed.

```sh
# First attempt and ordinary medium repair:
python3 scripts/local-worker/worker.py run "$worker_job"
# After diagnosis, retaining the same job and remaining allowance:
python3 scripts/local-worker/worker.py run "$worker_job" --profile .codex/local-worker/gpt-oss-high-64k --escalate-reason "Medium exhausted generation without a final answer"
# A subsequent high repair omits --escalate-reason but retains --profile:
python3 scripts/local-worker/worker.py run "$worker_job" --profile .codex/local-worker/gpt-oss-high-64k
```

The reason above is an example; record the actual observed failure. A high
attempt counts as a repair, leaving at most one further repair if escalation
follows the first medium attempt. Required tests still decide acceptance.

## Default development workflow — 2026-10-11

For local work the user and main agent agree player goal, rules, edge cases, cancellation/failure
behavior, and observable acceptance criteria before implementation. Main agent
decomposes larger features into small complete tasks and prefers the configured
local worker for suitable implementation, behavior tests, bug fixes, repetitive refactoring, and
documentation/configuration edits within agreed interfaces. No extra user
approval per suitable task.

Main agent keeps architecture, unresolved game rules, scope, actual test
execution/evidence, review, integration and publication. Directly handle
trivial edits when delegation costs more; explain other skipped/degraded
delegations briefly.

Send compact English task contracts and relevant code only; do not include full
chat history or duplicate implementation in parallel. The worker edits its isolated
worktree and does not delegate, commit or push. One worker at a time; preserve
existing limits and unload before Maven.

### Focused handoffs — 2026-10-12

The [worker skill](../../.agents/skills/local-worker/SKILL.md) and
[task contract](../../.agents/skills/local-worker/references/worker-instructions.md#focused-handoff)
now require exact paths, relevant current code/call sites, explicit acceptance
checks and a clear unchanged scope. Prefer small assignments over broad repository
investigation; do not send unnecessary history or entire files by default.

For simple edits with known source, prefer text-only replacements with exact
match counts. The worker proposes the changes without shell editing; the caller
validates the complete batch against allowed paths and current text before
application, then reviews, formats and tests it. Missing matches or syntax errors
go back with a specific diagnosis and unchanged checks, within the remaining
budget. Direct editing remains available when the task needs it.

### Scope and acceptance

Use [the functional test contract](../functional-tests.md) and follow the
[failure and recovery loop](#failure-and-recovery-loop). Report actual attempts,
elapsed time and available usage. When the runtime is unavailable, report the
limitation and keep the selected execution choice.

### Operator commands

Ollama was started with `brew services start ollama` at the user's request on
2026-10-13; this also registers login autostart. This migration keeps the existing
service configuration. `brew services stop ollama` stops it;
`brew services run ollama` runs it without login registration. See the
[Homebrew manual](https://docs.brew.sh/Manpage#services-subcommand).

Inspect the installed worker using `ollama list`, `ollama show
akropia-gpt-oss:20b-96k-output64k`, `ollama --version` and `ollama ps`.
`ollama stop akropia-gpt-oss:20b-96k-output64k` unloads it before Maven while retaining the
server. The old Qwen weights/alias and the initial GPT-OSS 8k alias remain
installed for explicit comparison; do not select them automatically or load
multiple models concurrently.

## Selected direct CLI workflow

Use the installed Homebrew Codex CLI through the repository's small
[launcher](../../scripts/local-worker/worker.py). It replaces copied per-job scripts;
there is no background service, new MCP integration or persistent user Codex
configuration.

### Operating profile — bounded assignments

The existing
[Modelfile](../../.codex/local-worker/Modelfile) owns context/output values;
[profile.json](../../.codex/local-worker/profile.json) owns the remaining settings.
The launcher reads both, checks the installed alias, and snapshots their effective
values per attempt. Only the diagnosed medium-to-high transition described above
is allowed during a task; retries retain that task's original budget. Historical
jobs retain their original evidence and need their original frozen profile to resume.

| Setting | Current configured value |
| --- | --- |
| Runtime | Existing Ollama 0.40.2 and Codex CLI 0.142.3, local loopback only. |
| Model | `gpt-oss:20b`, alias `akropia-gpt-oss:20b-96k-output64k`; no cloud fallback. |
| Context / generation | `num_ctx 98304`, `num_predict 65536`; generation includes reasoning and final output. Input, tools and generated text share the context. |
| Reasoning | `medium`; installed GPT-OSS supports `low`, `medium`, `high`. This is a request setting, not a different set of weights. |
| Limits | 7200 seconds per attempt, 14400 cumulative seconds per task, at most two repairs across both reasoning levels. |
| Text-only mode | `features.shell_tool=false`, read-only sandbox; browser/computer/image generation, plugins, apps and delegation disabled. |
| Direct-edit mode | Command execution and workspace writes permitted in the isolated worktree, within the supplied scope. |
| Concurrency | One local worker; host-wide lock retained through caller verification. Unload before Maven/Docker. |

To change model or context/output limits deliberately, update these configuration
files and recreate the alias from the existing weights while holding the worker
lock. A reasoning-only change is passed per request and needs no alias rebuild:

```sh
ollama create akropia-gpt-oss:20b-96k-output64k -f .codex/local-worker/Modelfile
```

Changing the file alone does not update Ollama. The launcher rejects a mismatch
between the installed alias's context/output parameters and repository settings.
The model alias is configurable in the profile; model changes require an explicit
operator decision and verification. No launch installs or downloads a model.

The profiles use `akropia-` aliases.
Confirm the configured alias with `/api/show` before dispatch.
If it is missing, report that limitation. Do not select another alias or
model without an explicit decision.

### Time budget — 2026-10-14

1. The launcher derives the next attempt number and elapsed time from all prior
   `attempt-*/execution.json` records. Missing/nonconsecutive evidence, a changed
   profile other than a recorded medium-to-high transition, exhausted time or
   exhausted repairs stops dispatch. New jobs have limits of 7200/14400
   seconds; historical jobs preserve their original limits.
2. Each attempt gets `min(attempt_seconds, task_seconds - elapsed_seconds)`.
   Startup, failed execution, cancellation and cleanup count. For example, 14300
   seconds already used leaves 100 seconds, not a new two-hour attempt. Escalation
   does not renew time or the maximum two repairs.
3. On deadline, interruption or runtime identity failure, the launcher terminates
   its owned process group, escalates after five seconds if needed, unloads the
   model and records the result. Repeated discovery without progress can still
   justify cancellation before the deadline; the larger allowance is not a
   reason to repeat an unchanged failing investigation.
4. Caller preparation, review and tests remain outside the inference budget.
   A new directory is not permission to reset an unfinished logical task.

### Failure and recovery loop

**Required from 2026-10-12.** Previously the workflow allowed bounded repairs,
but did not require a diagnosed retry before main-agent completion. Recording a
failure without checking a feasible correction does not meet this contract.

1. **Inspect and classify.** After a failed command, incomplete/invalid result,
   timeout or caller acceptance failure, preserve the task, runtime identity,
   exact command/error, exit status, current diff and elapsed budget. Determine
   whether the cause is caller setup, a tool/script/code error, missing context,
   resource limits or a failed requirement. State unknown causes as unknown;
   a timeout alone does not establish that more time is the answer.
2. **Make a specific correction.** The caller fixes its own setup, such as a
   missing child `CODEX_HOME`, without installing a runtime or changing models.
   For a simple in-scope worker error, give the worker the relevant failing fragment,
   traceback/current diff and a focused repair task. Keep required behavior and
   checks unchanged. Do not dump the full previous conversation or repeat an
   unchanged failing prompt. Do not silently replace the worker's implementation.
3. **Rerun within the same budget.** Dispatch the corrected setup or repair with
   the same logical task ID, remaining cumulative runtime and repair count.
   The caller must attempt a feasible, safe repair while those limits permit it;
   no extra user approval is needed. A new directory is not a new allowance.
   If the runtime is unavailable, scope is unclear, retry would be unsafe, or
   budgets are exhausted, record that concrete reason rather than retrying
   indefinitely. Main-agent takeover must explain why another worker repair
   was not appropriate.
   For an eligible medium failure, follow the diagnosed high/64k transition above
   before exhausting the shared budget; keep the same job and verification contract.
4. **Verify the original failure and the result.** After unloading the local model, the
   caller reruns the failed command/check against the repaired state and then
   the assigned acceptance checks, including formatting for Java changes.
   A corrected variable name, successful CLI exit or passing syntax check alone
   does not establish a working feature. Preserve actual before/after results,
   intended test selection, counts and any remaining failures.
5. **Close the loop visibly.** The job's verification/acceptance record must say
   what failed, why, who corrected it, which retry/check ran, and whether recovery
   is verified, partial or unresolved. Record skipped-retry/takeover reasons and
   reusable prevention in its existing owning instructions or tool. Summarize
   relevant measured outcomes here; do not present caller-completed work as an
   independently successful worker task.

This is enforced by the main agent's dispatch and acceptance procedure through
`AGENTS.md`, the worker skill and task/result contract. It is **not** an unattended
retry service or a guarantee of model correctness. The evidence and explicit
dispositions make compliance reviewable; they do not replace actual verification.

### Prepare, invoke, verify

For agent-driven attempts, dispatch the existing launcher through the
[completion runner](completion-callbacks.md#worker). It reports completion to the
originating task without repeated cloud-model status checks. The steps below,
including actual acceptance and lock release, remain mandatory.

1. Prepare a detached worktree at the agreed `main` revision. For a historical
   replay, use its recorded historical main revision and explicitly copy the
   original acceptance inputs. Never give the worker the main checkout.
2. Create a unique job directory in
   `$PRE_R0389_LOGS/local-qwen/jobs/<task-id>/` containing `task.md`,
   `worker-role.md` and `job.json`. Copy the current role from the skill; a
   historical replay records use of its original role explicitly. Supply the
   applicable rules, exact source/APIs, unchanged acceptance checks and caller
   formatting/test ownership in the task. Verify APIs against the checkout before
   passing them; source-anchor validation cannot establish Java type correctness.
3. Declare every allowed source path and exact anchor as below. Paths are
   relative to the worktree; escaping paths, symlinks, missing sources, duplicate
   IDs and incorrect counts fail preflight. For new files, prepare an explicit
   skeleton first. Record copied/uncommitted inputs; the launcher captures the
   Git diff/status and allowed file hashes at dispatch.
4. Run the launcher. It creates the child-specific Codex home, claims the existing
   host-wide lock, validates the alias and records the prompt, role, command,
   effective profile, runtime identity samples and process outcome. An existing
   lock owned by another job or an active invocation prevents dispatch. Do not
   remove another caller's lock. A crash leaving incomplete evidence or a running
   marker requires diagnosis before retrying.
5. Review the returned code. For text-only output, run the separate `apply`
   action; it accepts the complete expected set of IDs, decodes JSON normally,
   checks original file hashes and validates every exact match before writing.
   One outer `json` Markdown fence may be removed and recorded in
   `application.json`; surrounding prose or multiple blocks remain invalid.
   Unknown, duplicate, missing or unchanged replacements fail. Original-prompt
   replays may return the historical full `file`/`old`/`new`/`expected_matches`
   objects only when they identify the same declared anchors exactly.
6. **Inspect the application exit status before formatting or tests.** Formatting
   is not evidence that a rejected patch applied. Use the shared formatter on
   changed Java files, review the diff and run the assigned acceptance after model
   unload. A nonempty response and exit zero do not establish acceptance.
7. For a repair, retain the job directory/history, update only the focused task
   and caller-owned anchors to the current reviewed source, and rerun within the
   remaining budget. Preserve correct fragments; do not ask for the whole file
   again when one fragment is wrong. Explain caller corrections and failure causes.
8. Integrate accepted changes only after checking current main state, then
   release this job's lock. The caller owns commit, push and publication. Replays
   retain their candidate only in the isolated tree; they do not rewrite gameplay.

Example `job.json` (replace the illustrative path, full revision and source):

```json
{
  "worktree": "/absolute/path/to/detached/worktree",
  "baseline": "full-git-commit-id",
  "mode": "text-only",
  "allowed_files": ["path/to/Example.java"],
  "anchors": [{
    "id": "method",
    "file": "path/to/Example.java",
    "old": "exact original source",
    "expected_matches": 1
  }]
}
```

The prompt supplies the source/context and requests only
`{"replacements":[{"id":"method","new":"replacement source"}]}`. It need not
repeat the original text, path or match count in its answer. Direct-edit jobs
select `"mode":"edit"`; anchors may be empty, while `allowed_files` and caller
review still define scope. The workspace sandbox is broader than that allowlist;
review the entire diff before accepting direct edits.

From the main checkout, after assigning the absolute `worker_job` path:

```sh
python3 scripts/local-worker/worker.py run "$worker_job"
# Review the candidate, then apply the explicitly selected attempt:
python3 scripts/local-worker/worker.py apply "$worker_job" --attempt 0
# Only after successful application: formatter, diff review, caller acceptance.
# After verification/integration (or documented rejection):
python3 scripts/local-worker/worker.py release "$worker_job"
```

These are separate operator steps, not an unconditional shell sequence. If an
application fails, stop the dependent steps and diagnose it. The launcher does
not run acceptance tests, auto-accept code, schedule retries, commit or publish.
Its output metadata says verification is pending caller work.

Portable launcher checks run without inference or the host lock:

```sh
python3 -m unittest discover -s scripts/local-worker -p 'test_*.py'
```

The documentation CI runs these tests alongside the existing documentation checks.
Actual coding acceptance requires the local model and the assigned Java checks.
