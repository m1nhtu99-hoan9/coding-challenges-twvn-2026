# Leaderboard: Coding Challenge #4 — All 5 Submissions Reviewed

## Summary Table

The total scores below combine the submission review (70 points max), presentation (30 points max), bonus points (up to 5 for TDD and up to 10 for creative extensions, 15 points max), and additional points for Junior Demo + Good Question and Answer. Every team received the same presentation score of 25 because there was not enough time for all teams to present their solutions to others.

| Rank | Team | Submission review (70) | Presentation (30) | Bonus points (15) | Junior Demo + Good Q&A | Total score |
|------|------|-----------------------:|------------------:|------------------:|-----------------------:|------------:|
| 1 | last_minute — Thomas Hoang & Grace Phan (`last_minute`) | 69 | 25 | +9 (TDD +5, Creative +4) | +11 | 114 |
| 2 | Last Man Standing — Dino (`last-man-standing`) | 68 | 25 | +13 (TDD +5, Creative +8) | +2 | 108 |
| 3 | Whatever — Quy Thai, Jessica & Aden (`whatever`) | 68 | 25 | +8 (TDD +5, Creative +3) | +6 | 107 |
| 4 | All You Need Are Types — Huy Nguyen (`all-you-need-are-types`) | 59 | 25 | +1 (TDD 0, Creative +1) | +3 | 88 |
| 5 | Johnny — Johnny Pham (`johnny`) | 45 | 25 | +6 (TDD 0, Creative +6) | 0 | 76 |

`last_minute` leads overall (`114`) with both the highest submission review score (`69 / 70`) and the highest Junior Demo + Good Q&A score (`+11`). `Last Man Standing` earned the top TDD + Creative bonus (`+13 / 15`), and `All You Need Are Types` recorded the fastest 1,000,000-order runtime (`2.41 s`).

---

## Submission Review Score Breakdown by Category

The seven review categories total 70 points. Presentation (30 points max; 25 awarded equally to all teams), TDD and Creative bonus points (up to 15), and Junior Demo + Good Q&A points are shown below to arrive at the final total.

| Category (Max) | last_minute | Last Man Standing | Whatever | All You Need Are Types | Johnny |
|----------------|------------:|------------------:|---------:|-----------------------:|-------:|
| Correct results on judges' scenarios (18) | 18 | 18 | 18 | 18 | 4 |
| Pricing model design (8) | 8 | 7 | 7 | 8 | 6 |
| Temporal design (8) | 8 | 8 | 8 | 7 | 7 |
| Service design (8) | 8 | 7 | 7 | 6 | 5 |
| Working with AI (7) | 7 | 7 | 7 | 2 | 6 |
| Tests & Reliability (10) | 9 | 10 | 10 | 9 | 8 |
| Documentation & Communication (11) | 11 | 11 | 11 | 9 | 9 |
| **Submission Total (70)** | **69** | **68** | **68** | **59** | **45** |
| Presentation (30) | 25 | 25 | 25 | 25 | 25 |
| Bonus: TDD (5) | 5 | 5 | 5 | 0 | 0 |
| Bonus: Creative (10) | 4 | 8 | 3 | 1 | 6 |
| Junior Demo + Good Q&A | 11 | 2 | 6 | 3 | 0 |
| **Total Score** | **114** | **108** | **107** | **88** | **76** |

---

## 1. last_minute (`last_minute`) — 114 total (69 submission + 25 presentation + 9 bonus + 11 Junior Demo & Q&A)

**Authors:** Thomas Hoang & Grace Phan · **PR:** [#27](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/27)  
**Tech stack:** Clojure, JVM (`mise`), Babashka (`bb`), Python NLP extension.

**Submission review summary:** last_minute finished first overall (`114`), combining the highest submission score in the cohort (`69 / 70`) with the top Junior Demo + Good Q&A score (`+11`). It achieved full marks in six of seven categories—the only submission to score 100% simultaneously in Judges' scenarios, Pricing, Temporal, Service, Working with AI, and Documentation. It is also the only engine that flushes every line immediately on an open pipe and handles both huge-weight probes cleanly, while completing 1,000,000 orders in 8.70 seconds (including JVM startup).

**Key strengths:**
- True streaming I/O: only engine to respond immediately on an open pipe while still finishing 1,000,000 orders in 8.70 s.
- Exact numeric handling: both `10^30` and 400-digit weights return `TOO_HEAVY` without overflowing or crashing.
- Disciplined TDD (`+5` from 21 verified test-first commit pairs) and automated docs verification across 76 documents.
- Creative extensions (`+4`): messy-address reader (`+3`) plus GraphHopper routing, capacity-hold HTTP server, and vehicle-fit boards (`+1`).

**Key risks:**
- Required-case tests (full hub, compatibility, duplicates) call a test-only `quote-orders-pure` copy of dispatch rather than the production dispatcher (`−1` Tests).
- ~3,860 lines of extensions (`C/ext/`) sit alongside `core/` and `shell/`, adding browsing noise.
- `run.sh` downloads Java/Clojure via `mise` on first run without documenting a plain offline `java -jar` fallback.

[Full review](last_minute-2026-12-24.md)

---

## 2. Last Man Standing (`last-man-standing`) — 108 total (68 submission + 25 presentation + 13 bonus + 2 Junior Demo & Q&A)

**Author:** Dino · **PR:** [#28](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/28)  
**Tech stack:** TypeScript, Vitest, OSM/OSRM road-map tooling, offline-evaluated messy-address reader.

**Submission review summary:** Last Man Standing finished second overall (`108`) with the top TDD + Creative bonus (`+13 / 15`) and the smallest, cleanest core in the cohort (623 lines in `src/`). The engine matched 176/176 judge scenarios, 32/32 brief checks, and 1,000,000 sale-day orders in 2.74 seconds, earning full marks in five of seven categories plus verified red-to-green TDD history and two working creative extensions. Only 2 points were lost across the entire submission.

**Key strengths:**
- Minimal one-file-per-concern core where every change card stays localized to a single place.
- Perfect 176/176 scenario accuracy and 2.74 s runtime on 1,000,000 orders.
- Full marks in Temporal, Working with AI, Tests & Reliability (99 passing tests and strict `make gate`), and Documentation.
- Top bonus score (`+13 / 15`): verified TDD commit pairs (`+5`), OSRM-backed 63-province road map (`+4`), and offline-evaluated messy-address reader (`+4`).

**Key risks:**
- Output is buffered in chunks of 10,000 lines, so an open-pipe caller receives 0 bytes for a single order until EOF.
- A 400-digit integer weight overflows `JSON.parse` to `Infinity` and returns `BAD_WEIGHT` instead of `TOO_HEAVY`.
- `scripts/gate/run.sh` reads `.gate/vitest.json` without directly checking Vitest's exit status.

[Full review](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/blob/main/coding-challenge-4/last-man-standing-2026-12-24.md)

---

## 3. Whatever (`whatever`) — 107 total (68 submission + 25 presentation + 8 bonus + 6 Junior Demo & Q&A)

**Authors:** Quy Thai, Jessica & Aden · **PR:** [#26](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/26)  
**Tech stack:** TypeScript, modular folder-per-concern architecture, isolated LLM address parser.

**Submission review summary:** Whatever matched 176/176 judge scenarios, 32/32 brief checks, and 1,000,000 sale-day orders in 4.64 seconds, earning full marks in five of seven categories alongside a verified `+5` TDD bonus, `+3` creative bonus, and `+6` for Junior Demo + Good Q&A. Its AI log stands out for documenting a real mistake (`1.1 + 2.2`) that reproduces cleanly in git history. Only 2 points were lost across the entire submission.

**Key strengths:**
- Clean folder-per-concern layout (`core`, `pricing`, `merger`, `distance`, `dispatch`, `service`) with 378 unit and 23 integration tests all passing.
- Full marks in Temporal (`boardOn<T>`), Working with AI, Tests & Reliability, and Documentation.
- Verified TDD discipline (`+5` across 14 test-first commit pairs) and cleanly isolated `llm-address-parser/` with 116 passing unit tests (`+3`).

**Key risks:**
- Output is buffered in chunks of 1,000 lines, blocking open-pipe single-order responses until EOF.
- A 400-digit integer weight overflows `JSON.parse` to `Infinity` and returns `BAD_WEIGHT` instead of `TOO_HEAVY`.
- Minor defensive polish: `normalise()` throws on a `null` province, and capacity keys omit vehicle type.

[Full review](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/blob/main/coding-challenge-4/whatever-2026-12-24.md)

---

## 4. All You Need Are Types (`all-you-need-are-types`) — 88 total (59 submission + 25 presentation + 1 bonus + 3 Junior Demo & Q&A)

**Author:** Huy Nguyen · **PR:** [#24 ("quote-engine-rs")](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/24)  
**Tech stack:** Rust, Cargo (`clippy`, `rustfmt`), browser WASM build (`quote-wasm/`) with Playwright tests.

**Submission review summary:** All You Need Are Types delivered the strongest type design (`Grams`, `Dong`, and typed pipeline stages) and the fastest 1,000,000-order runtime in the cohort (2.41 seconds), matching 176/176 judge scenarios and 32/32 brief checks with zero lint or test warnings. Most lost points (7 of 11) stem from missing AI documentation and an unlinked `DESIGN.md` rather than core engine defects.

**Key strengths:**
- Fastest runtime in the cohort: 1,000,000 orders processed in 2.41 seconds with 100% accuracy.
- Standout type-safe pipeline (`Order` → `Checked` → `Routed` → `Fitted` → `Priced` → `Quote`) earning full marks in Pricing (`8 / 8`).
- Clean Rust quality gates (`cargo test --release`, `cargo clippy --all-targets -- -D warnings`, `cargo fmt --check`) and a browser WASM bonus (`+1`).

**Key risks:**
- Missing AI documentation (no retained instruction files, role breakdown, checks, or mistake story) and `README.md` does not link `DESIGN.md` (`−7` across AI and Documentation).
- Pre-merger truck orders that slip past the merger date resolve their hub from the new province's region instead of the order-date region (`−1` Temporal).
- `BufWriter` does not flush stdout per line, and overflowing huge weights (`10^30` / 400 digits) cause the CLI to exit with status `1` (`−2` Service).
- Missing automated test for compatibility rule 1 (`−1` Tests); no test-first commit pairs for TDD bonus.

[Full review](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/blob/main/coding-challenge-4/all-you-need-are-types-2026-12-24.md)

---

## 5. Johnny (`johnny`) — 76 total (45 submission + 25 presentation + 6 bonus + 0 Junior Demo & Q&A)

**Author:** Johnny Pham · **PR:** [#25](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/25)  
**Tech stack:** Go, `net/http` (`cmd/web/`), 63-province Vietnam dataset (`data-vn/`), Gemini LLM address parser, live fuel-price sync.

**Submission review summary:** Johnny's core engine logic is solid—when the published `fees.json` and `capacity.json` are translated to the team's custom JSON layout, the unmodified binary passes 176/176 judge scenarios, 32/32 brief checks, and 1,000,000 orders in 4.42 seconds with zero differences. However, on the published judge data layout, 134 of 176 lines failed because missing keys silently defaulted to zero, costing 14 points in Judges' scenarios.

**Key strengths:**
- Proven core pricing, normalization, and all-pairs routing engine once inputs match its expected schema (`4.05 s`–`4.42 s` for 1M orders).
- Clean Go package boundaries (`data`, `pricing`, `normalize`, `dispatch`, `engine`, `fuelsync`) with a shared `NewBoardLookup`.
- Second-highest creative bonus (`+6 / 10`): 63-province Vietnam dataset (`+2`), LLM address parser (`+3`), and live fuel-price sync (`+1`).

**Key risks:**
- Loader expects custom `fees.json` and `capacity.json` layouts and silently defaults missing published keys to `0`, failing 134/176 judge scenarios (`−14` Judges, `−1` Tests).
- Startup calls `fuelsync.SyncIfStale` inside `cmd/engine/main.go`, reading the system clock, hitting `webgia.com`, and mutating `fuel-prices.json` (`−1` Temporal).
- Hard-coded vehicle per lane and `float64` overflow on 400-digit weights (`−2` Pricing); buffered stdout, `(hub_id, date)` sharding, and 1 MiB `bufio.Scanner` line cap (`−3` Service).
- `make verify` fails at head due to a fuel-file mismatch in `data-vn/`, 8 files fail `gofmt`, and `README.md` contains contradictions (`−4` across Tests, AI, and Documentation); squashed single commit prevented TDD verification.

[Full review](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/blob/main/coding-challenge-4/johnny-2026-12-24.md)

---
