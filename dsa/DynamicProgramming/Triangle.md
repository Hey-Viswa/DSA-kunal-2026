# Triangle
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** Q119
> **Companies:** Adobe
> **LeetCode:** [triangle](https://leetcode.com/problems/triangle/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a triangle array (list of lists), find the minimum path sum from top to bottom. At each step you may move to an adjacent number in the row below (index `i` or `i+1` from the current index). 

## 🧠 Intuition & Visualization
Bottom-up DP: start from the second-to-last row and work up. At each cell, the best you can do is pick the minimum of the two choices below and add to current value. By the time you reach the top, the answer is there.

**Example:**
```
   2
  3 4
 6 5 7
4 1 8 3
```

Bottom-up DP table (modifying in place starting from row 2 upward):

| Row | Before | After (pick min of [i], [i+1] below + self) |
|-----|--------|----------------------------------------------|
| 3 | [4,1,8,3] | (base) |
| 2 | [6,5,7] | [6+min(4,1), 5+min(1,8), 7+min(8,3)] = [7,6,10] |
| 1 | [3,4] | [3+min(7,6), 4+min(6,10)] = [9,10] |
| 0 | [2] | [2+min(9,10)] = [11] |

Answer: **11**.

## 🐌 Brute Force
Recursively explore all paths from top to bottom and return minimum. 2 choices at each level gives 2^n paths.

- **Time:** O(2^n)
- **Space:** O(n) recursion stack

## ⚡ Optimal
**Bottom-up DP (in-place or extra O(n) array):**
1. Copy the last row into a DP array.
2. From second-to-last row upward, for each index `j`: `dp[j] = triangle[i][j] + min(dp[j], dp[j+1])`.
3. Return `dp[0]`.

- **Time:** O(n²)
- **Space:** O(n) — only one row of DP

## 🎤 How to Explain to the Interviewer
"This is a classic bottom-up DP problem on a triangle. Starting from the last row, at each cell I compute the minimum cost to reach the bottom from that cell: it's the current value plus the minimum of the two choices in the row below. I work upward row by row. Since I only need the previous DP row at each step, I can use O(n) space by maintaining a single array and updating it in place from left to right. Time is O(n²) for n rows, space is O(n)."

## 🔑 Pattern & Mnemonic
**Bottom-up DP on triangle** — bubble the minimum cost upward.
Mnemonic: *"Start from bottom, each cell absorbs the best path below it."*

## ⚠️ Pitfalls
- Top-down memoization also works but needs O(n²) table if not careful.
- In bottom-up, iterate the inner loop from `j = 0` to `row_length - 1` (not the full bottom row length).
- "Adjacent" means same index or index+1 in the next row — not index-1.
- If modifying triangle in-place, restore afterward if needed (or use a copy).

## ✍️ Your turn
1. Copy last row of triangle into `int[] dp`.
2. Loop i from n-2 down to 0; for j from 0 to i: `dp[j] = triangle[i][j] + min(dp[j], dp[j+1])`.
3. Return `dp[0]`.
4. Dry-run the 4-row example above in your notebook.
5. Also handle edge case: single-element triangle returns that element.
