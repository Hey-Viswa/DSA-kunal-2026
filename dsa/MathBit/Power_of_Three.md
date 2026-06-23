# Power of Three
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `MathBit` · **ID:** Q100
> **Companies:** GoldmanSachs
> **LeetCode:** [power-of-three](https://leetcode.com/problems/power-of-three/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer `n`, return `true` if it is a power of three, otherwise `false`. An integer is a power of three if there exists an integer `k` such that n = 3^k.

## 🧠 Intuition & Visualization
Keep dividing by 3 while divisible; at the end check if n==1.

| n | divide by 3 | result |
|---|-------------|--------|
| 27 | 27→9→3→1 | true |
| 9  | 9→3→1      | true |
| 45 | 45→15 (15%3=0)→5 (5%3≠0) | false |
| 1  | 1 (already 3^0) | true |

Alternative: 3^19 = 1162261467 is the largest power of 3 fitting in a 32-bit int. If n > 0 and `1162261467 % n == 0`, then n is a power of 3.

## 🐌 Brute Force
Loop: while n % 3 == 0, divide n by 3. Check if n == 1 at end. **Time: O(log₃ n)** / **Space: O(1)**. This is actually perfectly acceptable.

## ⚡ Optimal
**Math trick (O(1)):** Since 3 is prime, all powers of 3 are divisors of 3^19 (largest that fits int). Return `n > 0 && 1162261467 % n == 0`.

**Time: O(1)** / **Space: O(1)**.

Both approaches are fine; know both.

## 🎤 How to Explain to the Interviewer
"A power of three means n equals 3 to some non-negative integer k. The simple O(log n) approach: keep dividing by 3 while divisible and check if we reach 1. Since 3 is a prime number, a smarter O(1) approach exists: 3^19 is the largest power of 3 in a 32-bit integer range. Any power of 3 divides evenly into 3^19, and no non-power-of-3 does (since 3 is prime). So I just check if n > 0 and 1162261467 % n == 0. Edge cases: n ≤ 0 is always false; n = 1 is 3^0 so true."

## 🔑 Pattern & Mnemonic
**"Prime base → use largest power in range"**. Mnemonic: *3 is prime, so only exact powers divide 3^max cleanly.*

## ⚠️ Pitfalls
- n = 0: not a power of three (return false).
- n < 0: not a power of three.
- The O(1) trick only works because 3 is prime — doesn't generalize to composite bases like 6.
- n = 1: this is 3^0, which is a valid power (return true).

## ✍️ Your turn
1. Handle n ≤ 0 → false.
2. Method A: loop dividing by 3 while n % 3 == 0; return n == 1.
3. Method B: return 1162261467 % n == 0.
4. Try both in your notebook.
5. Dry-run n=243 (=3^5) and n=12 to verify both methods.
