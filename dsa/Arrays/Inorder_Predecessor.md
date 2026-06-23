# Inorder Predecessor
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP118
> **Companies:** Meta, Microsoft
> **LeetCode:** [inorder-successor-in-bst](https://leetcode.com/problems/inorder-successor-in-bst/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a BST and a node `p`, find the inorder predecessor of `p` — the node with the largest key less than `p.val`. Return null if no such node exists. (This is the mirror of Inorder Successor.)

## 🧠 Intuition & Visualization
Two cases (mirror of successor):
1. **p has a left subtree**: predecessor = rightmost node in p's left subtree.
2. **p has no left subtree**: predecessor = last ancestor for which p is in the right subtree (last right-turn ancestor).

Navigate from root; when going right (curr.val < p.val), record curr as candidate.

```
        5
       / \
      3   6
     / \
    2   4
```

Find predecessor of 4: p=4 has left child? No. Navigate: 5→go left (5>4, no candidate), 3→go right (3<4, candidate=3), 4→found. Answer: 3.
Find predecessor of 5: p=5 has left subtree (3). Rightmost of left = 4. Answer: 4.

| curr | p.val=4 | curr.val | Direction  | Candidate |
|------|---------|----------|------------|-----------|
| 5    | 4<5     | go left  | no update  | null      |
| 3    | 4>3     | go right | pred=3     | 3         |
| 4    | 4==4    | found    | —          | 3         |

## 🐌 Brute Force
Inorder traversal into array, find p, return the previous element.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
BST traversal: go right when `curr.val < p.val` (record as candidate), go left when `curr.val >= p.val`.
- **Time:** O(H) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"Predecessor is the mirror of successor. If p has a left subtree, it's the rightmost node there. Otherwise it's the last ancestor where we took a right turn — meaning we were at a node smaller than p and moved right. I traverse from root: whenever `curr.val < p.val`, record curr as candidate and go right. Otherwise go left. The recorded candidate is the answer. O(H) time, O(1) space."

## 🔑 Pattern & Mnemonic
**Pattern:** BST traversal + track last right-turn ancestor  
**Mnemonic:** "Predecessor = either left subtree's max, OR the last time you turned right (went bigger)."

## ⚠️ Pitfalls
- Exact mirror of successor logic — flip the comparison direction.
- If p is the minimum, return null.
- Don't confuse: for predecessor, right turn = candidate; for successor, left turn = candidate.
- `curr.val == p.val` handling: navigate into left subtree to find left subtree's max.

## ✍️ Your turn
1. Initialize `predecessor = null`, `curr = root`.
2. While `curr != null`: if `curr.val < p.val` → `predecessor = curr; curr = curr.right`.
3. Else `curr = curr.left`.
4. Return `predecessor`.
5. Dry-run finding predecessor of 6 in the tree above — expect 5. Trace in your notebook.
