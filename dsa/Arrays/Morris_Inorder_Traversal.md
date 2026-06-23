# Morris Inorder Traversal
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP089
> **Companies:** Adobe, Amazon, Apple, Google, Meta, Microsoft, Uber
> **LeetCode:** [binary-tree-inorder-traversal](https://leetcode.com/problems/binary-tree-inorder-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Perform inorder traversal of a binary tree in **O(1) extra space** (excluding the output array), without using recursion or an explicit stack. This is the Morris Traversal algorithm.

## 🧠 Intuition & Visualization
The trick: **temporarily thread the tree** — link the rightmost node of a node's left subtree to that node (creating a temporary right-pointer thread). Then when you reach that rightmost node again via the thread, you know you've finished the left subtree, so you visit the current node and cut the thread.

**Example tree:**
```
     4
    / \
   2   6
  / \
 1   3
```

| Step | curr | Action | Thread created? | Output |
|------|------|---------|-----------------|--------|
| 1 | 4 | Left exists, find inorder predecessor of 4 = 3 | 3→4 | |
| 2 | 2 | Left exists, find predecessor of 2 = 1 | 1→2 | |
| 3 | 1 | No left, visit 1, go right (via thread to 2) | | [1] |
| 4 | 2 | Thread found (1→2), cut thread, visit 2, go right | cut 1→2 | [1,2] |
| 5 | 3 | No left, visit 3, go right (via thread to 4) | | [1,2,3] |
| 6 | 4 | Thread found (3→4), cut thread, visit 4, go right | cut 3→4 | [1,2,3,4] |
| 7 | 6 | No left, visit 6 | | [1,2,3,4,6] |

## 🐌 Brute Force
Standard iterative inorder with an explicit stack.
- **Time:** O(n) · **Space:** O(h)

## ⚡ Optimal
**Morris Traversal** — no stack, no recursion, O(1) extra space. Uses temporary right-pointer threads.
- **Time:** O(n) — each node visited at most twice · **Space:** O(1)

**Algorithm:**
1. curr = root
2. While curr != null:
   - If curr has no left child: visit curr, move right.
   - Else: find inorder predecessor (rightmost in left subtree). If predecessor.right is null: thread it to curr, go left. If predecessor.right is curr: unthread it, visit curr, go right.

## 🎤 How to Explain to the Interviewer
"Morris Traversal achieves O(1) space by temporarily modifying the tree. For a node with a left subtree, I find its inorder predecessor — the rightmost node in its left subtree — and create a right-pointer thread back to the current node. Then I go left. When I encounter a node whose predecessor already has a thread pointing back to me, I know I've fully processed the left subtree, so I unthread, visit, and go right. O(n) time since each node is visited at most twice, O(1) space."

## 🔑 Pattern & Mnemonic
**Threading + unthreading** — "Leave a breadcrumb, follow it back, erase it."
Memory hook: "First visit = thread and descend left. Second visit = unthread and visit node."

## ⚠️ Pitfalls
- Must correctly identify the predecessor: go left once, then keep going right (but NOT to a thread).
- When finding predecessor, stop when `predecessor.right == null OR predecessor.right == curr` — the second condition detects an existing thread.
- Forgetting to unthread before moving right causes infinite loops.

## ✍️ Your turn
1. Start with the standard iterative inorder to build confidence.
2. Implement Morris: curr = root, while loop with the two cases above.
3. Finding predecessor: `pre = curr.left; while (pre.right != null && pre.right != curr) pre = pre.right;`
4. Dry-run `[4,2,6,1,3]` in your notebook, drawing threads being created and cut.
