# Are 2 Trees Identical or Not
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP088
> **Companies:** Adobe, Amazon, Apple, Flipkart, Google, Linkedin, Meta, Tcs, Uber
> **LeetCode:** [same-tree](https://leetcode.com/problems/same-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the roots of two binary trees `p` and `q`, write a function to check if they are the same (identical). Two trees are identical if they have the same structure and the same node values at every position.

## 🧠 Intuition & Visualization
Two trees are identical if and only if:
1. Both roots are null (base case — trivially identical).
2. Both roots are non-null AND their values are equal AND their left subtrees are identical AND their right subtrees are identical.

**Example:**
```
Tree 1:     Tree 2:
    1           1
   / \         / \
  2   3       2   3
```

| Comparison | p.val | q.val | Match? |
|------------|-------|-------|--------|
| Root | 1 | 1 | Yes |
| Left child | 2 | 2 | Yes |
| Right child | 3 | 3 | Yes |
| Result | | | **Identical** |

**Non-identical:** if Tree 2's left child were 4 instead of 2, the left subtree comparison would return false.

## 🐌 Brute Force
Serialize both trees to strings and compare. Works but requires O(n) extra space for string construction.
- **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Recursive simultaneous DFS** — traverse both trees at the same time, comparing node by node.
- Both null → true
- One null, one not → false
- Values differ → false
- Return isSame(p.left, q.left) AND isSame(p.right, q.right)

- **Time:** O(n) — visits each node once · **Space:** O(h) — recursion depth

## 🎤 How to Explain to the Interviewer
"I need to verify same structure AND same values. I do a simultaneous DFS on both trees. At each step: if both are null return true; if exactly one is null return false; if values differ return false; otherwise recurse on left and right pairs. Early termination happens whenever any comparison fails. O(n) time in the worst case (identical trees), O(h) space. Edge case: both trees empty is true, one empty and one not is false."

## 🔑 Pattern & Mnemonic
**Simultaneous DFS on two trees** — same pattern used in Symmetric Tree, but here we compare two separate trees.
Memory hook: "Walk both trees in lockstep — any divergence means false."

## ⚠️ Pitfalls
- Checking null before val access to avoid NullPointerException.
- Both null is TRUE — don't short-circuit and return false.
- Only one null is FALSE — check this before dereferencing val.
- Don't compare just structure (shapes) — values must match too.

## ✍️ Your turn
1. Write `isSame(TreeNode p, TreeNode q)` with the four base cases above.
2. Then recurse: return isSame(p.left, q.left) && isSame(p.right, q.right).
3. Test: (empty, empty) → true, (tree, null) → false, (tree, same tree copy) → true.
4. Dry-run trees `[1,2,3]` and `[1,2,3]` vs `[1,2,3]` and `[1,3,2]` in your notebook.
