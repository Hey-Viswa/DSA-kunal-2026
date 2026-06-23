# Toeplitz Matrix
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `MatrixGrid` · **ID:** Q111
> **Companies:** GoldmanSachs
> **LeetCode:** [toeplitz-matrix](https://leetcode.com/problems/toeplitz-matrix/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
A matrix is **Toeplitz** if every diagonal from top-left to bottom-right has all the same values. Given an m×n matrix, return true if it is Toeplitz, false otherwise.

## 🧠 Intuition & Visualization
Every element on the same top-left to bottom-right diagonal shares the same `(row - col)` value. A cell (i,j) is on the same diagonal as (i-1, j-1). So just check each non-top-left-row cell against the one above-left.

Matrix:
```
1  2  3  4
5  1  2  3
9  5  1  2
```

| (i,j) | val | (i-1,j-1) val | match? |
|-------|-----|---------------|--------|
| (1,1) | 1   | (0,0)=1       | yes    |
| (1,2) | 2   | (0,1)=2       | yes    |
| (2,1) | 5   | (1,0)=5       | yes    |
| (2,2) | 1   | (1,1)=1       | yes    |

All match → Toeplitz.

## 🐌 Brute Force
For each cell, identify its diagonal and verify all cells on that diagonal are equal. O(min(m,n)) per diagonal × O(m+n) diagonals = O(m·n) total. Unnecessary.

## ⚡ Optimal
**Single pass — compare each cell to its top-left neighbor:**
For i from 1 to m-1, j from 1 to n-1: if `matrix[i][j] != matrix[i-1][j-1]` → return false.

**Time: O(m·n)** / **Space: O(1)**.

## 🎤 How to Explain to the Interviewer
"A Toeplitz matrix has constant values along each top-left to bottom-right diagonal. Two cells are on the same diagonal iff they differ by the same row-column offset — equivalently, cell (i,j) must equal (i-1,j-1). So I just scan the matrix skipping the first row and column, and for each cell verify it matches its top-left neighbor. One pass, O(m·n) time, O(1) space. Edge cases: 1×1 matrix is trivially Toeplitz; 1×n or m×1 matrices have only single-element diagonals — also trivially Toeplitz."

## 🔑 Pattern & Mnemonic
**"Each cell must match its top-left neighbor"** for Toeplitz. Mnemonic: *Toeplitz = diagonal constants = every cell mirrors its top-left neighbor.*

## ⚠️ Pitfalls
- Skip the first row (i=0) and first column (j=0) — they have no top-left neighbor.
- Don't confuse with anti-diagonal (top-right to bottom-left) — that's a different constraint.
- The check is on the full matrix interior, not just the first row/column.
- For the follow-up (matrix doesn't fit in memory): load one row at a time, compare with cached previous row.

## ✍️ Your turn
1. For i from 1 to m-1: for j from 1 to n-1: if matrix[i][j] != matrix[i-1][j-1] return false.
2. Return true.
5. Dry-run the 3×4 matrix above in your notebook — verify all interior cells.
