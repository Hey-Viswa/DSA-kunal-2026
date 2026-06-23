# Missing Number
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** Q016
> **Companies:** Amazon
> **LeetCode:** [missing-number](https://leetcode.com/problems/missing-number/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `nums` containing n distinct numbers in the range `[0, n]`, find the one number that is missing from the range. The array has n elements but the range has n+1 numbers, so exactly one is missing.

## 🧠 Intuition & Visualization
If no number were missing, the sum of all numbers from 0 to n would be `n*(n+1)/2`. The **difference** between this expected sum and the actual sum of the array is the missing number.

**Example:** `nums = [3, 0, 1]`, n = 3

| Expected sum | Actual sum | Missing |
|-------------|------------|---------|
| 3×4/2 = 6   | 3+0+1 = 4  | 6-4 = 2 |

XOR approach: `0 XOR 1 XOR 2 XOR 3 XOR (3 XOR 0 XOR 1) = 2` (all pairs cancel out).

## 🐌 Brute Force
Sort the array, then check for the first missing value in sequence 0, 1, 2, ...
- **Time:** O(n log n) — sorting  
- **Space:** O(1)

Alternatively, use a HashSet: add all elements, then check 0..n for the missing one.
- **Time:** O(n)  
- **Space:** O(n)

## ⚡ Optimal
**Gauss Sum formula:**
1. Compute `expected = n * (n + 1) / 2`
2. Compute `actual = sum of all elements in nums`
3. Return `expected - actual`

- **Time:** O(n)  
- **Space:** O(1)

**XOR alternative:** XOR all indices 0..n with all array values. Paired numbers cancel; unpaired = missing.

## 🎤 How to Explain to the Interviewer
"We have n numbers from a range of n+1 distinct integers, so exactly one is missing. The mathematical insight is that the sum of integers 0 to n is exactly n*(n+1)/2 by Gauss's formula. The difference between that and the actual array sum is the missing number. This runs in O(n) time and O(1) space. I can also use XOR: XOR all indices 0 to n with all array values — each non-missing number appears twice and cancels, leaving the missing number. Edge cases: missing 0 (expected-actual = 0-... negative check? No, missing n is when sum is n*(n+1)/2 - n), and input of size 1."

## 🔑 Pattern & Mnemonic
**Expected vs actual sum (Gauss trick)** — when exactly one value is missing from a known range, subtract.

Mnemonic: *"What should be there minus what is there = what's missing."*

## ⚠️ Pitfalls
- Integer overflow for large n when computing `n*(n+1)/2` — use `long` in Java
- Confusing the range: nums has n elements, range is [0, n] so n+1 numbers total
- XOR approach: must XOR indices 0 through n (inclusive), not 0 through n-1
- If the problem allows duplicates, this approach breaks — confirm distinct constraint

## ✍️ Your turn
1. Compute `n = nums.length`
2. Compute `expected = (long)n * (n+1) / 2`
3. Sum all elements in nums
4. Return `expected - actualSum`
5. Dry-run `[9,6,4,2,3,5,7,0,1]` (missing 8, n=9) in your notebook to confirm
