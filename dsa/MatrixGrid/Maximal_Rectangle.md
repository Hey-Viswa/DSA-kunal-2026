# Maximal Rectangle
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `MatrixGrid` · **ID:** Q054
> **Companies:** Google
> **LeetCode:** [maximal-rectangle](https://leetcode.com/problems/maximal-rectangle/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `m × n` binary matrix of `'0'`s and `'1'`s, find the largest rectangle containing only `'1'`s and return its area.

## 🧠 Intuition & Visualization
Reduce to "Largest Rectangle in Histogram" row by row. Build a `heights[]` array where `heights[j]` = number of consecutive 1s ending at the current row in column j. Then run the histogram area algorithm on each row.

Matrix:
```
1 0 1 0 0
1 0 1 1 1
1 1 1 1 1
1 0 0 1 0
```

| Row | heights[] | max area from histogram |
|-----|-----------|------------------------|
| 0 | [1,0,1,0,0] | 1 |
| 1 | [2,0,2,1,1] | 3 |
| 2 | [3,1,3,2,2] | **6** |
| 3 | [4,0,0,3,0] | 4 |

Answer = 6.

## 🐌 Brute Force
For every pair of rows and columns forming a top-left / bottom-right corner, check if the submatrix is all 1s.
**Time:** O(m²n²) · **Space:** O(1)

## ⚡ Optimal
Build running `heights[]` in O(mn). For each row apply the monotonic stack histogram algorithm in O(n). Total O(mn) time, O(n) space.

Histogram algorithm: use a stack of indices; for each bar, pop while `heights[top] >= heights[i]`, compute area = `heights[top] * (i - stack.peek() - 1)`, track max.

**Time:** O(mn) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"This problem is 'Largest Rectangle in Histogram' applied row by row. I maintain a heights array where each cell stores how many consecutive 1s appear above and including the current row in that column. Each row then becomes a histogram problem, which I solve in O(n) using a monotonic stack. So overall it's O(mn) time and O(n) space. Edge cases: all zeros returns 0, single row of all ones, single column."

## 🔑 Pattern & Mnemonic
**Row-by-row histogram reduction + monotonic stack.**
Mnemonic: "Each row is a histogram; stack gives the max rectangle."

## ⚠️ Pitfalls
- Reset `heights[j] = 0` when `matrix[i][j] == '0'` (don't carry previous height).
- Off-by-one in the width calculation: `width = i - stack.peek() - 1` (need a sentinel -1 at the stack bottom).
- The histogram algorithm itself: handling the remaining elements in the stack after the loop.

## ✍️ Your turn
1. Initialize `heights[n] = 0`.
2. For each row: update `heights[j]` (+1 if '1', else 0).
3. Run largest-rectangle-in-histogram on `heights[]` using a monotonic stack.
4. Track the global maximum across all rows.
5. Dry-run row 2 of the example above ([3,1,3,2,2]) through the stack in your notebook.
