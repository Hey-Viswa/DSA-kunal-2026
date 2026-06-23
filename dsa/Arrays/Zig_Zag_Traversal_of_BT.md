# Zig Zag Traversal of BT
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP104
> **Companies:** Amazon, Flipkart, GoldmanSachs, Google, Meta, Oracle, Salesforce, Uber
> **LeetCode:** [binary-tree-zigzag-level-order-traversal](https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the zigzag level-order traversal of its nodes' values. Level 0 goes left→right, level 1 goes right→left, level 2 goes left→right, and so on.

## 🧠 Intuition & Visualization
Standard BFS level-order traversal with a direction flag that flips each level. Use a `deque` to efficiently add values to front or back depending on direction.

| Level | Direction | Queue output | Result row |
|-------|-----------|-------------|------------|
| 0     | L→R       | [3]         | [3]        |
| 1     | R→L       | [9, 20]     | [20, 9]    |
| 2     | L→R       | [15, 7]     | [15, 7]    |

Tree: root=3, left=9, right=20, 20's children=15,7.

## 🐌 Brute Force
Do normal BFS, collect each level, then reverse alternate levels before adding to result.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
BFS with a `leftToRight` boolean flag. Use a deque for each level: if L→R, add to back; if R→L, add to front. Flip flag after each level.
- **Time:** O(N) · **Space:** O(N)

## 🎤 How to Explain to the Interviewer
"This is a variant of level-order BFS. Brute force collects each level normally and reverses odd-numbered levels. The optimal insight: use a deque for each level row — when going left-to-right, append to the back; when going right-to-left, prepend to the front. This builds each row in the correct order without needing a separate reverse. I flip a boolean after every level. Time and space are both O(N). Edge case: empty tree returns empty list, single node returns [[val]]."

## 🔑 Pattern & Mnemonic
**Pattern:** BFS + deque direction control  
**Mnemonic:** "Zigzag = BFS + flip a coin each level. Use deque so you never reverse — just add to the right end."

## ⚠️ Pitfalls
- Don't reverse after collecting; insert into deque at the correct end instead.
- The flag must flip per level, not per node.
- Level 0 (root) is typically left→right.
- Empty tree: return `[]`, not `[[]]`.

## ✍️ Your turn
1. Initialize BFS queue with root, and `leftToRight = true`.
2. For each level: create a deque. Dequeue all nodes at this level.
3. For each node: if `leftToRight`, add to back of deque; else add to front.
4. Add children to BFS queue in normal L→R order.
5. Convert deque to list, add to result. Flip `leftToRight`.
Dry-run on `[3,9,20,null,null,15,7]` in your notebook — expect `[[3],[20,9],[15,7]]`.
