# Brief: Final address conflict fix and reproduction validation

<!-- Scrubbed public copy of the original saved brief (final-fix-brief.md). Not reconstructed; historical instructions are kept as given. No local paths outside $TMPDIR appeared in the source. -->

New task from Thomas (via the coordinator). Address-proposer work is frozen: leave that branch and PR #2 alone. Deadline about 60 minutes. Finish with `touch $TMPDIR/cc4-final-fix.done`.

Grace sent a last review of `coding-challenge-4/last_minute` (now at `359029a` or later; PR #1 is merged). Fix it test-first, then do a last validation pass on `docs/reproduce.md`.

## 1. Address parser: explicit district conflicts with a post-merger ward

Grace's report, reproduced by the coordinator at `359029a` (observed, deterministic parser, threshold 0.85):

```text
"Q.1, TP.HCM, P. Tân Hưng" => :auto     {:province hồ chí minh, :district nil, :ward tân hưng} :post-merger-2level
"P. Tân Hưng, TP.HCM, Q.1" => :fallback {:province hồ chí minh, :district 1,   :ward nil}      :old-ward-unmatched
"Q.7, TP.HCM, P. Tân Hưng" => :auto     {:province hồ chí minh, :district nil, :ward tân hưng} :post-merger-2level
```

`../data/mapping.csv` rows 5–6: Tân Hưng is a new ward formed from Quận 7's Tân Phong and Tân Quy. So both `Q.1` inputs must abstain in both modes (`parse-deterministic` and `parse-hybrid`), whatever the part order. Grace says she sees `:auto` in both modes for the first input. Suspected cause: the ward-only branch in `src/last_minute/coding_challenge_4/ext/address_nlp.clj` around line 428 (`w2-explicit`, `:post-merger-2level`) runs when the ward is not in the old-ward index and never checks an explicit district against the districts the new ward came from.

- The `Q.7` input is consistent with the mapping; do not lose it. Abstain-first applies only to a conflict.
- RED commit, tests only, both suites (`test/.../ext_address_nlp_test.clj`, `test-ext/.../ext_address_nlp_python_test.clj`): the exact inputs, every part order, and a generated case over every new ward in `mapping.csv` with a tagged district it did not come from. Run it and record the failures. GREEN commit is its direct child and leaves the tests unchanged.
- Trace where the gap came from (which commit added the ward-only branch, which test pinned it) and say it in the GREEN body, as you did in PR #1.

## 2. `docs/reproduce.md`: last validation pass

- Line 24: the opening block already runs `cd coding-challenge-4/last_minute`; Step 1 repeats the same relative `cd`, which fails from inside that folder. Make the working directory stated once and every block consistent with it.
- Line 169: the focused normalisation test now runs 4 tests and 73 assertions (Grace's count); the doc says 3 and 51. Rerun the command and write what you observe.
- Then rerun every command in `reproduce.md` lines 1–190 whose expected output states a count or a result and that finishes in under about 2 minutes, after your parser fix. Update stale numbers with what you observed. List any command you did not rerun and why. Streamline wording only where it is wrong or duplicated; do not restructure.
- Your parser fix may change counts in docs (address test counts, the 42-case panel in `docs/extensions/address-nlp.md`). Update those too, from observed output.

## Rules

- Own worktree from `origin/coding-challenge-4/last_minute`. Commits: RED test, GREEN fix, then one `docs(coding-challenge-4): ...` commit. Body ends with `Provenance: an agent (Claude Opus 5.5) wrote this commit on behalf of @tw-thomas-hoang, at his request.`
- Another agent (Gemini 4 Neon) pushes docs to the same branch right now. It owns `docs/working-with-ai.md`, `docs/ai-briefs/`, `docs/submission-revision-map.md`, the AI parts of `README.md` and `AGENTS.md`, and `reproduce.md` after line 190. Do not edit those. Before each push: `git pull --rebase origin coding-challenge-4/last_minute`; push with `git push origin HEAD:coding-challenge-4/last_minute`. Never force-push.
- The judged `./run.sh` path stays byte-identical. No PR, no GitHub comments.

## Gates after your last commit (from `last_minute/`)

`bb check:engine`, `bb test:address`, `bb ext:address-eval`, `bb test:worked-examples`, `bb bench:load --with-oracle` (SHA `320e51cf545064a5dffeca3ee675c464a0993f5bda454452ba33aecde0d613a4`), `bb check:docs`, `bb check:index-counts`, `bb check:public-safe`, all with `mise exec --`.

## Report

`$TMPDIR/cc4-final/fix.md`: commits (SHA, subject, RED failures), gate outputs, the three inputs before and after in both modes, every doc number you changed with its observed source, commands not rerun. Then `touch $TMPDIR/cc4-final-fix.done`.
