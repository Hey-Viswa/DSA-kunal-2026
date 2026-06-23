# Find Good Days to Rob the Bank
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `SlidingWindow` · **ID:** Q025
> **Companies:** Amazon
> **LeetCode:** [find-good-days-to-rob-the-bank](https://leetcode.com/problems/find-good-days-to-rob-the-bank/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `security` of n integers representing guard counts per day, and an integer `time`, find all "good days" to rob the bank. Day `i` is good if:
- The `time` days **before** day i are non-increasing (security[i-time..i-1] non-increasing)
- The `time` days **after** day i are non-decreasing (security[i+1..i+time] non-decreasing)

Return the list of all good days.

## 🧠 Intuition & Visualization
Precompute two arrays:
- `dec[i]` = length of the longest non-increasing run **ending at** day i (from left)
- `inc[i]` = length of the longest non-decreasing run **starting at** day i (from right)

Day i is good if `dec[i] >= time` AND `inc[i] >= time`.

**Example:** `security=[5,3,3,3,5,6,2], time=2`

| i | sec | dec[i] | inc[i] | Good? |
|---|-----|--------|--------|-------|
| 0 | 5   | 0      | 0      | No    |
| 1 | 3   | 1      | 0      | No    |
| 2 | 3   | 2      | 0      | No    |
| 3 | 3   | 3      | 2      | YES (dec≥2, inc≥2) |
| 4 | 5   | 0      | 1      | No    |
| 5 | 6   | 0      | 0      | No    |
| 6 | 2   | 1      | 0      | No    |

Answer: [3]

## 🐌 Brute Force
For each day i, check the `time` days before (non-increasing) and `time` days after (non-decreasing) directly.
- **Time:** O(n × time)  
- **Space:** O(1)

## ⚡ Optimal
**Prefix counting:**
1. Build `dec[i]`: if `security[i] <= security[i-1]`, then `dec[i] = dec[i-1] + 1`; else `dec[i] = 0`
2. Build `inc[i]` (from right): if `security[i] <= security[i+1]`, then `inc[i] = inc[i+1] + 1`; else `inc[i] = 0`
3. For each i from `time` to `n-1-time`: if `dec[i] >= time && inc[i] >= time`, add i to result

- **Time:** O(n)  
- **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"A good day needs time non-increasing days before it and time non-decreasing days after. Instead of checking each window naively in O(n×time), I precompute: dec[i] = how many consecutive non-increasing days end at i (scan left-to-right), and inc[i] = how many consecutive non-decreasing days start at i (scan right-to-left). Then day i is good when dec[i] >= time and inc[i] >= time. Total time O(n), space O(n). Edge cases: time=0 means every day is good; if n < 2*time+1 there may be no good days; check array bounds carefully."

## 🔑 Pattern & Mnemonic
**Precompute run-lengths for prefix/suffix conditions** — when a problem asks "k days before" and "k days after", precompute extending windows from both directions.

Mnemonic: *"Two sweeps: declining left-to-right, rising right-to-left. Both must reach time."*

## ⚠️ Pitfalls
- Confusing "non-increasing" (allows equal) with "strictly decreasing" — equal counts are valid
- Off-by-one: good day i needs exactly `time` days before and after, so valid range is `[time, n-1-time]`
- `inc[i]` is built right-to-left: `inc[n-1] = 0`, then for i = n-2 down to 0
- Time=0: trivially all days are good (0 days before/after to check)

## ✍️ Your turn
1. Create `int[] dec = new int[n]` and `int[] inc = new int[n]`
2. Left-to-right: for i=1..n-1, `dec[i] = (security[i] <= security[i-1]) ? dec[i-1]+1 : 0`
3. Right-to-left: for i=n-2..0, `inc[i] = (security[i] <= security[i+1]) ? inc[i+1]+1 : 0`
4. Collect good days: i in [time, n-1-time] where `dec[i]>=time && inc[i]>=time`
5. Dry-run `[1,1,1,0,1,1,1], time=2` in your notebook — fill both arrays and identify good days
