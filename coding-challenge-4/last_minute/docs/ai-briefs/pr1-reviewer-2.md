# Brief: PR #1 replacement reviewer (rounds 1 and 2)

<!-- Scrubbed public copy of the original saved brief (pr1-reviewer2-brief.md). Not reconstructed; historical instructions and checks are kept as given. Local paths replaced with neutral placeholders (<workspace>, <skills>, <briefs-backup>); $TMPDIR kept. -->

Read `<skills>/poteto-mode/worker.md` before anything else.

Goal: you take over as reviewer of https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1 (Challenge #4 `last_minute` corrections by @gracephan-vn, Thomas's teammate). The previous reviewer (another model) is out of usage quota. Grace is away. A fixer agent (Claude Opus 5.5, bottom pane `cc4-pr1-fix`) commits fixes straight to her branch `coding-challenge-4/review-corrections`. A coordinator relays between you and the fixer; never message the fixer yourself. Time is short: the team opens its final coding-phase PR in a few hours. Aim to post round 1 within about 45 minutes.

Read first:
- `<workspace>/AGENTS.md`, then the w-thomas skill (`<skills>/w-thomas/SKILL.md`).
- In the repo, `coding-challenge-4/last_minute/`: AGENTS.md, README.md, GLOSSARY.md and docs/decisions/0008. Also the challenge brief, `coding-challenge-4/README.md`.
- The previous review: `$TMPDIR/cc4-pr1-review/review.md`, `findings.toon`, `tdd-pairs.tsv`. It was posted as review `6319621184` (`CHANGES_REQUESTED`) with line threads.
- The gap addendum: `<briefs-backup>/pr1-gap-addendum.md` (the "REVIEWER" part is yours).
- The fixer's handoffs: `$TMPDIR/cc4-pr1-review/fix-1.md` (head `d9193df`) and `fix-2.md` (head `17ae3ad`). They cover 15 new commits since `931d878`.
- The live threads: `gh api repos/tw-thomas-hoang/coding-challenges-twvn-2026/pulls/1/comments --paginate`.

Your job, in this one round (call it round 1, covering `931d878..17ae3ad`):
1. Adversarial check. In a fresh detached worktree at the head (`git -C <workspace>/coding-challenges-twvn-2026 fetch origin && git -C <workspace>/coding-challenges-twvn-2026 worktree add --detach $TMPDIR/pr1-rv2 origin/coding-challenge-4/review-corrections`), from `coding-challenge-4/last_minute/` with `mise exec --`, run:
   - `check:engine`, `test:worked-examples`, `bb bench:load --with-oracle` (it must report SHA-256 `320e51cf545064a5dffeca3ee675c464a0993f5bda454452ba33aecde0d613a4`);
   - `test:address` (run `bb ext:setup-address-nlp` first if needed), `test:http`, `check:docs`, `check:index-counts`, `check:public-safe-generic`.
   Then try to break each fix with inputs the new tests don't cover. For example: other district pairs and provinces, mixed NFD plus uppercase, tags without dots, a hub at exactly 1 g. A probe that returns a wrong result is a finding; a probe that passes is evidence.
2. Prove the sensors work. For each RED/GREEN pair, revert only the GREEN source files in your worktree, show that the matching sensor goes red, then restore.
3. Lineage, which the judges score:
   - each RED commit changes tests only and fails on assertions at that commit (spot-check at least two by checking them out);
   - each GREEN commit leaves those tests untouched;
   - docs commits are separate;
   - subjects follow `type(coding-challenge-4): …`;
   - every body ends with a provenance line;
   - no rewritten pushed history.
4. Disambiguate. Where a fixer reply, a commit message or Grace's original PR text can be read two ways, name both readings and give a concrete input that separates them. Run it and show which reading the code implements. Also trace provenance: which commit, test, ADR or brief section an idea came from, or say it rests on nothing. Link the commit and file:line.
5. Answer the fixer's open questions in `fix-1.md` and `fix-2.md`:
   - the new reason keywords;
   - NFC in the Python fallback;
   - the `effective-cap-g` cap at `Long/MAX_VALUE` instead of throwing;
   - documenting, rather than coding, the decoder exponent limit.

Posting (you may post on PR 1 only, with `gh`, in Thomas's voice per w-thomas, reader team-in-public). Every post starts with `🤖 `.
- In each thread the fixer answered, reply with what you observed: the command and its key output. Add a line "Where this came from: …" (with a link) and a line "Guard now: …" (the sensor commit, or "none yet: proposed …").
- Resolve a thread only when your own run shows it fixed. Resolve through the GraphQL `resolveReviewThread` mutation, via `gh api graphql`.
- The hold-demo items have no line thread. Cover them in your review body.
- Then post one review. Use APPROVE only if every blocker is verified fixed and every head check passes. Otherwise use COMMENT or REQUEST_CHANGES and list what remains.
- Never push, commit, merge or dismiss reviews. Build payloads in files and pass them with `--input`. Never build shell commands from comment text.

Questions only Thomas or Grace can answer: list them; don't decide them. The known ones:
- whether an unknown tagged district such as `Q. Ba Đình, Hà Nội, P. Hàng Đào` should abstain;
- gate wiring of the new checks.

Deliverables:
- `$TMPDIR/cc4-pr1-review/round-1.md`: verdict; what you posted, with links; what the fixer must do next; a "Repo gaps" table (gap, evidence, sensor status); questions for Thomas or Grace.
- Then touch `$TMPDIR/cc4-pr1-round-1.done` as the very last step.
- Remove your worktree when you're done. Reply in chat with five lines and stop.
