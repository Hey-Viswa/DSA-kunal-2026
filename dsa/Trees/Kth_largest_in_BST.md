# Kth largest in BST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP107
> **Companies:** Adobe, Airbnb, Amazon, Apple, Google, Meta, Samsung
> **LeetCode:** [kth-largest-element-in-a-bst](https://leetcode.com/problems/kth-largest-element-in-a-bst/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a BST and an integer k, return the k-th largest element in the BST. Elements are 1-indexed (k=1 gives the largest).

## 🧠 Intuition & Visualization
In a BST, inorder traversal gives nodes in ascending order. To get the k-th largest, do **reverse inorder** (Right → Node → Left) and return the k-th node visited.

```
        5
       / \
      3   6
     / \
    2   4
```

Reverse inorder: 6, 5, 4, 3, 2.  
k=2 → answer is 5.

| Step | Node | Count |
|------|------|-------|
| 1    | 6    | 1     |
| 2    | 5    | 2 ← k=2, return 5 |

## 🐌 Brute Force
Do normal inorder into an array, return `array[n-k]`.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
Reverse inorder DFS (Right → Root → Left) with a counter. Stop as soon as count == k.
- **Time:** O(H + k) average · **Space:** O(H) stack, O(1) extra

## 🎤 How to Explain to the Interviewer
"BST inorder gives ascending order; reverse inorder gives descending order. Brute force: collect all values in inorder and index from the end. Optimal insight: reverse inorder visits largest first, so I maintain a counter and stop at the k-th visit. No extra array needed. Time is O(H+k) and space is O(H) for the stack. Edge cases: k must be valid (1 ≤ k ≤ n), and I should short-circuit once found."

## 🔑 Pattern & Mnemonic
**Pattern:** Reverse inorder traversal with early stop  
**Mnemonic:** "BST largest first = Right first. Count down to k."

## ⚠️ Pitfalls
- Doing inorder and returning `array[n-k]` wastes space — use reverse inorder.
- Forgetting to short-circuit after finding the answer wastes time.
- k=1 should return the maximum (rightmost node).
- If k > number of nodes, behavior is undefined — clarify with interviewer.

## ✍️ Your turn
1. Initialize `count = 0` and `result = -1`.
2. Write `reverseInorder(node)`: recurse right first, then process node, then recurse left.
3. When processing node: `count++`. If `count == k`, set `result = node.val` and return (short-circuit).
4. Call `reverseInorder(root)` and return `result`.
5. Dry-run on the tree above with k=3 in your notebook — expected: 4.
