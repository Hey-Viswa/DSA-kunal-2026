# Recover BST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP113
> **Companies:** Adobe, Google, Meta, Microsoft
> **LeetCode:** [recover-binary-search-tree](https://leetcode.com/problems/recover-binary-search-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You are given the root of a BST where exactly two nodes have been swapped by mistake. Recover the tree without changing its structure (restore the correct BST by swapping those two nodes' values back).

## 🧠 Intuition & Visualization
In a valid BST, inorder traversal gives a strictly increasing sequence. If exactly two nodes are swapped, inorder will have exactly 1 or 2 "inversions" (places where `prev > curr`).

- If adjacent swap: one inversion → first = prev at inversion, second = curr at inversion.
- If non-adjacent swap: two inversions → first = prev at first inversion, second = curr at second inversion.

Inorder of swapped BST example (nodes 3 and 6 swapped):
`1, 6, 3, 4, 5, 2, 7` → inversions at (6,3) and (5,2).

| Position | Values | Inversion? | First | Second |
|----------|--------|------------|-------|--------|
| (1,6)    | -      | No         | -     | -      |
| (6,3)    | prev>curr | Yes 1st | first=6 | second=3 |
| (3,4)    | -      | No         | -     | -      |
| (5,2)    | prev>curr | Yes 2nd | -    | second=2 |

Swap first.val and second.val → recovered.

## 🐌 Brute Force
Store inorder array, find two misplaced elements, go back through tree and fix values.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
Morris inorder traversal for O(1) space. Track `prev`, `first`, `second` during traversal. Swap values at the end.
- **Time:** O(N) · **Space:** O(1) with Morris, O(H) with recursive

## 🎤 How to Explain to the Interviewer
"A BST inorder must be strictly increasing. Swapping two nodes creates at most two inversions. I do inorder traversal tracking the previous node. At the first inversion, first = prev, second = curr. At the second inversion (if it exists), I update second = curr. Finally, swap first.val and second.val. For O(1) space, I use Morris inorder traversal. Time is O(N). Edge case: adjacent nodes swap causes only one inversion — the code handles this since second is always updated."

## 🔑 Pattern & Mnemonic
**Pattern:** Inorder traversal + anomaly detection (two inversions)  
**Mnemonic:** "Find the two troublemakers in the sorted stream. First anomaly captures both; second updates only 'second'."

## ⚠️ Pitfalls
- Adjacent swap: only one inversion occurs — don't assume two inversions always.
- `second` must always be updated at every inversion (not just the second one).
- Swap the VALUES, not the nodes themselves.
- Morris traversal changes pointers temporarily — restore them correctly.

## ✍️ Your turn
1. Initialize `prev = null`, `first = null`, `second = null`.
2. Do inorder traversal. At each node: if `prev != null && prev.val > curr.val`:
   - If `first == null`: `first = prev` (first inversion)
   - Always: `second = curr` (captures both inversions with this)
3. Update `prev = curr`.
4. After traversal: `swap(first.val, second.val)`.
5. Dry-run on swapped BST `[3,1,6,null,null,4,5]` → actually `[3,1,6,null,null,4,5]` where 3 and 6 are swapped. Trace inorder and find inversions in your notebook.
