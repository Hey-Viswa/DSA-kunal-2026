# Kth Level of Tree
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP097
> **Companies:** Adobe, Amazon, Flipkart, Google, Intuit, Linkedin, Meta, Morganstanley, Oracle, Salesforce
> **LeetCode:** [kth-largest-level-sum-in-a-binary-tree](https://leetcode.com/problems/kth-largest-level-sum-in-a-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree and an integer K, print or return all nodes at the **Kth level** of the tree (1-indexed, where root is level 1). (Note: the canonical Apna College version asks to print nodes at level K; the LeetCode link given is the closest match about level sums.)

## 🧠 Intuition & Visualization
This is a direct extension of level-order traversal. Run BFS, keep a level counter, and when the counter reaches K, collect and return those nodes.

Alternatively, use DFS with a depth parameter: when depth == K, add the node's value.

**Example tree:** `[1,2,3,4,5,6,7]`, K = 3

| Level | Nodes |
|-------|-------|
| 1 | 1 |
| 2 | 2, 3 |
| **3** | **4, 5, 6, 7** |

Result: `[4, 5, 6, 7]`

## 🐌 Brute Force
Run full BFS collecting all levels (as in Level Order Traversal), then return result[K-1].
- **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**BFS with early exit** — same BFS level logic, but break/return as soon as you complete processing level K. This avoids processing nodes beyond level K.
- **Time:** O(nodes up to level K) · **Space:** O(width at level K)

Or **DFS with depth** — pass depth as parameter, collect node when depth == K.
- **Time:** O(n) worst case · **Space:** O(h)

## 🎤 How to Explain to the Interviewer
"I can solve this with BFS or DFS. BFS approach: track the level counter alongside the queue. When the current level equals K, collect all nodes in the queue at that snapshot and return. This can exit early without processing deeper levels. DFS approach: traverse recursively with a depth counter; when depth equals K, add to result. BFS is better for early exit, DFS uses less space for deep narrow trees. O(n) time, O(width at level K) space for BFS."

## 🔑 Pattern & Mnemonic
**Level Order with early exit** — "BFS but stop at level K."
Memory hook: "Each BFS iteration = one floor of the tree. Stop at floor K."

## ⚠️ Pitfalls
- Off-by-one: root is level 1 (or 0 depending on problem statement — clarify).
- K larger than tree height: return empty or handle gracefully.
- BFS level counter starts at 1 when you pop the root (or 0 — be consistent with the problem).

## ✍️ Your turn
1. Start BFS with queue = [root], level = 1.
2. Each outer iteration: capture size, process all nodes at this level. If level == K, collect and return.
3. Otherwise increment level, continue BFS.
4. Also write DFS version: `dfs(node, depth, k, result)` — add val when depth == k.
5. Dry-run `[1,2,3,4,5,6,7]` with K=2 → should get [2,3]; K=3 → [4,5,6,7].
