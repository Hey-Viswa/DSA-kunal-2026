# Level Order
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP096
> **Companies:** Adobe, Amazon, Google, Meta, Microsoft
> **LeetCode:** [binary-tree-level-order-traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the **level-order traversal** of its nodes' values (i.e., from left to right, level by level). Return the result as a list of lists, where each inner list contains the values at one level.

## 🧠 Intuition & Visualization
Use a **queue (BFS)**. Process all nodes at the current level before moving to the next. The trick to separate levels: note the queue size at the start of each level — process exactly that many nodes, then the remaining nodes in the queue are the next level.

**Example tree:** `[3,9,20,null,null,15,7]`

| Level | Queue before | Nodes processed | Output |
|-------|-------------|-----------------|--------|
| 0 | [3] | 3 (size=1) | [3] |
| 1 | [9, 20] | 9, 20 (size=2) | [9,20] |
| 2 | [15, 7] | 15, 7 (size=2) | [15,7] |

Result: `[[3],[9,20],[15,7]]`

## 🐌 Brute Force
DFS with depth tracking — pass current depth as parameter, add node to result[depth] list. Less intuitive but works.
- **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**BFS with level separation** — queue + size trick. At the start of each level, record `levelSize = queue.size()`. Process exactly levelSize nodes, adding their children to the queue.
- **Time:** O(n) · **Space:** O(n) — at most n/2 nodes in queue at once (last level)

## 🎤 How to Explain to the Interviewer
"Level-order traversal naturally maps to BFS. I use a queue, starting with the root. At each iteration, I record the current queue size as levelSize — these are all the nodes at the current level. I process exactly levelSize nodes, collecting their values, and enqueue their children. After processing the level, I add the collected values as one inner list. O(n) time and O(n) space. Edge cases: null root returns empty list; single node returns [[root.val]]."

## 🔑 Pattern & Mnemonic
**BFS with levelSize snapshot** — "Freeze the queue size, drain that batch, repeat."
Memory hook: "Snapshot size → drain that many → next level."

## ⚠️ Pitfalls
- Capturing `levelSize = queue.size()` BEFORE the inner loop, not inside it (queue grows during processing).
- Only enqueue non-null children to avoid null entries in the queue.
- Root null: return empty list immediately.

## ✍️ Your turn
1. Initialize queue with root (if not null).
2. While queue not empty: capture `size = queue.size()`, create currentLevel list, loop `size` times: poll node, add val to currentLevel, enqueue non-null children.
3. Add currentLevel to result.
4. Dry-run `[1,2,3,4,5,6,7]` (complete binary tree) — confirm 3 levels: [1], [2,3], [4,5,6,7].
5. Also implement the DFS variant with depth index for comparison.
