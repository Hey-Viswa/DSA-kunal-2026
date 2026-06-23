# Invert Binary Tree
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Trees` · **ID:** Q045
> **Companies:** Google
> **LeetCode:** [invert-binary-tree](https://leetcode.com/problems/invert-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, invert (mirror) the tree and return its root. Inverting means swapping the left and right children of every node.

## 🧠 Intuition & Visualization
Recursively swap left and right children at every node. Post-order or pre-order both work.

Original tree:
```
    4
   / \
  2   7
 / \ / \
1  3 6  9
```

After inversion:
```
    4
   / \
  7   2
 / \ / \
9  6 3  1
```

| Node | Action |
|------|--------|
| 4 | swap(left=2, right=7) → left=7, right=2 |
| 7 | swap(left=6, right=9) → left=9, right=6 |
| 2 | swap(left=1, right=3) → left=3, right=1 |
| Leaves | no children to swap |

## 🐌 Brute Force
Same as optimal in this case — tree traversal is inherently O(n). There's no sub-optimal approach since every node must be visited.

## ⚡ Optimal
Recursive DFS (pre-order or post-order): swap children at each node.
- **Time:** O(n) — visit every node once
- **Space:** O(h) — recursion stack, h = height (O(log n) balanced, O(n) skewed)

Steps:
1. Base case: if `root == null`, return null.
2. Swap `root.left` and `root.right`.
3. Recursively invert `root.left`.
4. Recursively invert `root.right`.
5. Return `root`.

Iterative BFS approach also works — push nodes into queue, swap children as you process each.

## 🎤 How to Explain to the Interviewer
"Inverting a binary tree means mirroring it — every node's left and right children are swapped. The recursive approach is clean: base case is null, then swap the two children, then recursively invert each subtree. Time is O(n) since every node is visited exactly once. Space is O(h) for the recursion stack. An iterative BFS solution uses a queue — enqueue root, process each node by swapping its children and enqueuing them. Both are O(n) time. The famous anecdote: this is the problem that once tripped up a Google engineer whose work was rejected because he couldn't do it in an interview."

## 🔑 Pattern & Mnemonic
**Post/Pre-order DFS with left-right swap at each node**
Mnemonic: "Invert as you go — swap first, recurse into both."

## ⚠️ Pitfalls
- Forgetting the base case `root == null` → NullPointerException.
- Swapping AFTER recursing (post-order) vs BEFORE (pre-order) — both work, but make sure you're consistent.
- Thinking the tree needs to be rebuilt — it's modified in-place, just swap pointers.

## ✍️ Your turn
1. Handle null root → return null.
2. Swap `root.left` and `root.right` (use a temp variable).
3. Recursively call `invert(root.left)` and `invert(root.right)`.
4. Return `root`.
5. Dry-run the example tree `[4,2,7,1,3,6,9]` → expected `[4,7,2,9,6,3,1]` in level-order.
