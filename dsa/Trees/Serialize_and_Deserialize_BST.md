# Serialize and Deserialize BST
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP120
> **Companies:** Meta, Microsoft
> **LeetCode:** [serialize-and-deserialize-bst](https://leetcode.com/problems/serialize-and-deserialize-bst/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design an algorithm to serialize a BST to a string and deserialize it back to the original BST. The encoded string should be as compact as possible.

## 🧠 Intuition & Visualization
For a **BST specifically**: preorder traversal alone is sufficient to uniquely reconstruct it (no need for null markers like in a general binary tree). The first element is root; all elements < root form the left subtree, all elements > root form the right subtree.

```
    8
   / \
  5   10
 / \    \
1   7   12
```

Preorder: `"8,5,1,7,10,12"`  
Deserialize: 8 is root → `[5,1,7]` go left, `[10,12]` go right. Recurse.

| Token | min  | max  | Action       |
|-------|------|------|--------------|
| 8     | -∞   | +∞   | root = 8     |
| 5     | -∞   | 8    | root.left=5  |
| 1     | -∞   | 5    | 5.left=1     |
| 7     | 5    | 8    | 5.right=7    |
| 10    | 8    | +∞   | root.right=10|
| 12    | 10   | +∞   | 10.right=12  |

## 🐌 Brute Force
Level-order serialization with null markers (works for any binary tree). For BST specifically, preorder without nulls is more compact.
- **Time:** O(N) · **Space:** O(N)

## ⚡ Optimal
**Serialize**: preorder traversal, join values with delimiter.  
**Deserialize**: use the range-based BST construction (same as "Construct BST from Preorder").
- **Time:** O(N) both · **Space:** O(N) string + O(H) stack

## 🎤 How to Explain to the Interviewer
"For a general binary tree, you need null markers to uniquely reconstruct. But BST is special: preorder traversal alone is enough because BST property tells us which values go left and right of each root. Serialize = preorder with a comma delimiter. Deserialize = use a global index and valid range [min, max] to reconstruct — exactly the 'Construct BST from Preorder' problem. Both operations are O(N). This is more compact than null-marker approaches."

## 🔑 Pattern & Mnemonic
**Pattern:** Preorder → unique BST reconstruction via range  
**Mnemonic:** "BST preorder is self-describing. No nulls needed — BST property does the work."

## ⚠️ Pitfalls
- For general BT (not BST), preorder alone is NOT enough — you need null markers.
- The deserialize logic is identical to "Construct BST from Preorder" — reuse that pattern.
- Delimiter choice: use comma or space; handle edge cases in splitting.
- Empty tree → serialize as empty string or special token; deserialize returns null.

## ✍️ Your turn
1. Serialize: DFS preorder, append `node.val + ","` to StringBuilder. Return string.
2. Deserialize: split by comma into array. Use `int[] idx = {0}`.
3. Write `build(arr, idx, min, max)`: if out of bounds or `arr[idx[0]]` out of range → return null.
4. Create node, advance idx, build left and right with updated bounds.
5. Dry-run serialize then deserialize on `[8,5,10,1,7,null,12]` in your notebook.
