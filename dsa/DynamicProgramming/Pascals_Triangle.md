# Pascals Triangle
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** Q003
> **Companies:** Amazon, Google, Microsoft, Apple
> **LeetCode:** [pascals-triangle](https://leetcode.com/problems/pascals-triangle/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer `numRows`, return the first `numRows` rows of Pascal's triangle. Each element is the sum of the two elements directly above it. (LeetCode 118. Variant: LC 119 returns only the nth row.)

## 🧠 Intuition & Visualization
Each row starts and ends with 1. Interior element at position j in row i = `triangle[i-1][j-1] + triangle[i-1][j]`.

**Dry run for numRows = 5:**

| Row | Values |
|-----|--------|
| 0 | 1 |
| 1 | 1 1 |
| 2 | 1 2 1 |
| 3 | 1 3 3 1 |
| 4 | 1 4 6 4 1 |

Row 2, element 1: `triangle[1][0] + triangle[1][1]` = 1+1 = 2. ✓
Row 4, element 2: `triangle[3][1] + triangle[3][2]` = 3+3 = 6. ✓

## 🐌 Brute Force
Compute each element using the binomial coefficient C(row, col) = row! / (col! * (row-col)!). **Time: O(n³) due to factorial computation per cell / Space: O(n²).**

## ⚡ Optimal
**Build row-by-row using the sum rule.**
- Start with `[[1]]`.
- For each new row, start with [1], compute interior elements from previous row, end with [1].
- Return the full list.

**Time: O(n²) / Space: O(n²)** (required to store output).

## 🎤 How to Explain to the Interviewer
"Pascal's triangle is built row by row. Row 0 is [1]. Each subsequent row starts and ends with 1, and each interior element is the sum of the two elements directly above it from the previous row. I iterate numRows times and build each row using the previous row. Time O(n²), space O(n²) to store the output. Variant: if asked for only the nth row, use a 1D array updated in-place from right to left to avoid using extra space."

## 🔑 Pattern & Mnemonic
**Each row from previous: 1, (sum pairs), 1.** Mnemonic: "Pascal adds the shoulders of the row above."

## ⚠️ Pitfalls
- Row 0 is `[1]`, not `[0]` — indexing off by one.
- When building a row, use the previous row's values (not the current row being built).
- For the nth row variant (LC 119), updating from right to left avoids overwriting needed values.
- numRows=0 should return empty list or `[[]]` depending on constraints.

## ✍️ Your turn
1. Initialize result = [[1]].
2. For rows 1 to numRows-1: create new_row = [1]; compute interior from prev row; append [1].
3. Append new_row to result.
4. Return result.
5. Dry-run numRows=6 in your notebook — draw the triangle and verify row 5 = [1,5,10,10,5,1].
