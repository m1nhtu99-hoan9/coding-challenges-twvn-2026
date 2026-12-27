# Brief: Address proposer and verifier experiment

<!-- Scrubbed public copy of the original saved brief (address-proposer-brief.md). Not reconstructed; historical instructions are kept as given. Local paths replaced with neutral placeholders (<skills>); $TMPDIR kept. -->

Read `<skills>/poteto-mode/worker.md` before anything else.

New task from Thomas (PR 1 is approved; don't add commits to it). Work on a new branch `coding-challenge-4/address-proposer` created from `7050237`, in a fresh worktree. Push the branch; don't open a PR or merge. Write your plain-words explanation (items 1 and 2 below) to `$TMPDIR/cc4-addr/design.md` and also show it in your pane before coding, then continue. When finished, write `$TMPDIR/cc4-addr/report.md` and touch `$TMPDIR/cc4-addr.done` last.

Goal: stop chasing address punctuation cases one by one. Redesign the optional address extension so that a proposer (rules, the Python NLP library, or a small language model) suggests a province, district and ward, and a Clojure verifier decides "sure" versus "not sure" against the official mapping. The judged `./run.sh` path and its 1M SHA-256 `320e51cf…` must not change, and everything stays behind the extension's own commands and deps aliases. Time is short: the final coding-phase PR opens in a few hours, so timebox each step and tell me where you stopped.

Before any code, explain to me in plain words:
1. The tests you will write first, as rules that must hold for any rewrite of an address, not as example lists. Example rule: changing punctuation (`;`, `(`, `-` or a missing comma), case, Unicode form, part order or abbreviation must never turn "not sure" into "sure"; and nothing reaches "sure" unless the mapping confirms it.
2. Where the Clojure–Python boundary sits after the redesign: what crosses it (a malli schema for the request and the response), what each side owns, and how the same contract test would accept a small-model proposer later.

Start from raw material, not the 42-case panel: every distinct address in the public data, the official mapping and `data/ext`, a logged run of what Clojure sends to Python and what comes back, and every input where the rules-only and hybrid readers disagree.

Methods: `test.check` generators and shrinking for the rules; one contract test at the bridge; differential runs of the current proposers against a prototype small-model proposer (local ollama with JSON-constrained output). Measure wrong confident answers (must stay 0), recall, "not sure" rate, and time per call, each with its sample size.

Prototype any choice an experiment can settle, then recommend an option based on what you observed. Examples: whether a small model beats rules plus the NLP library on recall at zero wrong confident answers; whether normalisation belongs before or after the bridge; whether the generators find failures the current tests miss. Leave choices no experiment can settle to me: whether a language-model dependency is acceptable in the submission (size, offline use, pinning through mise), how much recall to trade for zero wrong confident answers, and whether to ship the model or only document it as a proposal.

The result is right only if:
- a held-out labelled set, built by a script from the official mapping and not used for tuning, shows 0 wrong confident answers;
- every property-test failure comes with its shrunk counterexample;
- the existing gates pass: `check:engine`, `test:address`, `ext:address-eval`, `test:worked-examples`, and `bench:load --with-oracle`.
Commit test-first in RED/GREEN pairs with the agent-provenance line; don't merge. Every GitHub post, if any, starts with `🤖`.
