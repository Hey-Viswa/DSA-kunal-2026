# Sum of Square Numbers
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MathBit` · **ID:** Q115
> **Companies:** Adobe
> **LeetCode:** [sum-of-square-numbers](https://leetcode.com/problems/sum-of-square-numbers/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a non-negative integer `c`, determine if there exist two integers `a` and `b` such that `a² + b² = c`. Return `true` if such a pair exists, otherwise `false`.

## 🧠 Intuition & Visualization
The key insight: fix one pointer `a` starting at 0, and use binary search (or two-pointer) to find `b = sqrt(c - a²)`. Since `a` only needs to go up to `sqrt(c)`, the search space is small.

Think of it as: for every possible left square, check if the remaining gap is a perfect square.

**Two-pointer approach** — treat it like finding a pair summing to `c` in the range `[0, sqrt(c)]`:

| a | b | a²+b² | vs c=5 | Action |
|---|---|--------|--------|--------|
| 0 | 2 | 0+4=4  | <5     | a++    |
| 1 | 2 | 1+4=5  | ==5    | FOUND  |

So `1² + 2² = 5`. Answer: `true`.

## 🐌 Brute Force
Try all pairs `(a, b)` where `0 <= a <= b <= sqrt(c)` and check if `a² + b² == c`.
- **Time:** O(sqrt(c)²) = O(c)
- **Space:** O(1)

## ⚡ Optimal
**Two-pointer on range [0, sqrt(c)]:**
1. Set `lo = 0`, `hi = (long)sqrt(c)`.
2. While `lo <= hi`: compute `sum = lo*lo + hi*hi`.
3. If `sum == c` return `true`; if `sum < c` do `lo++`; else `hi--`.
4. Return `false`.

- **Time:** O(sqrt(c))
- **Space:** O(1)

> Note: use `long` to avoid overflow for large `c`.

## 🎤 How to Explain to the Interviewer
"The problem asks if `c` can be written as a sum of two perfect squares. Brute force checks every pair up to sqrt(c) which is O(c). The key insight is that if I place two pointers — `lo = 0` and `hi = floor(sqrt(c))` — and compute their squared sum, I can use the monotonic property to converge: if the sum is too small, move `lo` right; if too large, move `hi` left. This runs in O(sqrt(c)) time with O(1) space. I need to be careful about using long arithmetic to avoid integer overflow."

## 🔑 Pattern & Mnemonic
**Two-pointer on symmetric range** — same idea as Two Sum but both ends are squares.
Mnemonic: *"Square the two pointers, slide to target."*

## ⚠️ Pitfalls
- Use `long` (not `int`) for `lo*lo + hi*hi` — can overflow for large `c` like 2^31-1.
- `hi` should be initialized to `(long)Math.sqrt(c)` — ensure no off-by-one from floating point.
- `a` and `b` can be 0: `c = 0 → 0²+0²` is valid.
- `lo <= hi` (not `lo < hi`) because `a` can equal `b` (e.g., `c = 2 → 1²+1²`).

## ✍️ Your turn
1. Initialize `lo = 0`, `hi = (long)sqrt(c)` using long arithmetic.
2. Loop while `lo <= hi`, compute `sum = lo*lo + hi*hi`.
3. Compare sum with c: equal → return true; less → lo++; greater → hi--.
4. After loop, return false.
5. Dry-run `c = 5` in your notebook: trace lo=0,hi=2 → lo=1,hi=2 → found.
