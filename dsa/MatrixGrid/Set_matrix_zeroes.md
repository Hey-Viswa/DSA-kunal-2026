# Set matrix zeroes
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** AP016
> **Companies:** Amazon, Microsoft
> **LeetCode:** [set-matrix-zeroes](https://leetcode.com/problems/set-matrix-zeroes/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an m×n matrix, if any cell is 0, set its entire row and entire column to 0. Do this in-place.

## 🧠 Intuition & Visualization
**Use first row and first column as markers**: Instead of extra space, mark which rows and columns should be zeroed by storing flags in the matrix's first row and first column themselves. Handle the (0,0) overlap with a separate boolean.

Original matrix:
```
1  1  1
1  0  1
1  1  1
```

Step 1: Check if row 0 or col 0 has any zero (store in booleans `row0`, `col0`).
Step 2: Scan from (1,1) — if `M[i][j]==0`, set `M[i][0]=0` and `M[0][j]=0`.
Step 3: Scan from (1,1) — if `M[i][0]==0` or `M[0][j]==0`, set `M[i][j]=0`.
Step 4: If `row0` is true, zero out first row. If `col0` is true, zero out first column.

| Phase | Matrix |
|-------|--------|
| Initial | [[1,1,1],[1,0,1],[1,1,1]] |
| After marking | M[1][0]=0, M[0][1]=0 |
| After zeroing | [[1,0,1],[0,0,0],[1,0,1]] |

## 🐌 Brute Force
Store all (row, col) positions of zeros in a set. Then for each stored position, zero out its row and column.
- **Time:** O(m×n×(m+n)) · **Space:** O(m+n)

Better brute force: use two boolean arrays `zeroRow[m]` and `zeroCol[n]`.
- **Time:** O(m×n) · **Space:** O(m+n)

## ⚡ Optimal
**In-place marking using first row/column as flags**:
- **Time:** O(m×n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We need to zero out rows and columns of any cell containing zero, in-place. The naive approach uses extra arrays to mark rows and columns to zero — O(m+n) space. For O(1) space, I repurpose the first row and first column as markers: if M[i][j] is zero, I set M[i][0] and M[0][j] to zero. But I first separately record whether row 0 and column 0 themselves had any zeros, since I'll be using them as markers. Then I zero the main matrix based on markers, and finally handle the first row and column. Time O(mn), space O(1)."

## 🔑 Pattern & Mnemonic
**Use matrix borders as flags** — avoid extra space by repurposing existing cells.
Mnemonic: **FIRST** — First row and col as markers, then zero Interior, Restore row/col last.

## ⚠️ Pitfalls
- Process first row and first column LAST, after using them as markers — otherwise you corrupt the marker values.
- The cell (0,0) is shared between first-row marker and first-column marker — handle with a separate `col0` boolean.
- Don't start the marking scan at (0,0) — start at (1,1) to avoid corrupting your markers.
- Zero propagation: if (0,0) is 0, it marks both entire first row and column in your scheme.

## ✍️ Your turn
1. Record `row0 = (any zero in first row)`, `col0 = (any zero in first column)`.
2. Scan `i=1..m-1, j=1..n-1`: if `M[i][j]==0`: `M[i][0]=0`, `M[0][j]=0`.
3. Scan `i=1..m-1, j=1..n-1`: if `M[i][0]==0` or `M[0][j]==0`: `M[i][j]=0`.
4. If `row0`: zero out entire first row. If `col0`: zero out entire first column.
5. Dry-run [[0,1,2],[3,4,5],[1,2,1]] in your notebook through all four steps.
