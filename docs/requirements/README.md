# Small requirement analyses

Discuss the problem, expected behavior and proposed solution before changing
code. Create a requirement file only when the user explicitly agrees to one.
Ordinary work needs no new file. Implementation requires explicit confirmation
of the agreed scope, even when the desired behavior is already clear.

## Naming and scope

1. Give each requirement one observable outcome and a descriptive title.
   Use the [backlog](backlog.md) to select work with the user. IDs do not set priority.
2. Allocate the next number after the highest ID recorded in the backlog on
   `main`. Check active and deferred files and concurrent allocations. Update
   the counter and add the row in the same commit. Use at least four digits.
   Never reuse a number or fill gaps, including R-0041–R-0049.
3. Preserve existing [work area and package IDs](areas.md), [rule IDs](../game-rules.md),
   [use cases](../use-cases.md) and test IDs. Link to shared decisions.
   Keep the acceptance criteria for this particular change in its four chapters.

## File locations

| State | Location and action |
| --- | --- |
| Active | Keep `R-NNNN.md` beside this page and link it from the backlog. |
| Deferred | Move the file to [deferred](deferred/README.md) with its ID unchanged. Update the backlog and all relative links on each move. |
| Done or canceled | Record the outcome and ID in the commit. Remove the file and row together with references to them. Git retains the earlier versions. |

Before removing a file, move lasting decisions to their topic, record durable
coverage in [use cases](../use-cases.md) and replace dependencies with links to
current rules or remaining work. Preserve unfinished scope explicitly. A
cancellation provides no evidence of delivery. Keep execution logs in runner
reports. To find closed work, use `git log --all -- 'docs/requirements/*R-NNNN.md'`
with the actual ID, then inspect the relevant revision.

## Status and transitions

Use exactly one value in the `Status` field. The first four states have files.
The last two are terminal outcomes recorded when closing the requirement.

| Status | Meaning |
| --- | --- |
| `new` | Captured, awaiting selection. |
| `waiting for refinement` | Selected with the user, still being clarified. |
| `ready for development` | The readiness checks below pass. Keep this state during implementation, returning to refinement if decisions change. |
| `deferred` | Explicitly postponed. On resumption check current rules and return to `new` or, if selected, `waiting for refinement`. |
| `done` | Implemented and accepted under the [local acceptance policy](../publishing.md#local-acceptance-policy). Publication requires separate evidence. |
| `canceled` | Explicitly withdrawn. A difficult or failed attempt alone never cancels work. |

Reopening closed scope requires an explicit decision. If a new analysis is
agreed, allocate a new ID and mention the prior ID where relevant.

## Work through requirements one at a time

Select one active [work area](areas.md) and reuse its agreed shared decisions.
Record one primary area and specific cross-area dependencies; an area is not a
code layer or a replacement for UC acceptance. Full design of every area is not
required before a small delivery.

1. **Capture:** write the need, intended outcome and known scope using the template.
   Link the requirement from the relevant [backlog](backlog.md).
   At `new`, chapter 3 may say that technical preparation awaits selection.
2. **Refine when selected:** read the relevant requirements, rules, code, callers,
   tests and [package responsibilities](../architecture.md). Distinguish observed
   behavior, proposed behavior and agreed decisions. Date observations and name
   the inspected revision; source inspection is not a successful player test.
3. **Resolve ownership and questions:** identify what this R alone delivers and
   what it reuses from another requirement. Reference existing decisions instead
   of reopening them. [Incorporate each answer](#incorporate-answers) into all
   affected active requirements and remove the resolved question, without claiming
   their whole scope done.
4. **Check readiness:** chapters 1 and 2 name the actor/need, boundaries and
   observable examples (initial state → action/event → exact result), including
   relevant cancellation, rejection, boundaries and persistence. Chapter 3 has a
   concise feasible design, affected owners and named checks. Dependencies are
   available and chapter 4 has no blocking question; nonblocking ones explain
   why they can wait. Unknown numeric rules are not implementation choices.
5. **Implement within authorization:** use the existing
   [worker workflow](../ai/local-qwen.md#default-development-workflow-2026-10-11) for detailed assignments.
   Use Codex by default or the user's explicitly selected Claude/local option
   under the [execution-choice policy](../ai/local-qwen.md#execution-choice-2026-10-18);
   requirements, review and actual acceptance remain caller-owned. Keep worker
   limits and run history out of the requirement. Follow the [functional test contract](../functional-tests.md).
6. **Complete and deliver:** apply the [closure rules](#file-locations) and
   link the relevant use cases and verified delivery when available. Keep test
   runs in automatic reports and summarize the results in the final response.
   Follow the [worker recovery process](../ai/local-qwen.md) for worker failures.
   Check the whole selected outcome, not just the latest successful subtask.
   Select the next requirement explicitly; IDs are not an implementation queue.

## Incorporate answers

1. Put each accepted decision in its [rule topic](../game-rules.md) or
   corresponding documentation. Preserve its date and provisional status where relevant.
2. Update the behavior and design of every affected active requirement. Remove
   answered questions and their retired Q references from the rules and active
   files. For partial answers keep only the missing information.
3. Chapter 4 contains unanswered questions or “1. None.” Keep later balance
   review with the provisional rule. Do not reuse retired question IDs.
   An answer alone changes neither readiness nor implementation authorization.

## Copyable template

Keep exactly these four chapters and numbered items, with explicit sequential
numbers restarting in each list. Refer to an item by requirement, chapter and
number. Preserve unanswered question numbers; remove answered items under the
[answer workflow](#incorporate-answers) and append new questions. Remove irrelevant
prompts, or write “Not applicable” with a reason. At capture, mark unknowns rather
than inventing rules; before readiness, replace test placeholders with named checks.

Chapter 2 describes **what happens**, chapter 3 describes **how to implement it**.
For example, “cancel leaves cargo unchanged” belongs in chapter 2; the owning
transaction method belongs in chapter 3. File paths, class names, algorithms and
worker instructions are not gameplay acceptance. A necessary technical constraint
for an infrastructure requirement may be part of its observable operator contract.

```markdown
# R-NNNN — Short outcome title

1. Status: new
2. Updated: YYYY-MM-DD
3. Related: linked Z/P/rule/UC IDs and applicable UC category/variants; no gameplay UC if inapplicable
4. Dependencies: specific existing capabilities or linked R outcomes; none if independent
5. Primary area: one A01–A10 link from areas.md
6. Related areas: specific cross-area dependencies; none if independent
7. Origin: request or specification and any relevant earlier ID

## 1. Summary

1. Need and outcome: who needs what, and why.
2. Current situation: concise observed facts, with dated source/revision or evidence link.
3. Scope: the one outcome owned here, exclusions and links to related owners.

## 2. Behavior

1. Actor and starting situation: prerequisites, discovery and trigger in ordinary play
   (or the developer/operator workflow for technical work).
2. Main scenario: initial state → action/event → exact observable result and feedback.
3. Alternative/rejection: cancellation, invalid input or changed state → outcome
   and what remains unchanged; explain if an automatic event cannot be canceled.
4. Boundaries and continuity: concrete edge values and save/load expectations
   where relevant. Distinguish agreed rules from proposals and link shared decisions.

## 3. Implementation steps

1. Concise technical approach: owning components, existing operations to reuse,
   affected callers/data/fixtures; leave detailed assignments in the linked handoff.
2. Small ordered steps and specific dependencies. At `new`, this may remain
   “Not prepared; refine after selection for development.”
3. Verification plan: map chapter 2 examples to named existing/proposed TC scenarios
   and model checks, or appropriate documentation/build checks for technical work.
4. Current result: not implemented. After work, replace with a short accurate
   summary and links to coverage and verified delivery when available.

## 4. Open questions

1. Question: ...
   Blocking: yes/no; identify the affected outcome or explain why it can wait.
   Missing information: the specific unanswered part; link already accepted rules
   without repeating resolved questions here.

Write “1. None.” if there are no questions. Incorporate answers in chapters 1–3
and the authoritative rule topic, then remove the answered question.
```

## Refinement task wording

> Refine the selected `docs/requirements/R-NNNN.md` under the current workflow.
> Set `waiting for refinement` for the selected requirement. Reuse agreed area
> and rule decisions; read the relevant documentation, code and tests. Clarify
> one owned outcome and observable acceptance in chapters 1 and 2, with a concise
> technical approach and named checks in chapter 3. Resolve existing answers
> before asking about remaining blockers. If all readiness checks pass, set
> `ready for development`; otherwise retain `waiting for refinement` and explain
> the blocker. Update this analysis without implementing the feature.

This wording does not create chats, scheduled work or implementation assignments.
