# Submission revision map

Use the reachable revision with `git show` or the [reproduction commands](reproduce.md#candidate-verification). The historical revision identifies the original observation. The mapping preserves observations at their original dates. A new run belongs in the reproduction record under the revision actually tested.

## Contribution revisions

The team branch at `dba172497deb6daaf23da7ae007498b34fe7e7e6` reapplies the contribution series on baseline `2114ffa702d287b8336d4034beac50701cc96fb6`. Comparing the original series through `931d878` with the integrated branch using `git range-diff` paired every patch in order.

| Historical revision | Reachable revision | Change |
| --- | --- | --- |
| `b54d016` | `7f8d69e` | test(coding-challenge-4): expose oversized measurement and volume failures |
| `9643a09` | `a03c058` | fix(coding-challenge-4): preserve exact measurement validity and volume |
| `7d4f2ac` | `773649c` | test(coding-challenge-4): reproduce monetary overflow across pricing |
| `6342ca4` | `0c8d5a6` | fix(coding-challenge-4): preserve exact monetary arithmetic |
| `cb9b8f7` | `19094ce` | docs(coding-challenge-4): describe current volumetric arithmetic |
| `dbfdfb2` | `39514f3` | test(coding-challenge-4): reproduce dispatch and route intermediate overflow |
| `5ae1f4c` | `c69585a` | fix(coding-challenge-4): avoid intermediate dispatch and route overflow |
| `5d094b2` | `a44a7cc` | test(coding-challenge-4): cover dispatch across merger and roads dates |
| `8dedacb` | `140ecde` | docs(coding-challenge-4): record assurance limits and contribution workflow |
| `7b6fa3e` | `a35ab06` | docs(coding-challenge-4): align scale answer with first-seen ownership |
| `60749ca` | `f88b2a5` | docs(coding-challenge-4): record release checks and test-first evidence |
| `584efb1` | `a13071c` | test(coding-challenge-4): reproduce numeric JSON stream aborts |
| `7c9441c` | `d974bd7` | fix(coding-challenge-4): classify JSON measurements without exponent expansion |
| `2d2565f` | `b566443` | docs(coding-challenge-4): document numeric intake and verification |
| `d56bd85` | `31aeafd` | docs(coding-challenge-4): make the submission run path reproducible |
| `25483f7` | `74b4bb7` | test(coding-challenge-4): reproduce conflicting district and ward acceptance |
| `e20efe9` | `f888cea` | fix(coding-challenge-4): abstain on mapped district and ward conflicts |
| `6046b07` | `6eaa437` | docs(coding-challenge-4): clarify creative demo behaviour and evidence |
| `436156e` | `6bbc4cc` | docs(coding-challenge-4): supersede numeric ADR and trace verification |
| `0df8c5e` | `5f752e4` | test(coding-challenge-4): cover road threshold changes through the launcher |
| `4f38d5d` | `012dd8d` | docs(coding-challenge-4): index submission requirements and evidence |
| `a3b47c0` | `e17a50e` | test(coding-challenge-4): reproduce exact-gram capacity input failures |
| `45b55b5` | `8ab9c67` | fix(coding-challenge-4): decode capacity kilograms as exact whole grams |
| `6b5e63c` | `54d02ca` | test(coding-challenge-4): reproduce Unicode address spacing failures |
| `b35be41` | `42f2b59` | fix(coding-challenge-4): use consistent Unicode address spacing |
| `9e481ab` | `f3a37d4` | docs(coding-challenge-4): record capacity and whitespace interpretations |
| `ac01447` | `5d550a0` | docs(coding-challenge-4): explain the JSONL resource boundary |
| `8e3677f` | `43f7198` | docs(coding-challenge-4): map public rubric to submission evidence |
| `fabc97b` | `a403290` | test(coding-challenge-4): reproduce spaced administrative prefix failures |
| `e1ef250` | `2c7607b` | fix(coding-challenge-4): consume spaced administrative prefix dots |
| `979c8f6` | `6add1a1` | test(coding-challenge-4): reproduce reordered district and ward conflicts |
| `c8ab282` | `08cf7e8` | fix(coding-challenge-4): check tagged ward and district before auto-accepting |
| `cc04d1e` | `bca2e40` | test(coding-challenge-4): reproduce fractional-gram capacity rejection |
| `21a0377` | `86d4794` | fix(coding-challenge-4): floor capacity at the whole-gram booking boundary |
| `2be2592` | `0c8c0a1` | test(coding-challenge-4): reproduce reordered unprefixed address conflicts |
| `98860be` | `a3a6cae` | fix(coding-challenge-4): retain unambiguous district and ward matches when reordered |
| `90c5d8d` | `27556c0` | docs(coding-challenge-4): record review corrections and capacity decision |
| `680a756` | `8037200` | test(coding-challenge-4): reproduce province selection from ambiguous address tokens |
| `ddc9bab` | `c3b5643` | fix(coding-challenge-4): use tags and mapping to select the address province |
| `41c0cf6` | `a517a80` | docs(coding-challenge-4): record province-selection regression evidence |
| `a106a6c` | `1ef2d10` | test(coding-challenge-4): reproduce both exact administrative conflict cases |
| `8980c3d` | `549c596` | fix(coding-challenge-4): preserve exact administrative conflicts and mapped districts |
| `931d878` | `67b4b1e` | docs(coding-challenge-4): record the exact address conflict regressions |

## Review revisions

The AI collaboration record originally used these review-branch names, and [The PR review loop (2026-12-13)](working-with-ai.md#the-pr-review-loop-2026-12-13) links the archived briefs, sensor checks, and public threads on [PR #1](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1). The integrated equivalents have the corresponding test and source changes. Fresh runs reproduced the documented failing assertions and passing direct children.

| Historical revision | Reachable revision | Change | Step |
| --- | --- | --- | --- |
| `ebd5260` | `b501f4e` | test(coding-challenge-4): reproduce dropped and competing explicit districts | RED |
| `24afd6e` | `099152e` | fix(coding-challenge-4): abstain on competing or foreign explicit districts | GREEN |
| `63f29d0` | `4b44703` | test(coding-challenge-4): reproduce uppercase and NFD administrative tags | RED |
| `2f65b0b` | `ec82948` | fix(coding-challenge-4): recognise administrative tags in any case and Unicode form | GREEN |
| `e58e598` | `8cbf7ce` | test(coding-challenge-4): reproduce a ward hidden by a missing comma | RED |
| `22cf8e8` | `1187ba1` | fix(coding-challenge-4): split before administrative tags inside every address part | GREEN |
