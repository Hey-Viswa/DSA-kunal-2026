# Number of 1 bits
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `MathBit` · **ID:** Q039
> **Companies:** Microsoft
> **LeetCode:** [number-of-1-bits](https://leetcode.com/problems/number-of-1-bits/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a positive integer `n`, return the number of set bits (1s) in its binary representation. Also known as the Hamming weight or popcount.

## 🧠 Intuition & Visualization
Key bit trick: `n & (n-1)` always clears the lowest set bit of `n`. Count how many times you can do this before `n` becomes 0.

Example: `n = 13` (binary: `1101`)

| Step | n (binary) | n-1 (binary) | n & (n-1) | Count |
|------|-----------|-------------|-----------|-------|
| 1 | 1101 | 1100 | 1100 | 1 |
| 2 | 1100 | 1011 | 1000 | 2 |
| 3 | 1000 | 0111 | 0000 | 3 |

After 3 operations n = 0. Answer = 3 (three 1 bits in `1101`). ✓

## 🐌 Brute Force
Check each bit by ANDing with 1 and right-shifting, 32 times.
- **Time:** O(32) = O(1) — but checks all 32 bits regardless of how many 1s there are
- **Space:** O(1)

## ⚡ Optimal
Brian Kernighan's algorithm: `n &= (n-1)` in a loop — only iterates once per set bit.
- **Time:** O(k) where k = number of set bits
- **Space:** O(1)

Steps:
1. `count = 0`
2. While `n != 0`: `n = n & (n-1)`, increment `count`.
3. Return `count`.

## 🎤 How to Explain to the Interviewer
"We need to count the number of 1 bits in an integer's binary representation, also called the Hamming weight. A simple approach checks each of the 32 bits one by one by masking with 1 and shifting right. The optimal trick is Brian Kernighan's algorithm: `n & (n-1)` always clears the rightmost set bit. So we keep doing this and count how many times until n becomes 0 — this runs in O(k) time where k is the number of 1 bits, which is always ≤ 32. Both approaches are O(1) for 32-bit integers. In Java, note that right shift must be unsigned (`>>>`) for negative numbers."

## 🔑 Pattern & Mnemonic
**Brian Kernighan: `n &= (n-1)` clears the lowest set bit**
Mnemonic: "n minus 1 flips all bits up to and including the last 1 — AND cancels that 1."

## ⚠️ Pitfalls
- In Java, negative numbers have a leading 1 bit (two's complement); use unsigned right shift `>>>` if using the bit-by-bit approach.
- `n & (n-1)` — common mistake: writing `n & n-1` without parentheses (operator precedence issue in some languages).
- `n` given as unsigned 32-bit — treat it as unsigned if the language uses signed int.

## ✍️ Your turn
1. Initialize `count = 0`.
2. While `n != 0`: do `n = n & (n-1)`, then `count++`.
3. Return `count`.
4. Dry-run `n = 11` (binary `1011`) → 3 set bits.
5. Also trace the naive approach (check bit 0, shift right) for contrast.
