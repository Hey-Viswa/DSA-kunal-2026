# Repeat and missing number
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP002
> **Companies:** Amazon
> **LeetCode:** [missing-number](https://leetcode.com/problems/missing-number/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of n integers where elements should be in range [1, n] but one number is repeated and one is missing, find both the repeating number (R) and the missing number (M). *(Note: The canonical LeetCode "Missing Number" only asks for the missing number in [0,n]; the full "Repeat and Missing" is a classic interview problem — this card covers the harder version.)*

## 🧠 Intuition & Visualization
Use the math of expected vs actual sums. If we know:
- **S** = actual sum of array
- **S2** = actual sum of squares of array
- **Sn** = n(n+1)/2 (expected sum)
- **Sn2** = n(n+1)(2n+1)/6 (expected sum of squares)

Then:
- `S - Sn = R - M`  → equation 1
- `S2 - Sn2 = R² - M²` → equation 2: `(R-M)(R+M) = S2 - Sn2`
- Divide eq2 by eq1: `R + M = (S2 - Sn2) / (S - Sn)` → equation 3
- Solve equations 1 and 3 together for R and M.

| Step | Value | Formula |
|------|-------|---------|
| S - Sn | R - M | actual_sum - n(n+1)/2 |
| R + M | (S2-Sn2)/(S-Sn) | derived from sum of squares |
| R | ((R-M) + (R+M)) / 2 | add both equations |
| M | R - (R-M) | subtract |

Array = [1, 3, 3] (n=3): S=7, Sn=6, so R-M=1. S2=19, Sn2=14, R+M=5/1=5. R=3, M=2.

## 🐌 Brute Force
For each i from 1 to n, count occurrences. The one with count 2 is R, the one with count 0 is M.
- **Time:** O(n²) · **Space:** O(1)

Or use a frequency array of size n+1.
- **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Math (sum + sum of squares)** — two equations, two unknowns.
- **Time:** O(n) · **Space:** O(1)

Alternative: XOR-based approach (XOR all elements with 1..n to isolate R XOR M, then use a set bit to split into two groups).

## 🎤 How to Explain to the Interviewer
"We need to find one repeated and one missing number in an array of size n with elements expected in [1,n]. The brute force is a frequency array in O(n) time and O(n) space. For O(1) space, I use math: the difference of actual and expected sums gives me R minus M, and using sum of squares gives me R plus M. Solving the two linear equations gives both values. Time is O(n), space is O(1). I'd watch out for integer overflow on sum of squares — use long in Java."

## 🔑 Pattern & Mnemonic
**Two-equation trick**: sum + sum-of-squares → two unknowns R and M.
Mnemonic: **SMS** — Sum, Mean of squares, Solve.

## ⚠️ Pitfalls
- Integer overflow: for n ~ 10^5, n² ~ 10^10; use `long` for sum of squares.
- Don't confuse which is R and which is M when solving the system.
- XOR approach requires careful bit-group splitting — easy to get wrong.
- If only missing number is asked (LeetCode 268), just use `Sn - S`.

## ✍️ Your turn
1. Compute `diff = actual_sum - n*(n+1)/2` → this is R - M.
2. Compute `diff2 = actual_sum_of_squares - n*(n+1)*(2n+1)/6` → this is R² - M².
3. `sum_rm = diff2 / diff` → this is R + M.
4. `R = (diff + sum_rm) / 2`, `M = sum_rm - R`.
5. Dry-run array [4, 3, 6, 2, 1, 1] (n=6) in your notebook, tracking sums step by step.
