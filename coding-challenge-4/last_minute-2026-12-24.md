# Coding Challenge 4 — Score & Feedback for last_minute

**Authors:** Thomas Hoang & Grace Phan · **PR:** [#27](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/27) · **Date:** 2026-12-24  
**Full technical report:** [last_minute-2026-12-24.md](../last_minute-2026-12-24.md)

> **Final Score: `78 / 85`**  
> Submission: **`69 / 70`** · Bonus: **`+9 / 15`** (TDD `+5`, Creative `+4`)

---

## At a Glance

**Highest submission score in the cohort (`69 / 70`)!** Your Clojure engine is the **only submission** to earn full marks in **Judges' scenarios, Pricing, Temporal, Service, Working with AI, and Documentation** all at once. It is also the only engine that flushes every line immediately on an open pipe *and* handles both huge-weight probes cleanly. Just **1 point** was lost in the entire submission!

---

## Scorecard

| Category | Score | Max | Status | Quick Summary |
| --- | ---: | ---: | :---: | --- |
| Correct results on judges' scenarios | **18** | 18 | ✅ | Perfect 176/176 matches and 32/32 brief checks. |
| Pricing model design | **8** | 8 | ✅ | Pure stages, schema-checked values, and the only team matching both huge-weight probes. |
| Temporal design | **8** | 8 | ✅ | Shared `board-on-or-before`, pure `core/`, zero clock/network calls. |
| Service design | **8** | 8 | ✅ | Only engine that flushes every quote immediately on an open pipe; 8.70 s for 1M orders. |
| Working with AI | **7** | 7 | ✅ | `AGENTS.md`, AI briefs, numbered mistakes, and verified exponent-token claim. |
| Tests & Reliability | **9** | 10 | 🟡 | Strong gates and 1,220 assertions; −1 because required-case tests call a test-only copy of dispatch. |
| Documentation & Communication | **11** | 11 | ✅ | Thorough README, architecture, merger/scale notes, honest limits, passing docs check. |
| **Submission Total** | **69** | **70** | | |
| Bonus Points | **+9** | 15 | | TDD `+5` · Creative `+4` (messy-address reader `+3`, extra extensions `+1`). |
| **Total Score** | **78** | **85** | | |

---

## What You Did Great

- **Near-perfect submission (`69 / 70`):** Full marks in 6 of 7 categories—Pricing (`8/8`), Temporal (`8/8`), Service (`8/8`), Working with AI (`7/7`), Documentation (`11/11`), and Judges' scenarios (`18/18`).
- **True streaming behavior:** The only team whose engine answered an open-pipe order immediately (`233 bytes` with stdin still open) while still finishing 1,000,000 orders in **8.70 s** (including JVM startup).
- **Exact numeric handling:** Handled both `10^30` and 400-digit weights as `TOO_HEAVY` without overflowing or crashing.
- **Disciplined TDD & docs:** 21 test-only → code commit pairs verified (`+5` TDD bonus) and an automated docs check covering 76 documents.

---

## Where Points Were Lost (and How to Fix Them)

### 1. Required-case tests call a test-only copy of dispatch (−1 Tests & Reliability)
- **What happened:** Your full-hub, compatibility, and duplicate tests (`test/last_minute/coding_challenge_4/routes_dispatch_and_compat_test.clj:75, 104, 114, 135-137`) call `quote-orders-pure` (`C/core/dispatch.clj:163-195`), which duplicates the booking loop and promised-date logic of the production dispatcher (`:91-154`, promise at `:126`). A bug or live change (like a Sunday promised-date rule) in the production path could slip past those tests.
- **How to fix it:** Point those tests directly at the production dispatcher—or make `quote-orders-pure` delegate to the exact same shared booking/promise functions.

---

## Bonus Points (`+9 / 15`)

- **TDD (`+5 / 5`):** 21 test-only → code commit pairs found; both sampled pairs failed on the test commit (`773649c`, `bca2e40`) and passed on the next commit (`0c8d5a6`, `86d4794`).
- **Creative (`+4 / 10`):**
  - **`+3`** — Messy-address reader (`C/ext/address_nlp.clj` + eval set), cleanly outside the judged path with passing unit tests (Python model path not run offline).
  - **`+1`** — Additional non-§3.3 extensions (GraphHopper routing, capacity-hold HTTP server, vehicle-fit boards) kept under `bb ext:*`.

---

## Good-to-Know Notes (No Points Lost)

- Large extensions (~3,860 lines in `C/ext/`) sit next to `core/` and `shell/`—moving them to a separate folder or branch makes the judged code easier to browse.
- `run.sh` downloads Java/Clojure via `mise` on first run; documenting a plain `java -jar` offline fallback is handy.
- Rejecting `1000.00000000000000001` as `BAD_WEIGHT` actually follows the literal wording of the brief (zero points lost).

---

## Top Next Steps (by Point Impact)

1. **Point the required-case tests at the production dispatcher** (recovers the **1 lost point** for a **70 / 70** submission!).
2. **Move `C/ext/` extensions out of the core source tree** (cleaner repo navigation).
