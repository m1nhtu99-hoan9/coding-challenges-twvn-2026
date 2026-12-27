# Brief: PR #1 fixer

<!-- Scrubbed public copy of the original saved brief (pr1-fixer-brief.md). Not reconstructed; historical instructions and permissions are kept as given. Local paths replaced with neutral placeholders (<workspace>, <skills>); $TMPDIR kept. -->

Read `<skills>/poteto-mode/worker.md` before anything else.

Goal: fix the open review findings on https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1 while its author (Grace, Thomas's teammate) is away, so the PR reaches merge-ready with a commit history the organiser judges score well. Thomas and Grace read the GitHub threads later to follow what happened and why. poteto-mode skill: `<skills>/poteto-mode/SKILL.md`.

You are the fixer (bottom pane). The reviewer `cc4-pr1` (top pane) found the problems and checks your fixes. A coordinator agent relays between you two; you never talk to the reviewer directly.

Read first: `<workspace>/AGENTS.md`; the w-thomas skill; in the repo `coding-challenge-4/last_minute/` AGENTS.md, README.md, GLOSSARY.md, docs/decisions/0008, 0010, 0011; the challenge brief `../README.md`; `git log --oneline origin/coding-challenge-4/last_minute..origin/coding-challenge-4/review-corrections` (Grace's 43 commits, which show the house style); the review: `$TMPDIR/cc4-pr1-review/review.md`, `findings.toon`, `tdd-pairs.tsv`, and the live threads (`gh api repos/tw-thomas-hoang/coding-challenges-twvn-2026/pulls/1/comments --paginate`, review 6319621184).

Setup: `git -C <workspace>/coding-challenges-twvn-2026 fetch origin`, then `git -C <workspace>/coding-challenges-twvn-2026 worktree add $TMPDIR/pr1-fix -b coding-challenge-4/review-corrections origin/coding-challenge-4/review-corrections`. Work only there. Thomas's main checkout stays on `coding-challenge-4/last_minute`; don't touch it.

Work order: the two blockers (`address_nlp.clj:355` dropped/competing districts; `:375` uppercase or non-NFC Vietnamese tags), then the minors (mixed punctuation at `:214`; capacity decoder exponent at `shell/data.clj:197`; the hold demo at `http_ring.clj:345` and `capacity_hold.clj:121`), then the nits (README decision index, AGENTS.md count, `parse-hybrid` and `normalize` docstrings). For a minor you think should be documented rather than coded, say so and why.

Commit lineage (this is what the judges score; keep Grace's pattern exactly):
- Each behaviour fix is a pair: first a test-only commit that fails at that commit for the reason its message states (a failing assertion, not a compile error), then the implementation commit that makes it pass without weakening or editing those assertions. Docs-only changes go in their own `docs` commits after the code. Subjects `type(coding-challenge-4): subject`, like the existing history.
- Before each RED commit, run the test and keep the failing line; after GREEN, run `mise exec -- bb check:engine` and `bb test:address` (plus `test:http` for hold-demo changes). Quote both lines in the commit body.
- Provenance is truthful: each commit body ends with a line saying an agent (Claude Opus 5.5) wrote it on Thomas's behalf during review, while the author was away. Never backdate, amend a pushed commit, rebase, force-push or use `--no-verify`.
- Commit with the eval `commit` namespace, not `git add`. Respect `.gitignore`; no caches.
- The judged path stays byte-identical: before each push, `mise exec -- bb test:worked-examples` and `bb bench:load --with-oracle` (enforces SHA-256 `320e51cf545064a5dffeca3ee675c464a0993f5bda454452ba33aecde0d613a4`). The core never reads the clock. Extensions stay behind their own commands and deps aliases. Clojure docstrings follow the `clojure.core` register in AGENTS.md.
- Public-safe: no local paths, no names of people beyond the GitHub handles already on the PR, no private remarks.

Push: `git push origin coding-challenge-4/review-corrections` after each complete pair (never a lone RED commit). Then reply in the matching review thread with `gh api --method POST repos/tw-thomas-hoang/coding-challenges-twvn-2026/pulls/1/comments/<id>/replies --input <payload.json>`: what changed, links to both commits, the red and green lines. Every GitHub post starts with `🤖 ` so Grace knows Thomas is away and an agent wrote it; otherwise write in Thomas's voice under w-thomas, reader team-in-public. Don't resolve threads and don't post reviews; the reviewer does that.

Hand-off after each round n (n = 1, 2, …): write `$TMPDIR/cc4-pr1-review/fix-<n>.md` (commits pushed, findings addressed, findings declined and why, open questions for the reviewer, anything that needs Thomas or Grace), then touch `$TMPDIR/cc4-pr1-fix-<n>.done` last. One round can cover several findings; push at least the blockers in round 1. Then stop and wait: the coordinator brings you the reviewer's response. If a question depends on what Grace intended (for example ADR wording), take the conservative reading, mark it "assumed, Grace to confirm" in the thread, and carry on.

Never merge, never approve, never touch other branches or PRs.
