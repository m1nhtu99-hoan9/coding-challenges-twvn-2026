# Coding Challenge 4 — Score & Feedback for Last Man Standing

**Author:** Dino · **PR:** [#28](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/28) · **Date:** 2026-12-24  
**Full technical report:** [last-man-standing-2026-12-24.md](../last-man-standing-2026-12-24.md)

> **Final Score: `81 / 85`**  
> Submission: **`68 / 70`** · Bonus: **`+13 / 15`** (TDD `+5`, Creative `+8`)

---

## At a Glance

**Highest total score in the cohort!** You built the **smallest, cleanest core (623 lines)** in TypeScript, nailed **176 / 176** judge scenarios and **1,000,000** orders in **2.74 seconds**, earned full marks in **five of seven** categories, and backed it up with verified TDD history and two offline-working creative extras. Only **2 points** were lost across the entire submission!

---

## Scorecard

| Category | Score | Max | Status | Quick Summary |
| --- | ---: | ---: | :---: | --- |
| Correct results on judges' scenarios | **18** | 18 | ✅ | Perfect 176/176 matches and 32/32 brief checks. |
| Pricing model design | **7** | 8 | 🟡 | Clean, data-driven steps and normalizer; −1 (minor) for a 400-digit weight. |
| Temporal design | **8** | 8 | ✅ | Shared `ruleActive`/`latestOnOrBefore`, pickup-day hub, zero clock/network calls. |
| Service design | **7** | 8 | 🟡 | Blazing fast (2.74 s) and clean booking keys; −1 for buffering output up to 10,000 lines. |
| Working with AI | **7** | 7 | ✅ | `AGENTS.md`, `CLAUDE.md`, agent roles, hooks, 8 logged mistakes, verified claims. |
| Tests & Reliability | **10** | 10 | ✅ | Tagged tests for every required case; 99 tests and strict `make gate` all green. |
| Documentation & Communication | **11** | 11 | ✅ | Clear commands, diagram, merger table, solid scale answer, complete AI account. |
| **Submission Total** | **68** | **70** | | |
| Bonus Points | **+13** | 15 | | TDD `+5` · Creative `+8` (63-province road map `+4`, messy-address reader `+4`). |
| **Total Score** | **81** | **85** | | |

---

## What You Did Great

- **Minimal, crystal-clear core:** Only 623 lines in `src/`, one file per concern, and every change card touches a single place in the judged path.
- **Perfect accuracy & speed:** 176/176 scenarios, 32/32 brief checks, and 1,000,000 orders in **2.74 s** with zero differences from the reference.
- **Full marks in Temporal, AI, Tests, and Docs:** Your strict `make gate`, verified AI mistake log, and clean documentation hit 100% in all four categories.
- **Top bonus score (`+13 / 15`):** Real red-to-green TDD commit pairs (`+5`), an OSRM-backed 63-province road map verified against `ref.py` (`+4`), and an offline-evaluated messy-address reader (`+4`).

---

## Where Points Were Lost (and How to Fix Them)

### 1. Output is buffered until 10,000 lines or EOF (−1 Service)
- **What happened:** On an open pipe, sending a single order returns 0 bytes until input closes because quotes are batched in chunks of 10,000 (`src/main.ts:15-16, 43-46`).
- **How to fix it:** Write each quote to stdout as soon as it is ready (so interactive/streaming callers get immediate answers).

### 2. A 400-digit weight is rejected as `BAD_WEIGHT` (−1 minor Pricing)
- **What happened:** `JSON.parse` turns a 400-digit integer into `Infinity`, which fails `Number.isInteger` (`src/input.ts:7`) and returns `BAD_WEIGHT` instead of `TOO_HEAVY`.
- **How to fix it:** Detect overflowing whole-number integer literals before or during parsing and treat them as valid whole numbers (which then reject cleanly as `TOO_HEAVY`).

---

## Bonus Points (`+13 / 15`)

- **TDD (`+5 / 5`):** 10 test-only → code commit pairs found; both sampled pairs failed on the test commit (`8074f55`, `af78b1f`) and passed on the next commit (`4594692`, `3db9aa4`).
- **Creative (`+8 / 10`):**
  - **`+4`** — Own 63-province road map (`tools/roads/roads.json`, 250 roads via OSM/OSRM): 6 post-road-rule orders matched `ref.py` identically.
  - **`+4`** — Messy-address reader (`address-llm/`, gated behind `--recheck`): `make eval-address` ran offline on 103 messy addresses with 59.2% full matches and 0 wrong accepts.

---

## Good-to-Know Notes (No Points Lost)

- `scripts/gate/run.sh:25-29` reads `.gate/vitest.json` if present without checking Vitest's exit status—deleting the report before running and requiring exit `0` makes the gate even safer.
- `address-llm/src/fold.ts:26-27` duplicates the prefix list from `src/names.ts:5` (outside the judged path).
- One cell at `docs/ai-log.md:21` still says `"TODO human"`.
- `"Q . 1"` and a blank-spaces district differed on ambiguous brief wording (advisory only).

---

## Top Next Steps (by Point Impact)

1. **Write each quote immediately instead of batching 10,000 lines** (**+1 point**).
2. **Treat overflowing integer weights as whole numbers (`TOO_HEAVY`)** (**+1 point**).
3. **Check Vitest's exit code directly in `scripts/gate/run.sh`** (quick reliability polish).
