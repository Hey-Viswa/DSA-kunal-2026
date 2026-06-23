# Check if BT Mirror of itself or not
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP093
> **Companies:** Adobe, Amazon, Apple, Google, Linkedin, Meta, Microsoft
> **LeetCode:** [symmetric-tree](https://leetcode.com/problems/symmetric-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, determine if the tree is a mirror of itself (symmetric about its center). This is the same as LeetCode 101 — Symmetric Tree.

## 🧠 Intuition & Visualization
A tree is a mirror of itself if the left and right subtrees are mirror images. Two trees (or subtrees) are mirrors if:
- Both are null (base: yes, mirror).
- Both have the same root value AND left of one is mirror of right of the other.

```
Symmetric:          Not symmetric:
      1                  1
     / \                / \
    2   2              2   2
   / \ / \              \   \
  3  4 4  3              3   3
```

| Pairs checked | Values | Mirror? |
|---------------|--------|---------|
| (2, 2) | equal | Continue |
| (3 of left, 3 of right) | equal | Yes — leaves |
| (4 of left, 4 of right) | equal | Yes — leaves |
| Final | | **Yes, symmetric** |

## 🐌 Brute Force
Collect inorder of the tree and check if it's a palindrome (doesn't always work for trees with duplicate values — ambiguous).
- Not reliably correct for all cases.

## ⚡ Optimal
**Recursive mirror check** — helper `isMirror(left, right)`:
- Both null → true
- One null → false
- Values differ → false
- Recurse: isMirror(left.left, right.right) AND isMirror(left.right, right.left)

Call as `isMirror(root.left, root.right)`.

- **Time:** O(n) · **Space:** O(h)

**Iterative:** Use a queue — enqueue pairs (left.left, right.right) and (left.right, right.left) repeatedly.

## 🎤 How to Explain to the Interviewer
"A tree is symmetric if the left and right subtrees are mirror images. I define a helper taking two nodes and check: both null is true, one null is false, unequal values is false, then cross-recurse — left's left with right's right, and left's right with right's left. Main function calls this helper with root.left and root.right. O(n) time, O(h) space for recursion. Edge case: null tree and single node are both symmetric."

## 🔑 Pattern & Mnemonic
**Cross-recursion** — "Outer edges mirror, inner edges mirror."
Memory hook: "Left.left ↔ Right.right and Left.right ↔ Right.left."

## ⚠️ Pitfalls
- Root itself is not compared to anything — the helper starts with root.left and root.right.
- Both null at the same time is true — careful not to return false for this case.
- Iterative version: dequeue two nodes at a time, check in pairs.

## ✍️ Your turn
1. Write `isMirror(Node l, Node r)` with the four conditions.
2. Call it from `isSymmetric(root)` as `isMirror(root.left, root.right)`.
3. Try iterative version: BFS queue holds pairs, dequeue pair, check, enqueue (l.left,r.right) and (l.right,r.left).
4. Test on: `[1,2,2,3,4,4,3]` (symmetric) and `[1,2,2,null,3,null,3]` (not symmetric).
