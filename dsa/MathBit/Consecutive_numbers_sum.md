# Consecutive Numbers Sum

> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `MathBit` · **ID:** Q085
> **Companies:** GoldmanSachs
> **LeetCode:** [consecutive-numbers-sum](https://leetcode.com/problems/consecutive-numbers-sum/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given a positive integer `n`, return the number of ways to express `n` as a sum of consecutive positive integers. (Note: a single number counts as a valid sequence of length 1.)

## 🧠 Intuition & Visualization

A sum of `k` consecutive integers starting from `a` is: `a + (a+1) + ... + (a+k-1) = k*a + k*(k-1)/2 = n`.

So: `a = (n - k*(k-1)/2) / k`.

For `a` to be a valid positive integer:
1. `n - k*(k-1)/2 > 0` (so `k*(k-1)/2 < n`)
2. `(n - k*(k-1)/2)` must be divisible by `k`

| k | k*(k-1)/2 | n - k*(k-1)/2 | ÷k? | a | valid? |
|---|-----------|----------------|-----|---|--------|
| 1 | 0 | n | yes | n | yes |
| 2 | 1 | n-1 | n-1 even? | (n-1)/2 | if odd n |
| 3 | 3 | n-3 | div by 3? | ... | ... |

For `n=15`: k=1→a=15 ✓; k=2→(15-1)/2=7 ✓ (7+8); k=3→(15-3)/3=4 ✓ (4+5+6); k=5→(15-10)/5=1 ✓ (1+2+3+4+5). Count=4.

## 🐌 Brute Force

- Try every starting value `a` and every length `k`, check if sum == n.
- **Time:** O(n) · **Space:** O(1)

## ⚡ Optimal

**Technique:** Math — enumerate `k`, check divisibility.

1. For each `k` from 1 upward while `k*(k-1)/2 < n`:
   - Compute `remainder = n - k*(k-1)/2`.
   - If `remainder % k == 0`, increment count.
2. Return count.

Max k is approximately O(sqrt(n)) since `k*(k-1)/2 < n` implies `k < sqrt(2n)`.

**Time:** O(sqrt(n)) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"Sum of k consecutive integers starting from a equals k*a + k*(k-1)/2 = n. Rearranging, a = (n - k*(k-1)/2) / k. For each k starting from 1, I check if this gives a positive integer a — meaning the numerator is positive and divisible by k. The loop runs until k*(k-1)/2 >= n, which is O(sqrt n) iterations. Time is O(sqrt n), space O(1). The answer is at least 1 since n itself is always valid (k=1, a=n)."

## 🔑 Pattern & Mnemonic

**Arithmetic series formula → enumerate length, check divisibility**: "k consecutive from a: sum = ka + k(k-1)/2 = n → a = (n - triangular(k)) / k. Check positive + integer."

## ⚠️ Pitfalls

- `a` must be a **positive** integer (≥ 1), not zero.
- `k*(k-1)/2` can overflow for large k — use long arithmetic.
- The problem says "consecutive positive integers" — starting value must be ≥ 1.
- Loop condition: stop when `k*(k-1)/2 >= n`, not `k*a < 1`.

## ✍️ Your turn

1. Initialize `count = 0`, `k = 1`.
2. While `(long)k*(k-1)/2 < n`: check if `(n - k*(k-1)/2) % k == 0`; if yes, `count++`. Increment k.
3. Return `count`.
4. Dry-run `n=5` in your notebook: k=1→5 ✓, k=2→2 ✓ (2+3), k=3→(5-3)/3=2/3 ✗. Count should be 2.
5. Verify with `n=1`: only k=1 works → count=1.
