# Kth Smallest in BST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP110
> **Companies:** Amazon, Apple, Bloomberg, Linkedin, Meta, Oracle, Samsung
> **LeetCode:** [kth-smallest-element-in-a-bst](https://leetcode.com/problems/kth-smallest-element-in-a-bst/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a BST and an integer k, return the k-th smallest value (1-indexed) among all node values in the tree.

## 🧠 Intuition & Visualization
BST inorder traversal (Left → Root → Right) gives values in ascending order. The k-th node visited in inorder is the k-th smallest.

```
      3
     / \
    1   4
     \
      2
```

Inorder: 1 → 2 → 3 → 4  
k=2 → answer is 2.

| Visit | Node | Count |
|-------|------|-------|
| 1st   | 1    | 1     |
| 2nd   | 2    | 2 ← k=2, return 2 |

## 🐌 Brute Force
Collect inorder traversal in array, return `array[k-1]`.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
Iterative or recursive inorder with early termination at count == k.
- **Time:** O(H + k) · **Space:** O(H) stack — iterative is preferred to avoid recursion limit.

## 🎤 How to Explain to the Interviewer
"BST's inorder traversal is sorted ascending. The k-th smallest is the k-th node in inorder. Brute force collects all values — O(N) space. Optimal: maintain a counter during inorder traversal and stop when we hit k. Iterative using an explicit stack avoids recursion overhead. Time is O(H+k) since we go down H levels then visit k nodes. Space is O(H). Edge case: k is always valid per constraints."

## 🔑 Pattern & Mnemonic
**Pattern:** Inorder traversal with counter and early stop  
**Mnemonic:** "BST inorder = sorted. k-th smallest = k-th visit."

## ⚠️ Pitfalls
- 1-indexed: k=1 is the minimum (leftmost node).
- Don't collect all values — early stop saves O(N-k) wasted work.
- Iterative inorder is more interview-friendly for follow-up about BST mutation.
- If BST is modified frequently, consider augmenting with subtree sizes (advanced).

## ✍️ Your turn
1. Use iterative inorder: stack + current pointer.
2. Push left spine onto stack. Then pop, process (count++), check if count==k.
3. Move to right child and repeat.
4. Return result when count == k.
5. Dry-run on `[3,1,4,null,2]` with k=1 in your notebook — expect 1.
