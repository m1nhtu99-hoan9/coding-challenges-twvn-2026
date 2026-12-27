> **Personal archive of coding challenge 4.** This fork keeps the [`last_minute` team's solution](coding-challenge-4/last_minute/README.md) and what Thomas learned while building it. For the challenge itself, go to the [official repository](https://github.com/twvn-dev-community-coding-challenge/coding-challenges).
>
> - **Judged version:** commit [`05ed437`](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/27/commits/05ed4379), submitted as [PR #27](https://github.com/twvn-dev-community-coding-challenge/coding-challenges/pull/27). Later commits are fixes and learning. The judges did not score them.
> - **Not maintained:** do not use this code in production.
> - **Not our work:** the folders for challenges 1 to 3, and the rest of this page, come from the organisers' repository.

---

# Coding Challenge 2026

Welcome to the TWVN Coding Challenge! Whether you're a seasoned developer or just starting your journey, this event is designed for **YOU**. This is a safe, fun space to experiment with new technologies, learn from your peers, and grow your skills — all while having a great time!

> **New to coding challenges?** Don't worry! We welcome all skill levels. Partial solutions, learning attempts, and "I tried something new" are all celebrated here.

---

## 📋 Table of Contents

1. [🌟 Why Join?](#why-join)
2. [🚀 Quick Start: How to Join](#quick-start-how-to-join)
3. [📏 Rules & Guidelines](#rules--guidelines)
4. [📤 How to Submit Your Code](#how-to-submit-your-code)
5. [🏆 Scoring, Leaderboard & Prizes](#scoring-leaderboard--prizes)
6. [🎤 Demo Day](#demo-day)
7. [💡 Tips for First-Timers](#tips-for-first-timers)
8. [❓ FAQ](#faq)
9. [💬 Communication & Contact](#communication--contact)

---

<a id="why-join"></a>

## 🌟 Why Join?

- 🚀 **Learn by doing** — Try that framework or pattern you've been curious about
- 🤝 **Connect with peers** — Work with people across teams you might not meet otherwise
- 🏆 **Build confidence** — No pressure, just growth and friendly competition
- 🎉 **Have fun** — Seriously, this is meant to be enjoyable!

### What You'll Get

- A chance to present to the dev community on Demo Day
- **Team vouchers** for 1st, 2nd, and 3rd place at **each** coding challenge
- **Season Champion** — highest Season Score wins a **Mac mini M4** at the end of the season

---

<a id="quick-start-how-to-join"></a>

## 🚀 Quick Start: How to Join

| Step                  | What to Do                                                                                                                                |
| --------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| **1. Register**       | Drop a message in `#VietnamDevCommunity` ([join here](https://chat.google.com/room/AAAAm0xrYkU?cls=7))                                  |
| **2. Form a Team**    | Join solo, form a team of 2-3 people, or ask in the channel for teammates                                                                 |
| **3. Attend Kickoff** | Get the challenge brief, repo access, and timeline                                                                                        |
| **4. Code & Learn**   | Spend 2-3 hours/week coding. Ask questions in the channel anytime                                                                         |
| **5. Submit**         | Fork the repo, implement in your fork, then open a Pull Request back to the official repo (see [How to Submit](#how-to-submit-your-code)) |
| **6. Present**        | Demo your solution on Demo Day and celebrate!                                                                                             |

---

<a id="rules--guidelines"></a>

## 📏 Rules & Guidelines

### 👥 Teams

- **Solo or teams of 1-3** — your choice
- **Pairing encouraged:** mix experience levels
- Rotate pairs every challenge for variety

### ⏱️ Time Commitment

- **2-3 hours per week** over a 2 week coding period
- Partial solutions are welcome — "good enough" beats "perfect"

### ✅ What's Allowed

| ✅ Allowed                                                    | ❌ Not Allowed                  |
| ------------------------------------------------------------- | ------------------------------- |
| Any language/framework (unless specified)                     | Client data or proprietary code |
| AI tools (Copilot, ChatGPT, Cursor) — **bonus if documented** | Over-engineering beyond scope   |
| Open-source libraries                                         |                                 |

---

<a id="how-to-submit-your-code"></a>

## 📤 How to Submit Your Code

You submit using a **fork-based workflow**:

1. The organizers create **one official challenge repository**.
2. Teams **fork** it and implement the solution in their own fork.
3. Teams submit by opening a **Pull Request back to the official repo**.

Follow the steps below in order.

### 🍴 Step 1: Fork the Official Repository

- Fork the official repo to your own GitHub account/org.
- All your work happens in your fork (not in the official repo).

### 💻 Step 2: Clone Your Fork

- Clone your fork locally.
- Add the upstream remote (optional but recommended) so you can pull updates.

### 🔀 Step 3: Create Your Working Branch (Recommended)

Avoid committing directly to your fork's `main`. Create a working branch right after you clone.

**Branch naming format (keep this):**

```
coding-challenge-{number}/<your-team-name>
```

**Examples:** `coding-challenge-1/rustaceans`, `coding-challenge-1/stevelam`

### 📁 Step 4: Add Your Code to Your Team Folder

Place **all** your code under your team's dedicated folder:

```
coding-challenge-{number}/<your-team-name>/
```

**Examples:**

- `coding-challenge-1/rustaceans/` — Team folder for the Rustaceans team
- `coding-challenge-1/stevelam/` — Individual folder for Steve Lam

**Your folder should contain:**

- All source code
- `README.md` (use the template below)
- Tests
- Any configuration files

#### README Template (for your team folder)

```markdown
# [Your Team Name] - [Challenge Name]

## Team Members

- Developer 1 (role/team)
- Developer 2 (role/team)

## How to Run

[Step-by-step instructions]

## Approach

[Brief explanation of your solution]

## Design Decisions

- Why did you choose this tech stack?
- What trade-offs did you make?
- What patterns did you use?

## Challenges Faced

[What was hard? How did you overcome it?]

## What We Learned

[New skills, technologies, or insights]

## With More Time, We Would...

[Nice-to-haves you didn't implement]

## AI Tools Used (if any)

[Which tools? How did they help?]
```

### 🔃 Step 5: Open a Pull Request to the Official Repo (Required) ⚠️

**Your PR is your official submission.** This is mandatory when possible.

> ⏰ **Important — Timing of your PR:**
>
> - **Keep your fork private (or simply don't open the PR) until the Deadline.** While you're working, there's no need to expose your solution to other participants.
> - **Open your PR back to the official repo _after_ the Deadline**, from your fork. Because every team opens their PR after the cutoff, you don't have to worry about anyone seeing your ideas and copying them before they submit.
> - **Only commits made _before_ the Deadline will be counted.** Any commits pushed after the Deadline will be ignored during scoring — even if they land on your branch before the PR is opened. Make sure your final commit is in before the cutoff.

1. **Before the Deadline:** Finish your work and push your final commits to **your fork**. Any commits after the Deadline will not be counted.
2. **After the Deadline:** Make your fork public (if it wasn't already) and open a Pull Request from `your-fork:your-branch` into `official-repo:main`.
3. Fill out the PR description using the template below
4. Request review from the challenge organizers or mentors
5. **Do not merge** — Organizers will review and score all PRs after Demo Day

**Fallback (only if PR is not possible):** Share the link to your fork (and the branch) with the organizers after the Deadline.

**PR Title Format:**

```
[Challenge #X] Team Name - Brief Solution Description
```

**PR Description Template:**

```markdown
## Team Information

- **Team Name**: [Your Team Name]
- **Members**:
  - [Name 1] - [Role/Team]
  - [Name 2] - [Role/Team]

## Solution Overview

[Brief description of your approach - 2-3 sentences]

## Key Design Decisions

- [Decision 1 and why]
- [Decision 2 and why]
- [Design patterns used]

## Technologies & Tools

- Language/Framework: [e.g., Python, Node.js, Rust]
- Key Libraries: [List main dependencies]
- AI Tools Used: [e.g., GitHub Copilot, ChatGPT - if any]

## How to Run

[Step-by-step instructions to run your code]

## How to Test

[Instructions to run tests if available]

## Trade-offs & Limitations

[What you optimized for and what was sacrificed]

## With More Time, We Would...

[Features or improvements you'd add]
```

---

<a id="scoring-leaderboard--prizes"></a>

## 🏆 Scoring, Leaderboard & Prizes

> **TL;DR** — Each challenge is scored out of 100 (+ bonus). Points are tracked per individual across each season of **four** coding challenges; your **Season Score** uses your **top three** challenge scores only. The highest Season Score wins the **Special Prize** (Mac mini M4). **Teams** placing 1st, 2nd, and 3rd at each challenge still receive **vouchers** for that round.

> ⚠️ **Top misunderstanding about the scoring principle**
>
> A submission that fully satisfies the **required Acceptance Criteria (ACs)** should score higher than one that follows best practices and clean-code principles but misses important requirements.

### How Points Work for Teams vs Individuals

| Model            | How It Works                                                                                               |
| ---------------- | ---------------------------------------------------------------------------------------------------------- |
| **Individual**   | You code alone. Your score goes directly to your profile.                                                  |
| **Team (max 3)** | The team is graded as one unit. Every member receives the full team score. Bonus points apply to everyone. |

All points are tracked **per individual** for the leaderboard, regardless of whether you join solo or in a team.

---

### Per-Challenge Scoring (Max 100 + Bonus)

#### A. Core Execution & Design — 70 Points

This evaluates the functional correctness and architectural quality of your submission. Each challenge defines its own detailed breakdown within this block (see the specific challenge document).

#### B. Tests & Reliability — 15 Points

| Criteria                                                    | Points |
| ----------------------------------------------------------- | ------ |
| **Coverage** — Tests covering the core logic                | 10     |
| **Resilience** — Tests for edge cases, errors, empty states | 5      |

#### C. Documentation & Communication — 15 Points

| Criteria                                                         | Points |
| ---------------------------------------------------------------- | ------ |
| **README** — Clear setup instructions and trade-off explanations | 5      |
| **Presentation** — Ability to explain _why_ decisions were made  | 10     |

---

### Bonus Points (Up to +25)

These let you exceed 100 and are the fast track to winning the Special Prize.

| Bonus                | Points    | How to Earn                                                                      |
| -------------------- | --------- | -------------------------------------------------------------------------------- |
| **TDD Approach**     | +5        | Commit history proves tests written _before_ implementation (Red-Green-Refactor) |
| **Junior-Led Demo**  | +5        | The most junior team member presents the solution                                |
| **Community Assist** | +5        | Provide constructive peer reviews on other participants' PRs                     |
| **Creative Bonus**   | up to +10 | Subjective — decided by the facilitator or community vote                        |

### Community Engagement Points (Demo Day)

Earned during Demo Day and added to your **Season Total**.

| Award                         | Points      | Details                                                       |
| ----------------------------- | ----------- | ------------------------------------------------------------- |
| **"Most Loved" Solution**     | +10         | Voted by the audience via live poll                           |
| **The Curious Mind**          | +2/question | Ask a meaningful technical question during Q&A (max +6/month) |
| **The Subject Matter Expert** | +2          | Give an exceptionally clear answer during your own Q&A        |

---

### The Long-Run Leaderboard (Seasons)

Your **Season Score** determines who wins the **Special Prize** for the season: a **Mac mini M4**.

Each **season** runs for **four** coding challenges. Your season score is the sum of your **three highest** challenge scores from that season—the fourth (lowest) score is dropped. If you complete **fewer than four** challenges, there is no extra score to drop: your season score is still the sum of your **three highest** scores among the challenges you entered (or all of your scores if you have fewer than three). There are no separate participation or placement bonuses on top of this.

**The "Best of 3 (of 4)" Rule:**

```
Season Score = (Top Score 1) + (Top Score 2) + (Top Score 3)
```

<details>
<summary><strong>Example: Alice vs Bob (click to expand)</strong></summary>

**Alice (The Consistent Performer)** — Completes all four challenges; one rough round is dropped.

| Challenge | Score  |
| --------- | ------ |
| C1        | 80     |
| C2        | **85** |
| C3        | **82** |
| C4        | 45     |

- Top 3 Scores: 85 + 82 + 80 = **247** (45 dropped)
- **Season Total: 247**

---

**Bob (Three Strong Rounds)** — Only takes part in three challenges this season—every score counts; there is no fourth score to drop.

| Challenge | Score  |
| --------- | ------ |
| C1        | **95** |
| C2        | **90** |
| C3        | **88** |
| C4        | —      |

- Top 3 Scores: 95 + 90 + 88 = **273**
- **Season Total: 273**

---

**Comparison**

|                  | Alice (4 challenges) | Bob (3 challenges) |
| ---------------- | -------------------- | ------------------ |
| **Top 3 Scores** | 247                  | 273                |
| **SEASON SCORE** | **247**              | **273**            |

> Takeaway: Having four scores lets you drop your weakest one. With only three scores, all of them count toward the same top-three cap—so one off week can’t be discarded.

</details>

---

### 🎁 Prizes & Recognition

**Each coding challenge:**

- 🎟️ **Team vouchers (1st, 2nd, 3rd)** — The top three **teams** for that challenge each receive vouchers according to placement (1st, 2nd, 3rd). This is unchanged: even with the season-long leaderboard, every challenge still has its own team podium and prizes.
- 🎤 Top 3 get the Demo Slot to present to the entire dev community

**End of each season:**

- 🏆 **The Season Champion (Special Prize)** — Highest **Season Score** wins a **Mac mini M4**

---

### 📅 Monthly Workflow

| Week         | Activity                                                                          |
| ------------ | --------------------------------------------------------------------------------- |
| **Week 1**   | Challenge Release & Registration                                                  |
| **Week 2-3** | Hacking & Development — **coding Deadline at end of Week 3**                      |
| **Week 4**   | Open your PR to the official repo (public), Demo Day & Solution Q&A              |
| **Week 5**   | Facilitator Review & Scoring, Winner Announcement (new challenge drops)           |

> ⚠️ **Only commits made before the end of Week 3 (the Deadline) are counted.** Commits pushed after the Deadline will be ignored during scoring. PRs are opened _after_ the Deadline so no one sees your solution before they submit theirs.

---

<a id="demo-day"></a>

## 🎤 Demo Day

Each team gets **10-15 minutes** to present:

| Time  | Activity                      |
| ----- | ----------------------------- |
| 1 min | Problem recap                 |
| 5 min | Live demo or code walkthrough |
| 3 min | Design decisions & trade-offs |
| 2 min | Lessons learned               |

### 🔍 Deeper Discussion

In Week 4, after Demo Day, we will host a **Solution Q&A** session where anyone can ask teams follow-up questions about their submitted solutions: how it works, design decisions, trade-offs, and challenges they faced. This session is about the submissions only, not questions to reviewers about scoring.

You can also prepare:

- A 5-minute live demo OR recorded video
- Slides (optional, not required)

---

<a id="tips-for-first-timers"></a>

## 💡 Tips for First-Timers

### 🎯 Before You Start

1. **Read the challenge carefully** — Understand the requirements before coding
2. **Start simple** — Get something working, then improve it
3. **Don't aim for perfect** — "Good enough" is the goal
4. **Ask questions early** — Don't struggle alone for days

### 💻 During Development

1. **Time-box your work** — Set a timer for 2-3 hour blocks
2. **Commit frequently** — Small commits are easier to manage
3. **Document as you go** — Write down your decisions and trade-offs
4. **Test your solution** — Even basic tests count!

### 🎬 For Demo Day

1. **Practice your demo** — Run through it once before presenting
2. **Focus on learning** — Share what you learned, not just what you built
3. **Be honest** — "I tried X but it didn't work" is valuable!
4. **Have fun** — This isn't a job interview, it's a celebration

---

<a id="faq"></a>

## ❓ FAQ

**Q: I'm still early in my career. Is this too advanced for me?**\
A: Not at all! This event is designed for **all levels**. You'll be paired with others, and learning is valued as much as the solution itself. Developers at every experience level have won past challenges!

**Q: What if I can't finish in time?**\
A: Partial solutions are 100% welcome! Submit what you have and explain what you would do next.

**Q: What happens if I commit after the Deadline?**\
A: Only commits made **before** the Deadline are counted — anything pushed after will be ignored during scoring. Treat the Deadline as a hard cutoff for code changes, even if you haven't opened your PR yet.

**Q: When should I open my Pull Request to the official repo?**\
A: **After** the Deadline. Keep your fork private (or just don't open the PR) while you're working, then make your fork public and open the PR to the official repo once the Deadline passes. Because everyone submits at the same time, you don't need to worry about other teams seeing your ideas and changing their submission.

**Q: What if my solution breaks during the demo?**\
A: It happens! Explain what was supposed to happen. Judges value your understanding and design decisions over a perfect demo.

**Q: How much time should I really spend?**\
A: Aim for **4-6 hours total** over 2 weeks. That's roughly 2 hours per week. Don't overwork — this should be fun!

**Q: Can I use code from previous projects?**\
A: You can reuse your own patterns and approaches, but the solution should be built for this specific challenge. No copy-pasting entire projects.

**Q: What languages/frameworks are allowed?**\
A: Unless the challenge specifies, use whatever you want! Want to try Rust? Go for it. Comfortable with Python? Perfect!

**Q: Do I need to use AI tools?**\
A: Nope! It's optional. If you do use them (GitHub Copilot, ChatGPT, Cursor, etc.), document how they helped for bonus points.

**Q: What if I have a question not listed here?**\
A: Ask in `#VietnamDevCommunity` ([join here](https://chat.google.com/room/AAAAm0xrYkU?cls=7)) or message the organizers. No question is too small!

---

<a id="communication--contact"></a>

## 💬 Communication & Contact

**📢 Main Channel:** `#VietnamDevCommunity` ([join here](https://chat.google.com/room/AAAAm0xrYkU?cls=7))
Use this for questions, teammate search, and general discussion.

**🆘 Need Help?**

- Volunteer mentors are happy to help — just ask!
- Stuck? Post in the channel, we're all here to help.

**📞 Organizers:**

- Steve Lam — <tai.lam@thoughtworks.com>
- Tom Tang — <tom.tang@thoughtworks.com>
- Hanh Tran — <hanh.tran@thoughtworks.com>
- Quy Ho — <quy.ho@thoughtworks.com>
- Technical Mentors — Check `#VietnamDevCommunity` pinned messages

**Have ideas to improve the event?** DM the organizers.

---

## 🚀 Ready to Start?

1. ✅ Join the `#VietnamDevCommunity` space ([join here](https://chat.google.com/room/AAAAm0xrYkU?cls=7))
2. ✅ Mark the kickoff event in your calendar
3. ✅ Start thinking about who you'd like to team up with
4. ✅ Get excited — this is going to be fun! 🎉

**See you at the challenge!** 🚀
