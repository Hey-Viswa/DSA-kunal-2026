# Populate Next Right Pointers
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP112
> **Companies:** Adobe, Amazon, Google, Microsoft, Oracle
> **LeetCode:** [populating-next-right-pointers-in-each-node](https://leetcode.com/problems/populating-next-right-pointers-in-each-node/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a perfect binary tree (all leaves at same level, all non-leaf nodes have two children), populate each node's `next` pointer to point to the next right node at the same level. If there is no next right node, set `next = null`. Initially all `next` pointers are null.

## 🧠 Intuition & Visualization
Use BFS level by level. For each level, link nodes left to right. Alternatively, since it's a **perfect** binary tree, use existing `next` pointers of the parent level to connect children without extra space.

```
Level 0:  1 → null
Level 1:  2 → 3 → null
Level 2:  4 → 5 → 6 → 7 → null
```

O(1) space approach: for each node `curr` at current level, link its children:
- `curr.left.next = curr.right`
- `curr.right.next = curr.next.left` (if `curr.next` exists)

| curr | curr.left.next = | curr.right.next = |
|------|------------------|-------------------|
| 1    | 2 → 3? No: 1.right | next(1) is null |
| 1    | 1.left.next=1.right (2→3) | 1.right.next = null |
| 2    | 2.left.next=2.right (4→5) | 2.right.next=2.next.left (5→6) |
| 3    | 3.left.next=3.right (6→7) | 3.right.next=null |

## 🐌 Brute Force
BFS with queue; link each level's nodes to the next.
- **Time:** O(N) · **Space:** O(N) queue

## ⚡ Optimal
Use already-set `next` pointers (no queue). Process level by level using the leftmost node of current level.
- **Time:** O(N) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"BFS naturally solves this with O(N) space. But since it's a perfect binary tree, we can do O(1) space: we process each level using the previously connected `next` pointers. For each node, connect its left child to right child, and its right child to its next node's left child. We traverse rightward using `next` pointers. This exploits the perfect tree structure — each level is already linked before we process the next. Time O(N), space O(1)."

## 🔑 Pattern & Mnemonic
**Pattern:** Level-by-level linkage using existing next pointers  
**Mnemonic:** "Use next pointers of current level to build next level's links — chain reaction downward."

## ⚠️ Pitfalls
- This O(1) trick works only for perfect binary trees. LeetCode problem II (general BT) requires different approach.
- When `curr.next` is null, `curr.right.next = null` (already default, but be explicit).
- Traverse rightward using `next`, not parent traversal.
- Start from leftmost node of each level.

## ✍️ Your turn
1. If root is null, return.
2. Let `leftmost = root`. While `leftmost.left != null` (not leaf level):
3. Traverse using `curr = leftmost`.
4. For each curr: `curr.left.next = curr.right`; if `curr.next != null`: `curr.right.next = curr.next.left`.
5. Advance `curr = curr.next`; when done, `leftmost = leftmost.left`.
Dry-run on a 3-level perfect tree in your notebook to verify all `next` links.
