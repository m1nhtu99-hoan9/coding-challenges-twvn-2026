# Addendum: PR #1 gap tracing and durable sensors

<!-- Scrubbed public copy of the original saved coordinator addendum (pr1-gap-addendum.md), kept separate from the initial fixer and reviewer briefs. Not reconstructed; historical wording kept as given. No local paths appeared in the source. -->

Addendum from Thomas (via the coordinator). Applies on top of your current instructions, starting now.

Why: most findings exist because Grace did not have context that Thomas and the coordinator built up in chat, not in the repo. So every finding has two outputs: the fix, and the missing sensor that would have stopped it. Time is short (a few hours until the final coding-phase PR opens): patch fast, in priority order.

Context Grace likely lacked (rules agreed in chat; check which ones the repo states and which it doesn't):
1. Address extension: zero false auto-accepts matters more than exact-match count. When unsure, abstain (`:fallback`). The 42-case panel is the only gate, and it can't see order, case, Unicode-form or delimiter changes.
2. The judged `./run.sh` output is byte-identical (1M SHA-256 `320e51cf…`); extensions stay behind their own commands and deps aliases; the core never reads the clock.
3. Docstrings use the `clojure.core` register: lead with the return value or effect, name every arg as it appears in the arglist, give units, nil, laziness, effects and caller obligations.
4. Index docs name areas and link by topic; they never hold counts or lists that change fast.
5. Evidence labels are never upgraded (observed, reported, inferred).
6. Commit lineage: test-only RED that fails for its stated reason, then GREEN, docs separate, truthful provenance.
7. Configuration and data limits that the brief leaves open are stated in an ADR and the README, not left implicit.

For each finding (and for any thread where Thomas replies starting with `gap:`, which means he thinks Grace missed our view):
- Provenance: where did Grace's idea come from (commit, message, test, ADR or doc that led there)?
- Root cause: (a) context only in chat, not in the repo; (b) a test or sensor gap; (c) a plain bug.
- Sensor: the cheapest durable check that catches the whole class, not only the one input. Examples:
  - a metamorphic test: permuting address parts, changing case, NFC vs NFD, or changing the delimiter must never turn an abstention into `:auto`;
  - a docs check that rejects hard-coded counts in index docs;
  - a docstring check that each public fn's docstring names its arglist args;
  - an AGENTS.md line for a rule that lived only in chat.

FIXER (`cc4-pr1-fix`):
- Put sensor tests in the RED commit with the fix's regression; they must fail at RED.
- Add a new check as its own test or `bb` task. Don't edit existing aggregate tasks (`check:engine`, `check:docs` and the like) or hooks. Put the wiring edit you'd want in `fix-<n>.md` under "Gate wiring for Thomas".
- Rule-only gaps go in a separate `docs` commit (AGENTS.md or the ADR).
- Priority and timebox:
  1. Round 1, within about 60 minutes: the two blockers plus the metamorphic address sensor.
  2. Round 2: the capacity decoder limit as an ADR 0011 and README note, the docs nits plus the counts rule or check, and the docstring nits.
  3. The hold-demo minors only if time allows; otherwise document them as known limits.
- In `fix-<n>.md`, add a table: finding, provenance, root cause (a/b/c), sensor added or proposed.

REVIEWER (`cc4-pr1`):
- In each thread you answer, add two short lines: "Where this came from: …" with a link, and "Guard now: …" naming the sensor commit, or "none yet: proposed …".
- Check that each new sensor really catches the class: break the fix locally in your worktree and show the sensor goes red, then restore.
- In `round-<n>.md`, keep a running "Repo gaps" table (gap, evidence, sensor status) for Thomas. Every GitHub post still starts with `🤖 `.
