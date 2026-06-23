# Inorder Successor
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP117
> **Companies:** Bloomberg, Microsoft
> **LeetCode:** [inorder-successor-in-bst](https://leetcode.com/problems/inorder-successor-in-bst/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a BST and a node `p`, find the inorder successor of `p` — the node with the smallest key greater than `p.val`. Return null if no such node exists.

## 🧠 Intuition & Visualization
Two cases:
1. **p has a right subtree**: successor = leftmost node in p's right subtree.
2. **p has no right subtree**: successor = the last ancestor for which p is in the left subtree (the first ancestor greater than p going up).

Since BST: traverse from root, keep track of potential successor.

```
        5
       / \
      3   6
     / \
    2   4
```

Find successor of 3: p=3 has right subtree (4) → successor = leftmost of right = 4.  
Find successor of 4: p=4 has no right child → trace up: 4's parent is 3 (4>3, came from right, so 3 is not successor), then 3's parent is 5 (3<5, came from left, so 5 is potential successor). Answer: 5.

| Current | p.val=4 | curr.val | Direction | Candidate |
|---------|---------|----------|-----------|-----------|
| 5       | 4<5     | go left  | 5         |
| 3       | 4>3     | go right | —         |
| 4       | 4==4    | found p  | —         |

Successor = 5 (last node where we went left).

## 🐌 Brute Force
Inorder traversal, find p in the sorted order, return the next element.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
BST traversal: start at root, maintain `successor` when going left (potential candidate). Stop when reaching p's right subtree minimum.
- **Time:** O(H) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The inorder successor is the next larger node. If p has a right subtree, it's the leftmost node there. Otherwise, it's the lowest ancestor for which we took a left turn — that ancestor is greater than p and is the closest such value. I traverse from root: whenever I go left (curr.val > p.val), I record curr as a candidate successor. When I go right, no update. Stop at null. This is O(H) time, O(1) space. For balanced BST, O(log N). Brute force inorder is O(N)."

## 🔑 Pattern & Mnemonic
**Pattern:** BST traversal + track last left-turn ancestor  
**Mnemonic:** "Successor = either right subtree's min, OR the last time you turned left."

## ⚠️ Pitfalls
- Don't need actual node reference to p — just p's value is enough for navigation.
- If p is the maximum in BST, return null.
- This only works in BST, not general binary trees.
- The "last left turn" captures the O(1) space insight.

## ✍️ Your turn
1. Initialize `successor = null`, `curr = root`.
2. While `curr != null`: if `curr.val > p.val` → `successor = curr; curr = curr.left`.
3. Else `curr = curr.right`.
4. Return `successor`.
5. Dry-run finding successor of 2 in the tree above — expect 3. Trace in your notebook.
