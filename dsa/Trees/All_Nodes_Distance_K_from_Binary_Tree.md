# All Nodes Distance K from Binary Tree
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** Q022
> **Companies:** Amazon
> **LeetCode:** [all-nodes-distance-k-in-binary-tree](https://leetcode.com/problems/all-nodes-distance-k-in-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, a target node, and an integer `k`, return a list of all node values that are exactly distance `k` from the target node. Distance is the number of edges between nodes. Nodes can be in the target's subtree OR reached by going up to an ancestor.

## 🧠 Intuition & Visualization
The challenge is that trees only have downward edges, but distance-k nodes can be **above** the target. Solution: convert the tree to an **undirected graph** (add parent pointers), then do a **BFS from target** for exactly k levels.

**Example tree:**
```
       3
      / \
     5   1
    / \ / \
   6  2 0  8
     / \
    7   4
```
Target = 5, k = 2. BFS from 5:
- Distance 1: 6, 2, 3 (parent of 5)
- Distance 2: 7, 4, 1 (via parent 3)

| BFS Level | Nodes added | From |
|-----------|-------------|------|
| 0         | [5]         | start |
| 1         | [6, 2, 3]   | children of 5 + parent 3 |
| 2         | [7, 4, 1]   | children of 2 + child of 3 (excluding 5) |

Answer: [7, 4, 1]

## 🐌 Brute Force
For every node in the tree, compute its distance to the target (LCA-based distance). Collect all at distance k.
- **Time:** O(n²) — n nodes, each O(n) distance calc  
- **Space:** O(n)

## ⚡ Optimal
**Parent Map + BFS:**
1. DFS to build a `parent` map: `parentMap[node] = node's parent`
2. BFS from target node, treating each node's left child, right child, and parent as neighbors
3. Use a `visited` set to avoid revisiting
4. After k levels of BFS, collect all current queue nodes' values

- **Time:** O(n) — DFS + BFS each visit every node once  
- **Space:** O(n) — parent map + visited set + queue

## 🎤 How to Explain to the Interviewer
"Binary trees only have downward edges, but distance-k nodes can be above the target via ancestor paths. My approach: first DFS the whole tree to record each node's parent in a HashMap. Then BFS from the target treating each node's left child, right child, and parent as neighbors — like an undirected graph. I use a visited set to prevent going back. After exactly k BFS levels, I collect all remaining nodes in the queue. Time and space are both O(n). Edge cases: target is root (no parent), k=0 returns just the target, target has no distance-k descendants (answer might come entirely from ancestor direction)."

## 🔑 Pattern & Mnemonic
**Tree to Graph conversion** — add parent pointers to enable upward traversal, then BFS freely.

Mnemonic: *"Trees are one-way streets. Add parent map → make it bidirectional → BFS."*

## ⚠️ Pitfalls
- Not tracking visited nodes → infinite loop going parent→child→parent→...
- Forgetting to handle the case where `target` is null
- Checking `node != null` before adding to BFS queue (leaf nodes have null children)
- k=0 should return `[target.val]` — handle before BFS or let BFS handle naturally

## ✍️ Your turn
1. DFS to build `Map<TreeNode, TreeNode> parent`
2. BFS from target: queue starts with [target], visited = {target}
3. Repeat k times: for each node in current level, add unvisited left, right, parent to next queue
4. After k iterations, collect all node values in the queue
5. Dry-run the example tree with target=5, k=2 in your notebook — draw BFS levels
