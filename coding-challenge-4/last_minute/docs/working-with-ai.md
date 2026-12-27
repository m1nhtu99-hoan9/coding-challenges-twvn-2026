# Working with AI

*Living document, not sealed. Add new dated entries as the team finishes open items or runs demo-day changes.*

## Summary (2026-12-10)

Thomas led the rebuild through one coordinator assistant (`omp`) that turned his requests into scoped briefs and dispatched worker agents in separate terminal tabs (`herdr`). Every agent owned named files, never committed, and handed its work back to automated checks and outside reviewers from a different vendor's model. Thomas made every product, policy, and taste decision. Repo-level rules live in [`AGENTS.md`](../AGENTS.md), and scrubbed copies of the saved task briefs live in [docs/ai-briefs/](ai-briefs/README.md).

Follow [Reproduce the AI work and experiments](reproduce.md) for the evidence audit, preserved journals, exact rerun commands, and limits of reproduction.

## Setup and ownership (2026-12-10)

Two agents never edited the same file at once. When a review found a defect in another agent's area, the coordinator forwarded the finding to the file owner instead of letting the reviewer patch across boundaries.

```mermaid
flowchart LR
  thomas["Thomas (product, policy, taste)"] -->|"request or review"| coord["Coordinator (omp)"]
  coord -->|"scoped brief in herdr tab"| workers["Worker agents (agy, different vendor's model)"]
  workers -->|"edits owned files only"| checks["Checks (Babashka, clj-kondo, tests, Python oracle)"]
  workers -->|"read-only review"| outside["Outside readers (different vendor's model)"]
  outside -->|"findings to file owner"| coord
  checks -->|"exit 0"| coord
  coord -->|"commits verified slices"| repo["Git history (no backdating)"]
```

The diagram covers Thomas's rebuild. Grace's follow-up workflow appears near the end of this document.

| Role | Tooling | Files or scope owned | What the role produced |
| --- | --- | --- | --- |
| Coordinator | `omp`, `herdr` | Brief dispatch, transcript checks, Git commits after checks pass | Scoped briefs, commit slices, check runs |
| Researcher and prototyper | `agy` | `$TMPDIR` spikes, `docs/extensions/`, `dev/spikes/rule-representation/` | Concurrency and DuckDB timings, carrier market research, extension prototypes |
| ADR and docs writer | `agy` | `docs/drivers.md`, `docs/decisions/`, `docs/experiments/` | Drivers, ADRs `0001`–`0009`, experiment records, Clojure book grounding |
| Adversarial reviewer | A different vendor's model | Read-only across `docs/decisions/` and linked experiments | 150 editorial and evidence findings, including 4 blockers |
| ADR fixer | A different vendor's model | `docs/decisions/`, `docs/drivers.md`, targeted experiment fixes | Resolved all 150 findings, checked citations against book passages, ran pipe-flush experiment |
| Builder | `agy` | `src/`, `test/`, `scripts/`, `bb.edn`, `README.md`, `AGENTS.md`, `GLOSSARY.md` | Babashka checks, test-first engine rebuild (`S0`–`S8`), capacity-hold HTTP demo |
| Cold reader | A different vendor's model | Read-only across `last_minute/` | Senior-Java mental map, 18 doc findings, comment and docstring review |
| Book research | AI research assistant over the book texts | Read-only, one book per query | Grounded pointers into eight engineering books, kept at `chapter not verified` until passages are read |
| Routing agent | `agy` | `src/.../ext/` routing and vehicle-fit namespaces, `test-ext/`, `docs/extensions/geography.md`, `vehicle-fit.md` | Minimal in-process GraphHopper demo on free OpenStreetMap data, promise-percentile drill |
| Business analyst | `agy` | `docs/extensions/split-linehaul-last-mile.md` | Analysis of a truck linehaul plus motorbike last-mile split, with options and acceptance criteria |

The eight books queried through the research assistant were *Clojure Applied*, *The Joy of Clojure*, *Fundamentals of Software Architecture*, *Software Architecture: The Hard Parts*, *Building Evolutionary Architectures*, *The Software Architect Elevator*, *Experimentation for Engineers*, and *Latency*.

## Workflow: what agents did and what Thomas did (2026-12-10)

The team ran the rebuild in five stages so experiments settled measurable questions while humans kept product and taste calls:

1. **Throwaway prototype first.** Thomas and an agent built a throwaway prototype that passed all acceptance criteria and kept it as the first commit (`8179b68`) before starting a clean rebuild in `last_minute/`.
2. **Experiments before opinions.** Agents prototyped measurable choices (board lookup, JSON decimal parsing, JVM version, locking, DuckDB audit speed, rule representations) in `$TMPDIR` and recommended options from measurements. Taste and business-policy choices stayed with Thomas and Grace.
3. **Two-way decision links.** Agents wrote ADRs `0001`–`0009` linked in both directions to experiment records and runnable spikes under `dev/spikes/`. Records distinguish pre-registered experiments from retrospective ones (for example, [duplicate-store-memory-per-order-id.md](experiments/duplicate-store-memory-per-order-id.md) and [flush-policy-interactive-pipe.md](experiments/flush-policy-interactive-pipe.md) explicitly state they were recorded after execution). A Babashka check (`bb check:docs`) enforces two-way links.
4. **Test-first rebuild.** The build agent wrote a failing test and ran it before adding production code for each slice (`S0` through `S8`), keeping a red/green journal. The rebuilt engine matches the independent Python oracle byte-for-byte on 1,000,000 orders.
5. **Outside readers.** A different vendor's model reviewed every ADR adversarially and later cold-read the rebuilt repository as a senior Java engineer new to Clojure. File owners fixed each finding or rejected it with a written reason.

Thomas stayed in the loop at every stage: he set the challenge priorities, supplied the team's language profile, decided which extension proposals to deepen, challenged thin reasoning and uniform prose, and approved what moved from `$TMPDIR` into the repository.

## How the team checked AI output (2026-12-10)

No single check covers code, prose, and evidence at once, so the team layered five kinds of verification:

- **Tests and static guards.** Running `mise exec -- bb check:engine` executes `clj-kondo` (including `.clj-kondo/hooks/purity.clj`, which forbids reading the system clock in `core.*`) and the Clojure test suite with Malli instrumentation and reflection warnings set to fail. Running `mise exec -- bb test:worked-examples` exercises all 19 worked-example blocks through `./run.sh`.
- **Independent oracle.** Running `mise exec -- bb bench:load --with-oracle` streams 1,000,000 orders through `./run.sh`, checks the 60-second budget, and compares output byte-for-byte against an independent Python implementation of the brief.
- **Doc and publication-safety checks.** Running `mise exec -- bb check:docs` verifies relative links, two-way ADR-experiment symmetry, and experiment structure. Running `mise exec -- bb check:public-safe` scans every file git would publish for local-path prefixes, and `mise exec -- bb test:checks` runs seeded broken fixtures against the scripts themselves.
- **Outside readers.** Using a different vendor's model for read-only ADR review and cold reading caught contradictions between docs and code (such as an ADR claiming eager routes while the code used a lazy cache) that the writing model missed.
- **Evidence labels.** Every factual claim carries one label (`observed`, `opened`, `reported`, `inferred`, or `reported, chapter not verified`) and agents are forbidden to upgrade a label without running the check or reading the source.

## Mistakes made and how the team found them (2026-12-10)

Every mistake below happened during the rebuild and changed how the team worked afterward.

1. **Brevity instructions stripped reasoning and citations.** An early instruction to keep ADRs short caused writing agents to drop Context arguments and book citations. Thomas caught the thin Context sections while reading the drafts. The fixer restored the discussions and checked book citations against the actual passages.
2. **Uniform template prose.** Early drafts repeated the same sentence rhythm and forced symmetry across options. Thomas spotted the pattern. The team changed writers and now treats `w-thomas-score` warnings as prompts to reread rather than targets to optimise away.
3. **Self-judged blind readability test.** The rule-representation experiment included a "blind" readability test judged by the same model that wrote the rules. Review caught the conflict of interest, so the blind-read check stays marked as model-judged until a human reader runs it.
4. **Upgraded evidence label in an index.** A summary table labelled a check `observed` when three of the four underlying files only reported it. Reading the linked files directly caught the mismatch, and the team downgraded the label to match the weakest source.
5. **Slice commits that broke intermediate builds.** The first commit plan broke earlier slices because `bb.edn` loaded every task's namespace at startup, including namespaces added in later commits. Building each planned commit in a temporary Git worktree caught the break before pushing. Giving each task its own `:requires` fixed it.
6. **Queued prompt reported as delivered.** The coordinator once reported a prompt as sent when the target agent's `herdr` tab was busy and had only queued the message. Thomas noticed the silent tab. The coordinator now confirms delivery in the target agent's transcript before reporting a handoff.

## Extension work: routing, vehicle fit and the split question (2026-12-10)

The routing extension shows how the team used agents when the question was bigger than the challenge.

1. **Sharpen the question before research.** Thomas asked what production routing systems handle that our design does not. Before any agent ran, the coordinator rewrote the request around raw material (OpenStreetMap tags, the official truck-ban decisions of Hà Nội and Hồ Chí Minh City, carriers' own weight limits), named methods (two routing engines, property tests) and judges outside the model (the rules themselves, a second engine). The research agent then measured instead of summarising.
2. **Thomas set the scope after the evidence.** The research showed that a real last mile is far beyond an 8-hour challenge. Thomas cut it to a minimal demo whose purpose is to show how the team enriched the seed dataset, allowed free data and open-source tools only, and asked for the promise percentile to be worked as a reliability drill: an indicator, target candidates, an error budget, and a customer-facing guarantee kept separate from the internal target.
3. **A business analyst for a business question.** Whether a parcel should travel by truck between hubs and by motorbike for the last mile is a policy question, not a routing one. Thomas asked for a business-analyst agent. It checked how Vietnamese carriers move parcels, mapped rules and examples, compared options, ran a seeded experiment on the one-million-order load set, and wrote acceptance criteria. The split moved out of the routing agent's scope, so each question had one owner.
4. **The coordinator verified before committing.** Before committing, the coordinator reran the doc and publication-safety checks, built the first extension commit on its own in a temporary worktree, and confirmed that the judged one-million-order output kept its SHA-256. GraphHopper sits behind its own dependency alias, and the map data stays out of Git.

Mistake 7, found in this work: **the coordinator's first routing brief was too wide.** It asked for a van tier and a truck-plus-motorbike split. Thomas cut the scope after the agent had started, so the agent built both and then removed them; its journal shows the trimming slices. A later ownership note also sat in the busy tab's queue until the coordinator forced delivery. Settling scope with Thomas before launching an agent would have saved the rework.

## Grace's requirements and correctness review

Grace gave Codex the official brief, the repository's agent instructions and scoped work packages. She reviewed the first regression proposal and approved widening the checked money record after the assistant reproduced a valid quote that exceeded signed 64-bit VND. Codex traced the requirements, built temporary datasets, wrote the regressions and ran the engine against the Python oracle. [ADR 0010](decisions/0010-exact-arithmetic-and-representation-bounds.md) records the representation decisions.

One lesson was to distinguish an intermediate overflow from an output the current type cannot hold. A fuel surcharge can fit in a signed integer even when its numerator does not. A rounded total can exceed that limit even when its base fee fits. The tests check both cases and read back the exact integers the engine writes.

The assistant initially named a test helper `quote`, which is a Clojure special form. The new test returned data without calling dispatch, and its pickup and fare assertions failed. The assistant renamed the helper, kept the expected results and reran the test. Both scenarios also passed through the CLI and matched the Python oracle.

| Change and regression | Test-only RED | GREEN | What Codex observed |
| --- | --- | --- | --- |
| [Exact measurements and volume](../test/last_minute/coding_challenge_4/pricing_and_precedence_test.clj) | `7f8d69e` | `a03c058` | RED rejected valid oversized inputs too early or threw on volume. The GREEN full engine check passed 38 tests and 349 assertions. |
| [Exact monetary arithmetic](../test/last_minute/coding_challenge_4/cli_and_flush_test.clj) | `773649c` | `0c8d5a6` | RED exposed arithmetic overflow and the money constructor bound. The GREEN full engine check passed 39 tests and 362 assertions. |
| [Dispatch and route intermediate overflow](../test/last_minute/coding_challenge_4/routes_dispatch_and_compat_test.clj) | `39514f3` | `c69585a` | RED exposed three long-overflow errors. The GREEN focused suite passed 7 tests and 31 assertions. |
| [Extreme numeric JSON tokens](../test/last_minute/coding_challenge_4/cli_and_flush_test.clj) | `a13071c` | `d974bd7` | RED stopped the stream. GREEN checked the following quotes and rejection precedence, duplicate replay and capacity in both trace modes. |
| [District–ward conflict](../test/last_minute/coding_challenge_4/ext_address_nlp_test.clj) and [hybrid integration](../test-ext/last_minute/coding_challenge_4/ext_address_nlp_python_test.clj) | `74b4bb7` | `f888cea` | RED auto-accepted Bến Nghé in District 7 in both modes. GREEN passed 3 tests and 24 assertions in the deterministic suite, and 3 tests and 18 assertions in the hybrid suite. |
| [Exact capacity decoding](../test/last_minute/coding_challenge_4/temporal_and_data_test.clj) | `e17a50e` | `8ab9c67` | RED hit seven startup validation errors. GREEN passed 4 tests and 37 assertions, including exact fill, replay and order-day zero capacity. |
| [Unicode name spacing](../test/last_minute/coding_challenge_4/normalize_test.clj) and [district presence](../test/last_minute/coding_challenge_4/pricing_and_precedence_test.clj) | `54d02ca` | `42f2b59` | RED failed 22 assertions. GREEN passed 15 tests and 151 assertions across the focused suites, including the deterministic address extension. |
| [Spaces around administrative prefix dots](../test/last_minute/coding_challenge_4/pricing_and_precedence_test.clj) | `a403290` | `2c7607b` | RED had four failures across province lookup, pre-merger lane and post-merger mapping. GREEN passed 13 tests and 131 assertions. |
| [Reordered tagged address tokens](../test/last_minute/coding_challenge_4/ext_address_nlp_test.clj) | `6add1a1` | `08cf7e8` | RED had 12 deterministic and five hybrid assertion failures. GREEN covered all six token permutations for the valid and conflicting districts in the deterministic suite, and confirmed hybrid abstention. |
| [Fractional-gram capacity](../test/last_minute/coding_challenge_4/temporal_and_data_test.clj) | `bca2e40` | `86d4794` | RED hit six startup validation errors. GREEN passed 12 tests and 76 assertions across capacity and dispatch. [ADR 0011](decisions/0011-floor-capacity-at-the-booking-boundary.md) explains why the floor preserves every booking comparison. |
| [Reordered unprefixed address tokens](../test/last_minute/coding_challenge_4/ext_address_nlp_test.clj) | `0c8c0a1` | `a3a6cae` | RED had seven deterministic and two hybrid assertion failures. GREEN passed 56 deterministic and 26 hybrid assertions, including the existing address cases. |
| [Province selection in the optional parser](../test/last_minute/coding_challenge_4/ext_address_nlp_test.clj) and [hybrid integration](../test-ext/last_minute/coding_challenge_4/ext_address_nlp_python_test.clj) | `8037200` | `c3b5643` | RED had 11 failures in each suite. GREEN preserved administrative tags, resolved the supported interpretation from the mapping, and kept unresolved cases as abstentions in both modes. |
| [Exact administrative conflicts](../test/last_minute/coding_challenge_4/ext_address_nlp_test.clj) and [hybrid integration](../test-ext/last_minute/coding_challenge_4/ext_address_nlp_python_test.clj) | `1ef2d10` | `549c596` | RED confirmed that Python overrode the deterministic abstention for the exact Đồng Nai input and both modes dropped Hoàn Kiếm. GREEN keeps the competing ward tags terminal and retains the mapped Hà Nội district in both modes. |

The [submission revision map](submission-revision-map.md) links the original SHAs from the review notes to the reachable SHAs in these tables. Each failing commit changes tests only. Each implementation is its direct child and keeps the tests unchanged. The temporal transition test in `a44a7cc` and the road threshold CLI test in `5f752e4` passed against existing behaviour. Grace selected the [capacity and whitespace interpretations](../README.md#documented-contract-and-demo-limitations) for the local follow-up. The [candidate verification](reproduce.md#candidate-verification) ties each recorded full-engine run to the revision tested.

## Numeric JSON follow-up

Grace directed the follow-up to use the public specification and independently derived cases. The earlier AI-assisted fix preserved integer arithmetic but tried to expand a short scientific-notation token into a huge integer. A read-only comparison of the two builds found the regression. In the newer build, the process exited before it could report the capacity rejection or read the next order.

Codex checked additional input classes using exact rational arithmetic without calling the team’s Python oracle. For the address extension, Codex labelled a separate synthetic panel from the public mapping before comparing the two builds. Both checks used temporary harnesses. The linked regressions and the [published evaluation command](extensions/address-nlp.md) provide the repository evidence.

## The PR review loop (2026-12-13)

Thomas ran a cross-vendor review and test-first remediation loop on [PR #1](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1) (`coding-challenge-4/review-corrections`, 43 initial commits ending at `931d878`) while the author (`@gracephan-vn`) was away. A coordinator dispatched a read-only reviewer from one model family, a fixer from another model family, and a replacement reviewer after the first reviewer hit its usage limit. The seven behaviour fixes and the new index-count check landed as failing test commits (RED) followed by direct passing implementation commits (GREEN). Separately, `9c85879` added a passing guard for an earlier Python fallback fix, and doc updates landed in `docs` commits. The replacement reviewer tested the recorded sensor pairs by reverting only the GREEN source files locally, and Thomas rebase-merged PR #1 onto `coding-challenge-4/last_minute` at `efe66f0`. The historical parser, hold-demo, and doc fixes landed on `coding-challenge-4/last_minute`; the separate proposer-and-verifier experiment on [PR #2](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/2) did not merge. The [submission revision map](submission-revision-map.md) links the pre-merge SHAs from the review threads to the reachable commits on `coding-challenge-4/last_minute`. The tables in [Review corrections while the author was away](#review-corrections-while-the-author-was-away) below list the resulting commit pairs.

### Briefs, roles, and cross-vendor model split

Thomas separated writing from judging by putting the fixer and the reviewers on different model families. So one model family did not grade its own patches. Selected saved briefs and coordinator addenda from these runs (not a complete transcript of all prompts or chat exchanges) are archived as scrubbed copies in [docs/ai-briefs/](ai-briefs/README.md) without rewriting historical instructions:

- [pr1-review.md](ai-briefs/pr1-review.md): initial read-only review of PR #1 at `931d878`, replaying the 13 test-first pairs and verifying head checks in detached worktrees.
- [pr1-babysitter.md](ai-briefs/pr1-babysitter.md): read-only poller watching PR #1 every three minutes to wake the reviewer on new commits or replies.
- [pr1-fixer.md](ai-briefs/pr1-fixer.md): test-first remediation of the open PR #1 findings on the PR branch while the author was away, with truthful commit provenance and thread replies.
- [pr1-gap-tracing.md](ai-briefs/pr1-gap-tracing.md): separate coordinator addendum asking the fixer and reviewer to trace each finding's provenance and add or propose a class-level guard or sensor.
- [pr1-reviewer-2.md](ai-briefs/pr1-reviewer-2.md): takeover review brief after the first reviewer hit its usage limit, adding adversarial probes, revert-GREEN sensor checks, and disambiguation of ambiguous claims.
- [address-proposer.md](ai-briefs/address-proposer.md): separate-branch architecture experiment comparing address proposers behind a single Clojure verifier (merged into this archive after judging, then frozen).
- [final-fix.md](ai-briefs/final-fix.md): follow-up task after `359029a` for a post-merger district conflict and a validation pass on [reproduce.md](reproduce.md). OpenAI Codex completed the work in `1f90478`, `1762652`, and `252b01e`, recording its own name in the commit bodies instead of the brief's Claude Opus 5.5 template.

| Role | Tooling and model provenance | Permissions and scope | Primary outputs |
| --- | --- | --- | --- |
| Coordinator | `omp` in `herdr`, Claude Opus 5.5 (observed in commit provenance lines `3d817a6`–`dba1724`) | Relayed `$TMPDIR` handoffs, checked RED/GREEN lineage before relaying, reproduced blockers, removed the private denylist test-first | Selected saved briefs, verified relays, commits `3d817a6`, `f877cb8`, `efe66f0`, `b066479`, `dba1724` |
| First reviewer | `omp`, different vendor family (`GPT-6.3-Astra` reported in coordinator recap; saved brief and GitHub review do not print the model name) | Read-only in detached worktrees; drafted review for coordinator posting | Initial `REQUEST_CHANGES` review on PR #1 (6 line comments, 3 file comments, 2 hold-demo limits in review body) |
| Babysitter | `omp`, `GPT-6 Luna` (reported in coordinator recap; saved brief does not print the model name) | Read-only GitHub poller every three minutes; never pushed or posted | Three no-change polls before the fixer replaced this role |
| Fixer (and address-proposer author) | `omp`, Claude Opus 5.5 (observed in [pr1-fixer.md](ai-briefs/pr1-fixer.md) and commit provenance lines `b501f4e`–`c6e0cc7` and `7a8feca`–`631ea78`) | Committed test-first RED/GREEN pairs in isolated worktrees and posted `🤖` thread replies; never resolved threads or merged | Landed PR #1 fix commits `b501f4e`–`c6e0cc7`; unmerged [PR #2](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/2) (`7a8feca`–`631ea78`) |
| Replacement reviewer | `agy`, different vendor family from the fixer (`Gemini 4 Neon, high` reported in coordinator recap; saved brief and GitHub reviews do not print the model name) | Read-only in detached worktrees; posted `🤖` thread replies, resolved verified threads, and posted follow-up reviews | [Round 1 `REQUEST_CHANGES`](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#pullrequestreview-6320015430) (`17ae3ad`) and [Round 2 `APPROVED`](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#pullrequestreview-6320076952) (`7050237`) |

### How one review-and-fix round ran

The fixer and reviewer did not message each other directly. Instead, the coordinator polled PR #1 every three minutes and relayed `$TMPDIR` handoff files (`fix-N.md` then `round-N.md`). Before waking the reviewer, the coordinator checked linear commit lineage on pushed commits: a test-only RED commit, unchanged test files in its direct GREEN child, and a provenance line in the commit body.

**One review-and-fix round on PR #1 (agent and GitHub interaction level):**

```mermaid
sequenceDiagram
  participant coord as Coordinator (omp)
  participant fixer as Fixer (omp, Claude Opus 5.5)
  participant gh as PR #1 branch and threads
  participant rev as Reviewer (agy, cross-vendor)

  coord->>fixer: Dispatch findings and gap addendum (fix-N scope)
  fixer->>gh: Push test-only RED commit and direct GREEN child
  fixer->>gh: Post robot-prefixed thread reply with commits and output
  fixer->>coord: Write handoff fix-N.md and .done marker
  coord->>gh: Check linear RED/GREEN lineage and unchanged tests
  coord->>rev: Relay verified head SHA and fix-N.md
  rev->>gh: Fetch head into fresh detached worktree
  rev->>rev: Run head checks, adversarial probes, and revert-GREEN sensor checks
  rev->>gh: Reply with Where this came from and Guard now; resolve verified threads
  rev->>gh: Post REQUEST_CHANGES or APPROVED review
  rev->>coord: Write handoff round-N.md and .done marker
```

Not shown: the initial read-only review before the fixer existed, the babysitter's three polls, and the swap after the first reviewer hit its usage limit (about two hours to retry, reported). The diagram also omits the denylist removal (`3d817a6`–`efe66f0`), the rebase merge onto `coding-challenge-4/last_minute`, and the unmerged `address-proposer` experiment on [PR #2](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/2).

### Gap tracing, PR threads, and verification

Several rules from Thomas's earlier chat sessions had not yet entered `AGENTS.md` or automated checks. Those rules covered abstain-first in the optional address extension, no fast-changing counts in index docs, and stating open configuration bounds in ADRs and the README. So Thomas added [pr1-gap-tracing.md](ai-briefs/pr1-gap-tracing.md). That addendum asked the fixer and reviewer to pair each finding with a class-level guard, sensor, or written rule where practical. Thomas could also start a PR comment with `gap:` for the coordinator to route. Findings that depended on external parser limits or baseline cleanup (`da1fcf8`, `c6e0cc7`, and `bb check:docstring-args`) ended as documented limits or proposed checks rather than new gates.

The class-level guards added in PR #1 now live in the repository. Metamorphic address tests check part orders, case, Unicode Normalization Form C (NFC) versus Unicode Normalization Form D (NFD) spelling, and missing-comma rewrites of the recorded abstaining seed addresses (`b501f4e`, `4b44703`, `8cbf7ce`, `294413a`, `653785b`, `9c85879`). The abstain-first rule now lives in [AGENTS.md](../AGENTS.md) (`314d704`). Index docs now have both `bb check:index-counts` (`7d3b31a`) and a written rule (`f154f28`), while [ADR 0011](decisions/0011-floor-capacity-at-the-booking-boundary.md) and [README.md](../README.md) state the signed 32-bit capacity exponent limit (`da1fcf8`).

In the PR #1 threads it answered, the replacement reviewer added two lines: `Where this came from:` (linking the originating commit, test, ADR, or brief section) and `Guard now:` (naming the sensor commit or proposed check). For the five round-1/2 RED/GREEN pairs and the three round-3 guards, the reviewer reverted only the GREEN source files in its detached worktree, checked whether the matching sensor failed, and restored the worktree. Still, one change failed that check: reverting the Python fallback edit in `ec82948` left `bb test:address` green (`0` failures). The fixer then added a dedicated fallback guard in `9c85879`, which failed `64` of `875` assertions when reverted in Round 2 (observed on PR #1).

After the initial review, agent replies, follow-up reviews, and the denylist comment on PR #1 began with `🤖` so Thomas and `@gracephan-vn` could tell an agent wrote them while the author was away. Key threads stay readable on GitHub: [Thread 1 (districts and unknown tagged districts)](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#discussion_r4904073689) and its [round 3 follow-up](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#discussion_r4904289802), [Thread 2 (uppercase and NFD tags)](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#discussion_r4904073882), and [Thread 7 (mixed punctuation and `tag-start`)](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#discussion_r4904248924) through its [resolution](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#discussion_r4904304288). Where a decision touched Grace's intent (such as `da1fcf8` or `0bf7c8d`), the agent took the conservative reading and marked it for `@gracephan-vn` to confirm. Thomas and `@gracephan-vn` also agreed that this greenfield repository holds no private data. So the coordinator removed the external private denylist requirement test-first (`3d817a6` to `f877cb8`, docs `efe66f0`, [PR #1 comment `7673638849`](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#issuecomment-7673638849)) before Thomas rebase-merged PR #1 at `efe66f0`.

Independent reruns checked the result across three separate roles in fresh detached worktrees. The first reviewer replayed the 13 RED/GREEN pairs in Grace's initial 43 commits and ran the nine requested head checks at `931d878` (observed on PR #1). In Round 2 at `7050237`, the replacement reviewer observed the nine requested head checks pass ([Round 2 `APPROVED`](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#pullrequestreview-6320076952)): `bb check:engine` (`60` tests, `1,148` assertions, `0` lint warnings), `bb test:worked-examples` (`19/19` blocks, `22` orders), `bb test:address` (`13` tests, `875` assertions), `bb test:http` (`11` tests, `117` assertions), `bb check:docs`, `bb check:index-counts`, and `bb check:public-safe-generic`. On the same head, `bb bench:load --with-oracle` processed `1,000,000` orders in `10.84 s` with engine and oracle SHA-256 `320e51cf545064a5dffeca3ee675c464a0993f5bda454452ba33aecde0d613a4`. After approval, the coordinator also reran the blocker inputs, `bb check:engine` (`60` tests, `1,148` assertions), and `bb bench:load --with-oracle` (matching `320e51cf…`) in a fresh worktree (reported in coordinator recap).

### Mistakes in the review loop and how each was found

1. **Incomplete shutdown of background watchers.** The coordinator's first stop of the babysitter and two watcher scripts missed running processes. The mistake surfaced when a watcher fired on the coordinator's own push (reported in coordinator recap).
2. **Deleted PR branch recreated after merge.** A coordinator push after PR #1 merged recreated the deleted `coding-challenge-4/review-corrections` branch. Seeing `"new branch"` in the push output caught the mistake; the coordinator moved the commit to `coding-challenge-4/last_minute` and deleted the branch again (reported in coordinator recap).
3. **Shared blind spot in `tag-start` and its sensor, plus an untested Python fallback guard.** In fix round 1, `tag-start` (`1187ba1`) and its `comma-drops` sensor (`8cbf7ce`) omitted attached-digit tags (`Q7`, `P2`) and brief prefixes such as town (TX), commune (`Xã`), and township (`Thị trấn`). Meanwhile, the Python fallback change (`ec82948`) had no test input that reached Python. Adversarial probes (`Hẻm 4 Q7, Hà Nội, P. Hàng Đào` and `Hẻm 4 TX. Hội An, Đà Nẵng, P. Thạch Thang`) and revert-GREEN checks by the replacement reviewer caught both gaps in Round 1 (observed on [PR #1 Round 1](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/1#pullrequestreview-6320015430)). Round 3 closed both gaps (`294413a`–`9c85879`).
4. **Leftover denylist sentence in `reproduce.md`.** After `efe66f0` removed the external private denylist requirement, one controls-table sentence in [reproduce.md](reproduce.md) still said the full scan required an external denylist. A grep after the rebase caught the leftover sentence, fixed in `dba1724` (observed in Git).
5. **Pre-merge SHAs left on the address-proposer branch.** Branch `coding-challenge-4/address-proposer` initially branched from pre-merge `7050237`, so GitHub's compare page showed duplicate commits and conflicts after PR #1's rebase merge. Thomas spotted the compare page. The fixer then replayed the eight commits (`7a8feca`–`631ea78`) onto `coding-challenge-4/last_minute` with zero conflicts (`git merge-tree` exit `0`, reported in the proposer handoff).
6. **Labelling bug in the first held-out address set (seed 7).** In the address-proposer experiment, the first held-out run (seed 7) reported 56 wrong confident answers. Forty-eight came from the agent's own negative-generator bug (repeating the address's own ward as a conflict), and 8 were a real miss on English `District 1`. So the agent added English administrative labels (`fca94e5`), retired seed 7 because it had shaped the fix, and reported only the untouched seed 2027 run (observed in commit `fca94e5` and reported in the proposer handoff).

### Final post-merger district fix and reproduction pass (2026-12-13)

After `359029a`, Grace reported that `Q.1, TP.HCM, P. Tân Hưng` auto-accepted in both parser modes even though `../data/mapping.csv` forms Tân Hưng from Quận 7's old wards rather than Quận 1. OpenAI Codex completed [final-fix.md](ai-briefs/final-fix.md) in three commits (`1f90478`, `1762652`, `252b01e`) on top of `471e0af`. The saved brief's provenance template named Claude Opus 5.5, so the agent recorded OpenAI Codex in the commit bodies instead to keep provenance truthful.

In `1f90478` (RED), OpenAI Codex added tests for all six part orders of the conflicting `Q.1` address, a generated conflicting tagged district for every new ward in `mapping.csv`, and the consistent `Q.7` control. The failing run reported `6` failures in deterministic mode (`15` tests, `799` assertions) and `6` failures in hybrid mode (`15` tests, `946` assertions), each expecting `:fallback` and getting `:auto`.

In `1762652` (GREEN), the fix indexed the source districts of mapped new wards and abstained on explicit conflicts (`:district-ward-conflict`), tracing the originating gap to `3cee51e` (the ward-only branch and no-district collision test). Passing runs reported `62` tests and `1,220` assertions in `bb check:engine` (`0` lint warnings) and `15` tests and `946` assertions in `bb test:address`. In `252b01e` (docs), the agent removed the duplicate relative `cd` in [reproduce.md](reproduce.md) Step 1 and updated the focused normalisation count from 3 tests / 51 assertions to 4 tests / 73 assertions (observed). The same commit documented the district-conflict rule in [address-nlp.md](extensions/address-nlp.md).

Observed in the fixer handoff at `359029a` versus `252b01e` across both parser modes:

| Input | Deterministic before and after | Hybrid before and after |
| --- | --- | --- |
| `Q.1, TP.HCM, P. Tân Hưng` | `:auto` (`:post-merger-2level`) to `:fallback` (`:district-ward-conflict`) | `:auto` (`:post-merger-2level`) to `:fallback` (`:district-ward-conflict`) |
| `P. Tân Hưng, TP.HCM, Q.1` | `:fallback` (`:old-ward-unmatched`) to `:fallback` (`:district-ward-conflict`) | `:fallback` (`:py-partial`) to `:fallback` (`:district-ward-conflict`) |
| `Q.7, TP.HCM, P. Tân Hưng` | stays `:auto` (`:post-merger-2level`) | stays `:auto` (`:post-merger-2level`) |

At `252b01e`, the fixer handoff reported passing gates across the baseline and extension suites. Baseline runs passed `bb check:engine` (`62` tests, `1,220` assertions, `0` lint warnings), `bb test:worked-examples` (`19/19` blocks, `22` orders), and `bb bench:load --with-oracle` (`1,000,000` lines in `10.90 s`, engine and oracle SHA-256 `320e51cf545064a5dffeca3ee675c464a0993f5bda454452ba33aecde0d613a4`). Extension runs passed `bb test:address` (`15` tests, `946` assertions), `bb ext:address-eval` unchanged (`34/42` deterministic `33/33` precision; `39/42` hybrid `34/34` precision), `bb test:http` (`11` tests, `117` assertions), and `bb test:routing` (`4` tests, `243` assertions). Script and doc checks passed `bb test:checks` (`12/12`), `bb check:docs`, `bb check:index-counts`, and `bb check:public-safe` (`0` hits).

### Frozen address-redesign experiment (PR #2, merged after judging)

> **Update, 27 December 2026:** the redesign is now in this archive. It merged through [PR #2 of the personal archive](https://github.com/m1nhtu99-hoan9/coding-challenges-twvn-2026/pull/2), after the judges scored `05ed437`. The text below describes the state on 13 December, when the redesign was on a separate branch.

The PR #1 parser fixes above landed on `coding-challenge-4/last_minute`. By contrast, the address-proposer redesign below did not land: rather than keep patching delimiters one by one, Thomas commissioned an isolated prototype ([address-proposer.md](ai-briefs/address-proposer.md)) on branch `coding-challenge-4/address-proposer` ([PR #2](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/2), commits `7a8feca`–`631ea78`) and left that branch unmerged. Each prototyped proposer (rules, Clojure mentions, Python natural language processing (NLP), hybrid, or a local 1.5B model through `ollama` `qwen2.5:1.5b`) only suggests province, district, and ward. One Clojure verifier then decides `:sure` versus `:not-sure` against `mapping.csv`.

Property generators on that branch found shrunk counterexamples that broke both current parsers through parentheses: `Phú Cường, Bình Dương, Thủ Dầu Một, (Q. Ba Đình)` auto-accepted in `parse-deterministic` on trial 8, and `Phú Cường, (Bình Dương), Thủ Dầu Một, Q. Ba Đình` auto-accepted in `parse-hybrid` on trial 1 (reported in the proposer handoff and commit `ee60291`). The agent then timed each proposer on an untouched synthetic held-out set (seed 2027, built from `mapping.csv`, `n = 880` cases with `550` positives; `ollama` ran on an even `n = 126` slice with `79` positives):

| Proposer | Sample size (`n`) | Positives | Wrong sure | Recall | Not-sure rate | Mean time per call |
| --- | ---: | ---: | ---: | ---: | ---: | ---: |
| Mentions (Clojure) | 880 | 550 | 0 | 0.696 | 0.565 | 0.27 ms |
| Python (`underthesea` + `rapidfuzz`) | 880 | 550 | 0 | 0.502 | 0.686 | 1.45 ms |
| Hybrid | 880 | 550 | 0 | 0.493 | 0.692 | 0.94 ms |
| Rules | 880 | 550 | 0 | 0.120 | 0.925 | 0.18 ms |
| Mentions (same slice as `ollama`) | 126 | 79 | 0 | 0.633 | 0.603 | 0.20 ms |
| Hybrid (same slice as `ollama`) | 126 | 79 | 0 | 0.456 | 0.714 | 0.86 ms |
| Local 1.5B model (`ollama` `qwen2.5:1.5b`) | 126 | 79 | 0 | 0.051 | 0.968 | 203 ms |

That said, the zero wrong-confident-answer counts apply only to the tested seed-2027 synthetic held-out set (`n = 880`, and `n = 126` for the local model) and the 42-case panel (`24` sure, `0` wrong). These tested samples are not a universal safety guarantee across unseen real-world spellings, typos, or inputs outside `mapping.csv` and the generator's vocabulary.

Thomas froze the submission architecture and left [PR #2](https://github.com/tw-thomas-hoang/coding-challenges-twvn-2026/pull/2) open and unmerged as a record. None of the verifier or proposer code runs in `coding-challenge-4/last_minute`. Adding a new moving part introduces failure modes and operational burden late in the challenge, while the judged `./run.sh` path stays untouched (SHA-256 `320e51cf…`).

## Review corrections while the author was away

The pull request review found address inputs that both parsers auto-accepted although the same tokens abstained in another order, case or punctuation. An agent (Claude Opus 5.5) working for the reviewer, @tw-thomas-hoang, wrote these pairs while the author, @gracephan-vn, was away. Each pair adds a metamorphic sensor next to its regression: a rewrite of an abstaining address must never return `:auto`.

| Change and regression | Test-only RED | GREEN | What the agent observed |
| --- | --- | --- | --- |
| [Dropped and competing explicit districts](../test/last_minute/coding_challenge_4/ext_address_nlp_test.clj) and [hybrid integration](../test-ext/last_minute/coding_challenge_4/ext_address_nlp_python_test.clj) | `b501f4e` | `099152e` | RED had 21 failures in each suite, including 15 reorderings that turned an abstention into `:auto`. The fix abstains on two district tags or a district of another province before any Python call. |
| [Uppercase and NFD administrative tags](../test/last_minute/coding_challenge_4/ext_address_nlp_test.clj) and [hybrid integration](../test-ext/last_minute/coding_challenge_4/ext_address_nlp_python_test.clj) | `4b44703` | `ec82948` | RED had 8 deterministic and 12 hybrid failures. The fix normalises to NFC and folds Vietnamese capitals before it assigns a role. |
| [A ward hidden by a missing comma](../test/last_minute/coding_challenge_4/ext_address_nlp_test.clj) and [hybrid integration](../test-ext/last_minute/coding_challenge_4/ext_address_nlp_python_test.clj) | `8cbf7ce` | `1187ba1` | RED had 11 deterministic and 68 hybrid failures. The fix splits before a tag inside every part. A first attempt split `TP. Hà Nội` at `Hà`, because Java's default `\b` is ASCII-only; the existing Hà Nội test caught it. |

The 42-case evaluation stayed at the same full-match and precision figures after each of those implementation commits. The [address evaluation](extensions/address-nlp.md#evaluation-on-labelled-addresses) records the later integrated and corrected runs.

Thomas's integration kept the later checks as separate commits. The index check reproduces a documentation failure. The uppercase and NFD Python fallback test in `9c85879` adds coverage after the fix.

| Check | RED | GREEN | Observed failure |
| --- | --- | --- | --- |
| Index document counts | `7d3b31a` | `b4c6fe7` | The new count check found two stale counts. |
| Zero-gram hub and large capacity holds | `dbf7d69` | `7afef9d` | The dependency-free hold suite raised three arithmetic errors. |
| Attached digits and an omitted comma before a tag | `294413a` | `860b5a5` | The combined address suites failed 145 assertions. |
| Tagged district absent from the mapping | `653785b` | `0bf7c8d` | The combined address suites failed 39 assertions. |
| Publication scan without a denylist | `3d817a6` | `f877cb8` | Three check-script fixtures failed. |

## Submission review follow-up

Grace scoped the work to the independent review's three address counterexamples and unreachable evidence references. Codex added the exact inputs to both parser suites and verified the failures before editing the parser. The test-only commit `5d9b39b` failed nine assertions. Its direct child `08466b1` passed the same 28 tests and 1,611 assertions. The parsers share tag recognition, and the deterministic parser compares mapped identities before declaring a conflict. The [candidate verification](reproduce.md#candidate-verification) records the run from a fresh clone of the corrected revision.

## Still to add

- **Participant verification.** The four participant calculations for pricing, merger compatibility, rejection precedence and duplicate replay are pending presentation preparation.
- **Human readability check.** Run the rule-representation blind-read check with a human reader to replace the self-judged model run in [rule-representation-comparison.md](experiments/rule-representation-comparison.md).
- **Split-delivery decisions.** The split stays a flag in the demo (confirmed by Thomas on 2026-12-11). If the split is ever built, its trigger, the transfer buffer, and what happens when a destination hub is full are still open for the team (see [split linehaul and last mile](extensions/split-linehaul-last-mile.md)).
- **Demo-day log.** Record how the team uses AI during the 10-minute live rule change at the presentation.
