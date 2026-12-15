# Headroom for Codex and Claude Code

The user chose on **2026-10-18**
to use Headroom by default on the development Mac mini. This is a host setup,
not a dependency of the game, Docker tests or GitHub Actions. Required tests,
review, repair budgets and [completion callbacks](completion-callbacks.md) stay
in place.

The [execution-choice policy](local-qwen.md#execution-choice-2026-10-18) selects
Codex by default, or Claude/the local model when requested. Headroom routing
does not choose the executor or authorize switching between these options.

## Configured scope

1. Headroom **0.41.0**, installed with the `proxy,code` extras in
   `~/.local/share/$HEADROOM_PROFILE/headroom/venv`, serves only `127.0.0.1:8787`.
   `~/.local/bin/headroom` points into that environment. Its native persistent
   service profile is `$HEADROOM_PROFILE`; macOS launchd starts it at login and
   restarts it after exit. The profile was installed on 2026-10-18 under the
   former product name, before R-0389; that rename
   did not reinstall, rename or migrate it. Set `HEADROOM_PROFILE` to the
   installed profile name listed under `~/.headroom/deploy/`. Reinstalling the
   service under `akropia` is a separate host change. No Docker service, cloud
   proxy or shell-wide API override was added.
2. `~/.codex/config.toml` has this **root-level** setting:

   ```toml
   openai_base_url = "http://127.0.0.1:8787/v1"
   ```

   The built-in `openai` provider, existing model/reasoning preferences and login
   remain unchanged. We deliberately do not use Headroom's Codex provider
   installer, which changes provider identity and retags existing threads.
   This user setting applies to supported clients that load this Codex home;
   a separate `CODEX_HOME`, explicit provider/URL override or remote host can
   bypass it. Already running desktop tasks are not proven to reload it.
3. The native installer adds the following entries to the existing
   `~/.claude/settings.json` environment, preserving other settings:

   ```json
   {
     "ANTHROPIC_BASE_URL": "http://127.0.0.1:8787",
     "ENABLE_TOOL_SEARCH": "true"
   }
   ```

   Tool search preserves Claude Code's deferred tool schemas with a custom
   endpoint. Existing claude.ai subscription login and per-task model/effort
   selection remain intact; no API key or credential helper was introduced.
   Claude web/desktop, connected review services and unrelated SDK callers
   are outside this verified scope.
4. The configured local Ollama worker keeps its own provider and URL. Do not
   route local inference through Headroom merely because cloud clients use it.
   This setup does not change who implements a task or which reviewer it needs.

The provider settings follow the official
[Codex configuration reference](https://developers.openai.com/codex/config-reference)
and [Claude Code gateway authentication](https://code.claude.com/docs/en/llm-gateway).
The service uses [Headroom's persistent installer](https://docs.headroomlabs.ai/docs/persistent-installs).

## Service settings and operation

The pinned Python installation uses **cache mode**, CPU/ONNX compression and the
already downloaded tokenizer/model caches. Shared memory, output shaping,
traffic-learning service, telemetry uploads, OpenTelemetry export and full-message
logging are disabled. No Headroom hooks, MCP server or instruction-learning
workflow was installed. Built-in compression/cache feedback counters may still
operate locally; this is not a claim that every adaptive mechanism is disabled.

The applied native installation command was:

```sh
headroom install apply --preset persistent-service --runtime python \
  --scope provider --providers manual --target claude --profile "$HEADROOM_PROFILE" \
  --port 8787 --mode cache --backend anthropic --no-telemetry --no-rate-limit \
  --env HEADROOM_OUTPUT_SHAPER=0 --env HEADROOM_MEMORY_ENABLED=0 \
  --env HEADROOM_BEACON=off --env DO_NOT_TRACK=1 \
  --env HF_HOME="$HOME/.local/share/$HEADROOM_PROFILE/headroom/huggingface-cache" \
  --env TIKTOKEN_CACHE_DIR="$HOME/.local/share/$HEADROOM_PROFILE/headroom/tiktoken-cache"
```

This command configures Claude; the native Codex setting above is managed
separately. The installation manifest is
`~/.headroom/deploy/$HEADROOM_PROFILE/manifest.json`, with a generated launcher in that
directory and `~/Library/LaunchAgents/com.headroom.$HEADROOM_PROFILE.plist`.
Do not copy credentials into project configuration or commit host backups.

```sh
headroom install status --profile "$HEADROOM_PROFILE"
headroom install restart --profile "$HEADROOM_PROFILE"
curl --fail --silent http://127.0.0.1:8787/health
```

Restart only when client requests are idle. Recovery restores the service; it
does not safely replay an interrupted edit or prove a task completed. Diagnose
the saved client/service error and inspect the working tree before continuing.
Keep raw files, diffs, test XML and logs as the acceptance source. When omitted
context matters, reread the relevant source or use the direct path below;
compression is not proof that all original information reached the model.

### Direct bypass and rollback

For one Codex CLI session using the current ChatGPT login:

```sh
codex -c 'openai_base_url="https://chatgpt.com/backend-api/codex"'
```

For one Claude Code session using the current subscription login:

```sh
claude --settings '{"env":{"ANTHROPIC_BASE_URL":"https://api.anthropic.com"}}'
```

These explicit URLs were checked with the installed clients. They are not a
silent fallback or permission to repeat a command that may already have edited
files. Existing model/effort choices still apply.

To disable persistently, first remove **only** the root `openai_base_url` entry
that points to this proxy from `~/.codex/config.toml`. Then use
`headroom install stop --profile "$HEADROOM_PROFILE"` to stop the service and restore its
managed Claude settings; `headroom install remove --profile "$HEADROOM_PROFILE"` removes
the service installation. Confirm settings before opening new client sessions.
The installer does not own our native Codex entry and cannot remove it for us.
Do not overwrite newer settings with a whole old backup. A later service start
reapplies the managed Claude routing; re-enabling Codex remains a separate edit.
