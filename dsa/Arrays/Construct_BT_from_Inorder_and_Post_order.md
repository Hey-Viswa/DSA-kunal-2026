# Construct BT from Inorder and Post order
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP101
> **Companies:** Adobe, Amazon, Apple, Google, Meta, Microsoft, Myntra, Oracle
> **LeetCode:** [construct-binary-tree-from-inorder-and-postorder-traversal](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two integer arrays `inorder` and `postorder` where `inorder` is the inorder traversal and `postorder` is the postorder traversal of the same binary tree, construct and return the binary tree.

## 🧠 Intuition & Visualization
**Key insight:**
- The **last element of postorder** is always the **root**.
- Find that root in inorder — everything to its **left** in inorder is the left subtree, everything to its **right** is the right subtree.
- Build **right subtree first** (because postorder is Left→Right→Root, so reading from the end gives Root→Right→Left — right subtree comes before left as we consume postorder from the back).

**Example:** `inorder = [9,3,15,20,7]`, `postorder = [9,15,7,20,3]`

| Step | Root | Inorder idx | Right subtree | Left subtree |
|------|------|-------------|---------------|--------------|
| 1 | 3 (post[-1]) | idx=1 in inorder | in[2..4]=[15,20,7] | in[0..0]=[9] |
| 2R | 20 (post[-2]) | idx=1 in [15,20,7] | [7] | [15] |
| 2L | 9 (post[-5]) | leaf | | |
| 3RR | 7 (post[-3]) | leaf | | |
| 3RL | 15 (post[-4]) | leaf | | |

Result: same tree as preorder version — `3 → (9, 20 → (15, 7))`

## 🐌 Brute Force
Linear search in inorder for each root. O(n²) time.
- **Time:** O(n²) · **Space:** O(n)

## ⚡ Optimal
**HashMap + postorder index from back** — use HashMap for O(1) inorder lookup. Use a pointer (postIdx) starting at `postorder.length - 1`, decrementing as roots are consumed. **Build right subtree before left** (critical difference from preorder version).
- **Time:** O(n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"The last element of postorder is the root. I find it in inorder to split left and right subtrees. I use a HashMap for O(1) inorder lookup, and a pointer into postorder that starts from the end and moves backwards. Crucially, I must build the **right subtree first** then the left — because reading postorder backwards gives Root→Right→Left, meaning right subtree roots appear before left subtree roots. O(n) time, O(n) space. Very similar to the preorder version with two key differences: read from end, build right before left."

## 🔑 Pattern & Mnemonic
**Postorder: last is root, build right first** — "Last of Post is root. Right before Left when building."
Memory hook: "Post reads backwards = Root←Right←Left. So build Right first."

## ⚠️ Pitfalls
- Build right subtree BEFORE left subtree (unlike preorder version which builds left first).
- postIdx pointer decrements — it's a shared index, not per-call.
- The inorder range [inStart, inEnd] still narrows the same way as in the preorder version.

## ✍️ Your turn
1. Build `HashMap<Integer, Integer> inorderMap`.
2. Set `postIdx = postorder.length - 1`.
3. `build(inStart, inEnd)`: root = postorder[postIdx--]; find rootIdx; **first** build right = build(rootIdx+1, inEnd); **then** build left = build(inStart, rootIdx-1).
4. Compare your implementation side-by-side with the preorder version — note the two changes.
5. Dry-run `inorder=[9,3,15,20,7]`, `postorder=[9,15,7,20,3]` tracking postIdx as it decrements.
