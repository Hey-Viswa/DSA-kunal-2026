# Arranging Coins

> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `MathBit` · **ID:** Q076
> **Companies:** Atlassian
> **LeetCode:** [arranging-coins](https://leetcode.com/problems/arranging-coins/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

You have `n` coins. You arrange them in a staircase: row 1 has 1 coin, row 2 has 2 coins, row `k` has `k` coins. Find the total number of complete rows you can form.

## 🧠 Intuition & Visualization

A staircase with `k` complete rows uses `1+2+...+k = k*(k+1)/2` coins. You need the largest `k` such that `k*(k+1)/2 <= n`.

Binary search on `k` in range `[1, n]`:

| lo | hi | mid | mid*(mid+1)/2 | vs n=8 | action |
|----|-----|-----|---------------|--------|--------|
| 1 | 8 | 4 | 10 | 10 > 8 | hi = 3 |
| 1 | 3 | 2 | 3 | 3 ≤ 8 | lo = 3 |
| 3 | 3 | 3 | 6 | 6 ≤ 8 | lo = 4 |
| loop ends | | | | | answer = hi = 3 |

Alternatively, solve `k*(k+1)/2 = n` → quadratic formula: `k = (-1 + sqrt(1 + 8n)) / 2`, then floor it.

## 🐌 Brute Force

- Iterate `k = 1, 2, 3, ...` summing coins until sum > n. Return `k-1`.
- **Time:** O(sqrt(n)) · **Space:** O(1)

## ⚡ Optimal

**Technique:** Binary search or closed-form math.

Binary search: find largest `k` where `k*(k+1)/2 <= n`. Use `long` to avoid overflow.

Math: `k = (long)((-1 + Math.sqrt(1 + 8.0*n)) / 2)`. Cast to int/long and return.

**Time:** O(log n) for binary search, O(1) for math · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"Row `k` of a staircase needs exactly `k` coins, so `k` complete rows need `k*(k+1)/2` coins total. I want the largest `k` where that's ≤ n. I can binary search on `k` from 1 to n: compute mid*(mid+1)/2, if it's ≤ n move lo up, else move hi down. Watch out for integer overflow — use long. Alternatively, solve the quadratic directly: k = floor((-1 + sqrt(1+8n))/2). Both are correct; binary search is safer against floating-point errors. Time O(log n), space O(1)."

## 🔑 Pattern & Mnemonic

**Binary search on answer space**: "When the answer is a count, binary search the count space with the formula as the condition check."

## ⚠️ Pitfalls

- Integer overflow: `mid * (mid+1)` can overflow int for large n — cast to `long`.
- Math approach: floating-point precision can be off by 1 for very large n; verify with `k*(k+1)/2 <= n`.
- Binary search termination: return `hi` (not `lo`) — `lo` overshoots.
- n = 0: return 0.

## ✍️ Your turn

1. Set `lo = 1`, `hi = n` (use long).
2. While `lo <= hi`: compute `mid = lo + (hi-lo)/2`, check `mid*(mid+1)/2 <= n`.
3. If yes, `lo = mid+1`; if no, `hi = mid-1`.
4. Return `hi`.
5. Dry-run `n = 10` in your notebook — trace the binary search and verify `k=4` (1+2+3+4=10).
