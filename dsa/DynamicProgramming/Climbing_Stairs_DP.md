# Climbing Stairs DP
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `DynamicProgramming` · **ID:** Q046
> **Companies:** Google
> **LeetCode:** [climbing-stairs](https://leetcode.com/problems/climbing-stairs/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You are climbing a staircase with `n` steps. Each time you can climb either 1 or 2 steps. In how many distinct ways can you climb to the top?

## 🧠 Intuition & Visualization
To reach step `n`, you either came from step `n-1` (took 1 step) or step `n-2` (took 2 steps). So `ways(n) = ways(n-1) + ways(n-2)` — this is Fibonacci!

| Step n | Ways to reach |
|--------|--------------|
| 1 | 1 (only: 1) |
| 2 | 2 (1+1, 2) |
| 3 | 3 (1+1+1, 1+2, 2+1) |
| 4 | 5 (1+1+1+1, 1+1+2, 1+2+1, 2+1+1, 2+2) |
| 5 | 8 |

Pattern: `[1, 1, 2, 3, 5, 8, 13, ...]` — pure Fibonacci sequence (with offset).

## 🐌 Brute Force
Recursive solution without memoization: `f(n) = f(n-1) + f(n-2)`.
- **Time:** O(2^n) — exponential, lots of repeated computation
- **Space:** O(n) call stack

## ⚡ Optimal
Bottom-up DP with O(1) space — only track the last two values.
- **Time:** O(n)
- **Space:** O(1)

Steps:
1. Handle base cases: n=1 → 1, n=2 → 2.
2. Initialize `prev2 = 1`, `prev1 = 2`.
3. For i from 3 to n: `curr = prev1 + prev2`, then `prev2 = prev1`, `prev1 = curr`.
4. Return `prev1`.

## 🎤 How to Explain to the Interviewer
"At each step I can come from either one step or two steps below, so the number of ways to reach step n is the sum of ways to reach n-1 and n-2 — this is the Fibonacci recurrence. Naive recursion is O(2^n) due to overlapping subproblems. With memoization or bottom-up DP it's O(n) time and O(n) space. Since we only need the last two values, we can further optimize to O(1) space by just rolling two variables. Edge cases: n=1 returns 1, n=2 returns 2."

## 🔑 Pattern & Mnemonic
**Fibonacci DP — only need last two values**
Mnemonic: "Stairs = Fibonacci. Two variables, iterate up."

## ⚠️ Pitfalls
- Off-by-one in base cases: f(1)=1, f(2)=2, not f(0)=0, f(1)=1 (different Fibonacci indexing).
- Using array of size n+1 but forgetting index 0 handling.
- Confusing with coin change — here you always take 1 or 2 steps.

## ✍️ Your turn
1. Handle `n == 1` → return 1; `n == 2` → return 2.
2. Initialize `a = 1`, `b = 2`.
3. Loop from 3 to n: `c = a + b`, `a = b`, `b = c`.
4. Return `b`.
5. Dry-run n=6 → expected 13. Verify by tracing `a, b` each iteration.
