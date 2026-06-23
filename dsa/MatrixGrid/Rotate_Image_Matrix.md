# Rotate Image Matrix
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** Q058
> **Companies:** Google
> **LeetCode:** [rotate-image](https://leetcode.com/problems/rotate-image/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `n × n` 2D matrix, rotate it 90 degrees clockwise **in-place**. You may not allocate another 2D matrix.

## 🧠 Intuition & Visualization
90° clockwise rotation = **Transpose + Reverse each row**.

Original:
```
1 2 3
4 5 6
7 8 9
```

After transpose (swap [i][j] with [j][i]):
```
1 4 7
2 5 8
3 6 9
```

After reversing each row:
```
7 4 1
8 5 2
9 6 3
```

| Step | Matrix state |
|------|-------------|
| Input | [[1,2,3],[4,5,6],[7,8,9]] |
| Transpose | [[1,4,7],[2,5,8],[3,6,9]] |
| Rev rows | [[7,4,1],[8,5,2],[9,6,3]] |

## 🐌 Brute Force
Use an extra n×n matrix: `result[j][n-1-i] = matrix[i][j]`, then copy back.
**Time:** O(n²) · **Space:** O(n²)

## ⚡ Optimal (In-place)
1. Transpose: for `i` in [0,n), for `j` in [i+1,n): swap `matrix[i][j]` and `matrix[j][i]`.
2. Reverse each row: for each row, two-pointer swap.
**Time:** O(n²) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"Rotating 90 degrees clockwise can be decomposed into two steps that are each easy to do in-place: first transpose the matrix — swap matrix[i][j] with matrix[j][i] for all i<j — then reverse each row. I can verify: element at (i,j) ends up at (j, n-1-i) after these two steps, which is exactly the 90° clockwise mapping. Time O(n²), space O(1). Edge case: 1×1 matrix is a no-op."

## 🔑 Pattern & Mnemonic
**90° CW = Transpose + Reverse rows. 90° CCW = Transpose + Reverse columns.**
Mnemonic: "Transpose then flip rows = clockwise. Just remember the order."

## ⚠️ Pitfalls
- Transpose only swaps `i < j` pairs (don't swap both ways — you'd undo yourself).
- Confusing CW vs CCW: CCW = transpose + reverse columns (not rows).
- For non-square matrices, this exact approach doesn't work (but problem guarantees n×n).

## ✍️ Your turn
1. Loop `i` from 0 to n-1, `j` from i+1 to n-1: swap `[i][j]` and `[j][i]`.
2. For each row, reverse it in-place with two pointers.
3. Verify with a 2×2 matrix [[1,2],[3,4]] → expect [[3,1],[4,2]].
4. Dry-run the 3×3 example above fully in your notebook.
