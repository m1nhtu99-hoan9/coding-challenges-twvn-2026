# Coding Challenge 4 — Score & Feedback for All You Need Are Types

**Author:** Huy Nguyen · **PR:** [#24 ("quote-engine-rs")](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/24) · **Date:** 2026-12-24  
**Full technical report:** [all-you-need-are-types-2026-12-24.md](../all-you-need-are-types-2026-12-24.md)

> **Final Score: `60 / 85`**  
> Submission: **`59 / 70`** · Bonus: **`+1 / 15`** (TDD `0`, Creative `+1`)

---

## At a Glance

Awesome engineering work! Your Rust engine has the **strongest type design** and the **fastest 1,000,000-order runtime (2.41 s)** in the cohort, and it nailed **176 / 176** judge scenarios plus all **32 / 32** brief checks with zero lint or test warnings. Most of the points left on the table aren't in your engine at all—6 of the 11 lost points come from missing AI documentation and not linking `DESIGN.md` from the README.

---

## Scorecard

| Category | Score | Max | Status | Quick Summary |
| --- | ---: | ---: | :---: | --- |
| Correct results on judges' scenarios | **18** | 18 | ✅ | Perfect 176/176 matches and 32/32 brief checks. |
| Pricing model design | **8** | 8 | ✅ | Strong domain types (`Grams`, `Dong`), typed stages, clean normalization and routing. |
| Temporal design | **7** | 8 | 🟡 | Clean `StepFunction` lookup and no clock reads; −1 for slipping old truck orders. |
| Service design | **6** | 8 | 🟡 | Fastest run (2.41 s) and clean replay; −1 for buffered output, −1 (minor) for huge-weight stop. |
| Working with AI | **2** | 7 | 🟠 | Tool is named in README, but instructions, roles, checks, and a mistake story are missing. |
| Tests & Reliability | **9** | 10 | 🟡 | 42 passing tests and green Rust gates; −1 for missing a compatibility rule 1 test. |
| Documentation & Communication | **9** | 11 | 🟡 | Good commands and `DESIGN.md`; −2 because README doesn't link `DESIGN.md` or include an AI account. |
| **Submission Total** | **59** | **70** | | |
| Bonus Points | **+1** | 15 | | TDD `0` · Creative `+1` (browser WASM build). |
| **Total Score** | **60** | **85** | | |

---

## What You Did Great

- **Perfect correctness:** 176/176 judge scenarios, 32/32 brief-checker groups, and 1,000,000/1,000,000 sale-day orders matched the reference.
- **Fastest in the cohort:** Processed 1,000,000 orders in **2.41 seconds**.
- **Standout type safety:** Modeling `Grams`, `Dong`, and typed pipeline stages (`Order` → `Checked` → `Routed` → `Fitted` → `Priced` → `Quote`) earned full credit in Pricing (`8/8`) and kept every change card localized to a single place.
- **Squeaky-clean gates:** `cargo test --release`, `cargo clippy --all-targets -- -D warnings`, and `cargo fmt --check` all passed cleanly.

---

## Where Points Were Lost (and How to Fix Them)

### 1. Missing AI account and design link (−5 Working with AI, −2 Documentation)
- **What happened:** `README.md:59` only says `"AI tools used: Claude Code"` with no retained instruction files, role breakdown, verification checks, or mistake story. Also, your architecture and scale answers live in `coding-challenge-4/DESIGN.md`, which `README.md` never links or summarizes.
- **How to fix it:** Keep your AI instruction files in the repo, add a short "Working with AI" section to `README.md` (inputs, human vs. AI roles, checks run, and one real mistake caught), and link + summarize `DESIGN.md` in `README.md`.

### 2. Slipping old truck orders use the wrong region's hub (−1 Temporal)
- **What happened:** When a pre-merger truck order slips past the merger date and its province changed regions, the engine looks up the hub from `origin.new` (`quote-core/src/dispatch.rs:48-52`, `hub.rs:29-34`), sending it to the new province's region instead of the order-date region.
- **How to fix it:** Keep the order-date region for trucks and only switch motorbike hubs to the new province after the merger.

### 3. Single orders wait in the output buffer (−1 Service)
- **What happened:** On an open pipe, sending one order returns 0 bytes until stdin closes because `BufWriter` (`quote-cli/src/main.rs:46`) isn't flushed per line.
- **How to fix it:** Flush stdout after writing each response line (or when input pauses).

### 4. Huge weights stop the entire run (−1 minor Service)
- **What happened:** On a weight like `10^30` or 400 digits, the engine rejects the line because it overflows 64 bits, and the CLI exits with status `1` (`quote-cli/src/main.rs:55-57`), dropping all subsequent orders.
- **How to fix it:** Return `TOO_HEAVY` for overflowing whole-number weights and continue processing the stream.

### 5. Missing test for compatibility rule 1 (−1 Tests & Reliability)
- **What happened:** No test verifies that a pre-merger order keeps its exact price with and without `mapping.csv` (`quote-core/src/dispatch.rs:197` checks pickup dates only).
- **How to fix it:** Add a test comparing a pre-merger quote with and without `mapping.csv`.

---

## Bonus Points (`+1 / 15`)

- **TDD (`0 / 5`):** Across 66 commits, tests and code were committed together rather than in failing-test → passing-code commit pairs.
- **Creative (`+1 / 10`):** Awarded `+1` for the browser WASM build (`quote-wasm/` with Playwright tests) kept cleanly outside the judged path.

---

## Good-to-Know Notes (No Points Lost)

- A `null` province or fractional kg capacity (e.g., `1.5 kg`) stops the run (advisory only—outside the brief's input guarantees).
- `coding-challenge-4/DESIGN.md` still mentions older Dijkstra / `confirm()` names instead of Floyd-Warshall / `book`.
- The `sqlite` feature is enabled by default in `quote-service/Cargo.toml:20`; making in-memory the default keeps the judged path leaner.

---

## Top Next Steps (by Point Impact)

1. **Add the AI account + link `DESIGN.md` in `README.md`** (recovers up to **7 points**).
2. **Keep the order-date region for slipping truck orders** (**+1 point**).
3. **Flush stdout per line & handle huge weights without exiting** (**+2 points**).
4. **Add a compatibility rule 1 pricing test** (**+1 point**).
