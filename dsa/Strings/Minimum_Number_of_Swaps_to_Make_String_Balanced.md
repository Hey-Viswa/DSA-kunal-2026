# Minimum Number of Swaps to Make String Balanced
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q118
> **Companies:** Adobe
> **LeetCode:** [minimum-number-of-swaps-to-make-the-string-balanced](https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-string-balanced/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You are given a string `s` of even length consisting only of `[` and `]`. You can swap any two characters in the string. Return the minimum number of swaps needed to make it balanced (every prefix has at least as many `[` as `]`).

## 🧠 Intuition & Visualization
Count mismatched pairs: scan left to right, track unmatched `]` using a counter. When you see `[`, it can cancel an unmatched `]`. At the end, any remaining unmatched `]` count is the number of "bad" close brackets. Each swap fixes 2 mismatches (swapping one `]...[` pair), so answer is `ceil(mismatch / 2)`.

**Example:** `s = "]]][[["` 

| i | char | unmatched ] |
|---|------|-------------|
| 0 | ] | 1 |
| 1 | ] | 2 |
| 2 | ] | 3 |
| 3 | [ | 2 |
| 4 | [ | 1 |
| 5 | [ | 0 |

Wait, recount: unmatched stays at 3 since `[` reduces it. Final unmatched `]` = max observed / effective = count of unmatched `]` after full scan. With 3 unmatched `]`, we need `ceil(3/2) = 2` swaps.

## 🐌 Brute Force
Try all pairs of positions to swap, check balance after each, use BFS to find minimum. O(n² × n) — impractical.

- **Time:** O(n³)
- **Space:** O(n)

## ⚡ Optimal
**Greedy counting:**
1. Scan string, maintain `open = 0` (unmatched `[` so far — but we actually track unmatched `]`).
2. Count unmatched `]`: for each `[`, increment counter; for each `]`, if counter > 0 decrement (matched), else increment `unmatched`.
3. Answer = `(unmatched + 1) / 2` (integer division ceiling).

- **Time:** O(n)
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The balanced string needs every prefix to have more `[` than `]`. I scan left to right and count how many `]` are unmatched — i.e., every time I see a `]` with no preceding unmatched `[`, it's a problem. Each such unmatched `]` must eventually get fixed. One swap can fix two unmatched brackets: take one misplaced `]` on the left and swap it with a misplaced `[` on the right. So minimum swaps = ceil(unmatched / 2) = (unmatched + 1) / 2. This is O(n) time, O(1) space."

## 🔑 Pattern & Mnemonic
**Greedy bracket counting** — count the damage, each swap heals 2.
Mnemonic: *"Count unmatched close brackets, divide by 2 rounding up."*

## ⚠️ Pitfalls
- The string has equal counts of `[` and `]` (guaranteed), so we only need to count mismatches.
- Don't confuse tracking open brackets vs unmatched close brackets.
- Integer ceiling: `(count + 1) / 2` in integer arithmetic.
- Edge case: already balanced string → 0 swaps.

## ✍️ Your turn
1. Initialize `open = 0`, `unmatched = 0`.
2. For each char: if `[` → open++; if `]` and open > 0 → open--; else unmatched++.
3. Return `(unmatched + 1) / 2`.
4. Dry-run `"]]][[["` in your notebook tracking open and unmatched at each step.
5. Also try `"[][]][["`  to verify.
