# Sum in a Matrix
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** Q132
> **Companies:** Adobe
> **LeetCode:** [sum-in-a-matrix](https://leetcode.com/problems/sum-in-a-matrix/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `m × n` integer matrix `nums`, you perform the following operation until the matrix is empty: choose the maximum value in each row, remove those values, then add the maximum among all removed values to the score. Return the final score.

## 🧠 Intuition & Visualization
Sort each row. Then, column by column from the rightmost (largest values), the maximum across all rows is the column maximum. You're essentially finding the max of each column after sorting each row.

**Example:**
```
nums = [[7,2,1],[6,4,2],[6,5,3],[3,2,1]]
```

Sort each row:
| Row | Sorted |
|-----|--------|
| 0 | [1,2,7] |
| 1 | [2,4,6] |
| 2 | [3,5,6] |
| 3 | [1,2,3] |

Column maxima (right to left = operation rounds):
| Col | Values | Max | Adds to score |
|-----|--------|-----|---------------|
| 2 | 7,6,6,3 | 7 | 7 |
| 1 | 2,4,5,2 | 5 | 5 |
| 0 | 1,2,3,1 | 3 | 3 |

Score = 7 + 5 + 3 = **15**.

## 🐌 Brute Force
Simulate: repeatedly find max of each row, collect them, find max of collected, add to score, remove those elements. Each round takes O(m×n) → O(m×n²) total.

- **Time:** O(m × n²)
- **Space:** O(m × n)

## ⚡ Optimal
**Sort rows + column max:**
1. Sort each row ascending.
2. For each column index j from 0 to n-1: find `max(nums[0][j], nums[1][j], ..., nums[m-1][j])`.
3. Sum all column maxima.

- **Time:** O(m × n log n) — for sorting rows
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"In each round, we pick the max from each row. After sorting each row, the max in each row is always the rightmost remaining element — so in round 1 we pick the last column of each sorted row. Sorting rows makes the problem equivalent to summing column maxima. I sort each row in O(n log n), then scan each column to find its max. Total time O(m × n log n), space O(1) if sorting in-place."

## 🔑 Pattern & Mnemonic
**Sort rows + column-wise aggregation** — reframe the simulation as a sorted matrix query.
Mnemonic: *"Sort rows, then each column's max is one round of the game."*

## ⚠️ Pitfalls
- Sort each row independently (not the whole matrix).
- After sorting, iterate by columns (not rows) to compute round scores.
- Score accumulates across all n columns.
- Handle edge case: single row or single column.

## ✍️ Your turn
1. Sort each row of nums ascending.
2. Initialize score=0.
3. For j from 0 to n-1: find max of nums[i][j] across all rows i; add to score.
4. Return score.
5. Dry-run the 4×3 example above in your notebook.
