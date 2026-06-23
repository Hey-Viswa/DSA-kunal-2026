# Shortest Bridge
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** Q070
> **Companies:** Atlassian
> **LeetCode:** [shortest-bridge](https://leetcode.com/problems/shortest-bridge/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
In a binary matrix where 1s form exactly two islands, find the minimum number of 0s that must be flipped to 1 to connect the two islands (i.e., the shortest bridge between them).

## 🧠 Intuition & Visualization
Two-phase approach:
1. **DFS** to find the first island, mark all its cells, add all to a BFS queue.
2. **BFS (multi-source)** expanding from the first island outward — the first time you reach a cell of the second island is the minimum bridge length.

Grid:
```
0 1 0
0 0 0
0 0 1
```

| BFS level | cells processed | hits island 2? |
|-----------|----------------|----------------|
| 0 (start) | (0,1) — island 1 source | enqueue neighbors (steps=1) |
| 1 | (0,0),(0,2),(1,1) | no — enqueue (1,0),(1,2),(2,1) (steps=2) |
| 2 | (1,0),(1,2),(2,1) | yes — (1,2)→(2,2) is island 2 → return **2** |

Answer: **2**

## 🐌 Brute Force
Find all cells of island 1 and island 2 as sets, then for each pair (cell1, cell2) compute Manhattan distance, return minimum - 1.
**Time:** O(m²n²) · **Space:** O(mn)

## ⚡ Optimal (DFS + BFS)
1. Scan until you find any `1`. DFS to find all cells of island 1, mark as 2 (or visited). Add all to BFS queue as layer 0.
2. BFS outward: for each 0 neighbor at layer d, enqueue as d+1. For each 1 neighbor (island 2), return current distance.
**Time:** O(mn) · **Space:** O(mn)

## 🎤 How to Explain to the Interviewer
"The problem is: find shortest path from any cell in island 1 to any cell in island 2, counting only the 0s crossed. I use DFS to identify and mark all cells in island 1, adding them all to a BFS queue simultaneously — this is multi-source BFS. I then expand level by level through 0s. The first time I hit a cell belonging to island 2 (an unmarked 1), the BFS level minus one is the answer. Time and space are both O(mn). Edge cases: islands touching — bridge of length 0, single cell islands."

## 🔑 Pattern & Mnemonic
**DFS to mark island 1 + multi-source BFS = shortest bridge.**
Mnemonic: "Phase 1: find and color. Phase 2: expand like ripples until you hit the other island."

## ⚠️ Pitfalls
- The DFS phase must mark island 1 distinctly (e.g., flip 1s to 2) so BFS can distinguish "already visited" from "island 2".
- Multi-source BFS: enqueue ALL cells of island 1 before starting BFS (not just one).
- Return `steps` when you encounter a cell of value 1 (not 2) in BFS — that's island 2.
- Make sure not to enqueue out-of-bounds cells.

## ✍️ Your turn
1. Scan the grid to find the first 1; DFS/flood-fill to mark all connected 1s as 2 and add them to queue.
2. While queue not empty: for each cell, explore 4 neighbors.
3. If neighbor is 1 (island 2), return current steps.
4. If neighbor is 0 (water), mark as 2, enqueue, steps++.
5. Dry-run the 3×3 example above level by level in your notebook.
