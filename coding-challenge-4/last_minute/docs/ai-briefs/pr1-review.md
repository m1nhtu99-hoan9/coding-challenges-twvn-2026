# Brief: PR #1 read-only code review

<!-- Scrubbed public copy of the original saved brief (pr1-review-brief.md). Not reconstructed; historical instructions and checks are kept as given. Local paths replaced with neutral placeholders (<workspace>, <skills>); $TMPDIR kept. -->

Code review for Thomas: https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1 ("Challenge #4: review frozen last_minute candidate"), author gracephan-vn (his teammate). Base `coding-challenge-4/last_minute` at 2114ffa; head `coding-challenge-4/review-corrections` at 931d878; 43 commits, +1264 −212, merge base is the current base tip, no conflicts.

What Thomas wants, three questions, each answered with evidence:
1. **Can it be accepted, and does it fit his lineage?** Same conventions, same evidence discipline, same commit shape as the history already on the base branch.
2. **Is it correct and well behaved?** Every claimed fix fixes a real bug, nothing regresses, the judged path is unchanged.
3. **Does the TDD claim pass?** The PR says the branch "preserves all 13 test-only RED / implementation GREEN pairs", final pair a106a6c → 8980c3d. The season's TDD bonus is judged from commit history, so this claim must hold under a rerun, not by reading.

Read first: `<workspace>/AGENTS.md` (workspace rules), the w-thomas skill, then in the repo `coding-challenge-4/last_minute/` AGENTS.md, README.md, GLOSSARY.md, docs/decisions/0008 (supersession rule), the challenge brief `../README.md`, and `git log --oneline` of the base branch so you know the lineage. Then the PR body, every commit message and the diff. Use the interrogate skill's rule (`<skills>/interrogate/SKILL.md`): a finding survives only with a run that proves it.

Rules:
- READ-ONLY on Thomas's working tree and on the PR. Work in a detached worktree: `git -C <workspace>/coding-challenges-twvn-2026 worktree add --detach $TMPDIR/pr1-wt 931d878` (plus extra detached worktrees for older commits as needed). Remove them when done. No push, no commits on any branch, no `gh pr review`, no comments posted. Posting anything needs Thomas's explicit approval of destination and content; you produce drafts.
- Never print secrets or account details.

Checks:
A. TDD pairs. List every test-then-fix pair in the 43 commits. For each pair: (a) the test commit touches only test files (or test data), the fix commit does not weaken or delete those assertions; (b) at the test commit the named test FAILS for the reason the message claims (not a compile error from a missing namespace unless that is the claim); (c) at the fix commit it PASSES; (d) the other tests at the fix commit still pass. Record the exact commands and the failing/passing output line. Count the pairs yourself and compare with the claimed 13; name any test or fix commit with no partner.
B. Behaviour at the head: `mise exec -- bb check:engine`, `bb test:worked-examples`, `bb test:checks`, `bb bench:load --with-oracle` (it now enforces SHA-256 320e51cf545064a5dffeca3ee675c464a0993f5bda454452ba33aecde0d613a4 and oracle parity), `bb test:http`, `bb test:routing` and `bb test:address` where their prerequisites exist, `bb check:docs`, `bb check:public-safe-generic`. Record exit codes and the key lines.
C. Correctness of each fix: for exact arithmetic, overflow bounds, decimal capacity flooring, Unicode spacing, prefix dots, numeric-token classification and the address-conflict abstentions, check the change against the challenge brief's rules and the supplied data, not against the test the PR wrote. Probe the boundaries the tests may have missed (for example values just past each new bound, NFC vs NFD input, a capacity like 0.999 kg). A probe that shows a wrong result is a finding; one that passes is evidence.
D. Lineage fit: commit message shape (`type(coding-challenge-4): ...`), the Clojure docstring register in AGENTS.md (returns/does first, args as in the arglist, units, nil, side effects; comments explain why), the clock-free core and data-folder rules, evidence labels never upgraded, ADR 0010 and 0011 follow ADR 0008's supersession rule (the old ADR marked, its text kept), docs roles (README orients, extension pages describe built behaviour, experiments hold evidence), w-thomas reader team-in-public on changed prose (`w-thomas-score` as a prompt, not a target), no mention of the old prototype folder, public safety. Also proportion: past judges deducted for complexity out of proportion to the brief; say whether any change is over-built.
E. Claims in the PR body (53 tests / 486 assertions, 10.74 s, 33 and 39 address matches, judged CLI byte-identical to 90c5d8d): verify each or mark it unverified.

Deliverables in `$TMPDIR/cc4-pr1-review/`:
- `review.md`: a draft GitHub review in Thomas's voice (w-thomas, reader team-in-public, PR reply register): the verdict first (approve, approve with nits, or request changes) and why, then blocking findings, then non-blocking ones, each with file:line, the command and output that proves it, and a concrete suggested change. Warm and direct; name what is good too.
- `findings.toon`: one row per finding (severity blocker|major|minor|nit, area A–E, file, line, claim, evidence command, observed output, suggested change).
- `tdd-pairs.tsv`: test commit, fix commit, test name, red command and line, green command and line, verdict.
- Then write `$TMPDIR/cc4-pr1-review.done` as the very last step.
Report a five-line summary in chat and stop.
