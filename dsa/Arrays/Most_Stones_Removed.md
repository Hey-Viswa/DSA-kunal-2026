# Most Stones Removed
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP153
> **Companies:** Paytm
> **LeetCode:** [most-stones-removed-with-same-row-or-column](https://leetcode.com/problems/most-stones-removed-with-same-row-or-column/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
On a 2D plane, you have `n` stones at given `(row, col)` positions. A stone can be removed if it shares a row or column with at least one other remaining stone. Return the maximum number of stones that can be removed.

## 🧠 Intuition & Visualization
Two stones that share a row or column are "connected" — they can always be reduced to one remaining stone (the last one in a connected component). So the answer is `n - (number of connected components)`.

Use **Union-Find**: treat each unique row and each unique column as a node. Union a stone's row-node with its column-node. Count the number of distinct components that contain at least one stone.

**Example:** stones = `[(0,0),(0,1),(1,0)]`

| Stone | Row node | Col node | Union |
|-------|----------|----------|-------|
| (0,0) | row_0 | col_0 | row_0 ↔ col_0 |
| (0,1) | row_0 | col_1 | row_0 ↔ col_1 (merges with col_0) |
| (1,0) | row_1 | col_0 | row_1 ↔ col_0 (merges with row_0 group) |

All 3 stones in 1 component → can remove 3 - 1 = 2 stones. ✓

## 🐌 Brute Force
Simulate stone removal greedily: repeatedly find a removable stone and remove it until none remain. Hard to implement correctly and O(n²) per step.
- **Time:** O(n³) or worse
- **Space:** O(n)

## ⚡ Optimal
**Union-Find (Disjoint Set Union):**
1. For each stone `(r, c)`, union the row-node `r` with the column-node `c + offset` (offset to distinguish rows from cols, e.g., 10001).
2. Track which rows/cols have been seen.
3. Count the number of distinct components among seen nodes.
4. Answer = n - number of components.

- **Time:** O(n · α(n)) ≈ O(n)
- **Space:** O(n) for parent array

## 🎤 How to Explain to the Interviewer
"The key insight is that any connected group of stones — where connectivity means sharing a row or column — can always be reduced to exactly one stone. So the maximum removals is n minus the number of connected components. I model this with Union-Find: for each stone, I union its row and column as if they were nodes. I use an offset to avoid collisions between row and column IDs. After processing all stones, I count how many unique components contain at least one stone — that's the number of stones we must leave behind. Time is nearly O(n) with path compression."

## 🔑 Pattern & Mnemonic
**Union-Find on implicit graph** — treat row/col indices as nodes, stones define edges.
Mnemonic: "Stones connected = same component = leave one, remove rest."

## ⚠️ Pitfalls
- Row and column IDs may overlap numerically — add a large offset (e.g., 10001) to column IDs.
- Count components only for rows/columns that actually have stones (use a visited set).
- If all stones are in one component, you can remove n-1.
- Single stone: answer is 0.

## ✍️ Your turn
1. Initialize Union-Find with size `20002` (or max row + max col + 1).
2. For each stone `(r,c)`, union `r` with `c + 10001`. Record seen nodes.
3. Count distinct root values among seen nodes using a HashSet.
4. Return `n - numComponents`.
5. Dry-run `[(0,0),(0,1),(1,0)]` tracing union operations and root counts in your notebook.
