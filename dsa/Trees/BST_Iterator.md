# BST Iterator
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP115
> **Companies:** Amazon, Meta, Microsoft, Nvidia
> **LeetCode:** [binary-search-tree-iterator](https://leetcode.com/problems/binary-search-tree-iterator/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Implement the `BSTIterator` class that represents an iterator over the in-order traversal of a BST. `next()` returns the smallest number not yet returned. `hasNext()` returns true if there is a next smallest number. Both should run in average O(1) time and O(H) space.

## 🧠 Intuition & Visualization
Lazy inorder using a stack. Push all left children of the current node. When `next()` is called, pop the top, process it, then push all left children of the popped node's right child.

```
      7
     / \
    3   15
       /  \
      9    20
```

| Operation | Stack state       | Returned |
|-----------|------------------|----------|
| Init      | [7, 3]           | -        |
| next()    | [7, 3] → pop 3, push nothing → [7] | 3 |
| next()    | pop 7, push 15,9 → [15,9] | 7 |
| next()    | pop 9 → [15]     | 9        |
| next()    | pop 15, push 20 → [20] | 15   |
| next()    | pop 20 → []      | 20       |
| hasNext() | []               | false    |

## 🐌 Brute Force
Store full inorder array and use a pointer.
- **Time:** O(1) next/hasNext · **Space:** O(N) — violates the O(H) constraint

## ⚡ Optimal
Controlled inorder with a stack — maintain only the left spine at each step.
- `next()` amortized O(1) (each node pushed/popped exactly once over all calls)
- `hasNext()` O(1)
- **Space:** O(H) — at most one left spine in the stack

## 🎤 How to Explain to the Interviewer
"Storing the entire inorder is O(N) space. The constraint is O(H). Key insight: we don't need to precompute all values — we can lazily unroll inorder. Maintain a stack with only the current left spine. `next()` pops the top node (smallest unvisited), records its value, then pushes the entire left spine of its right child. Each node is pushed and popped exactly once, so amortized O(1) per `next()`. `hasNext()` just checks if the stack is non-empty. Space is O(H)."

## 🔑 Pattern & Mnemonic
**Pattern:** Controlled inorder traversal with explicit stack  
**Mnemonic:** "Stack holds the left spine. Pop = visit. Then push right child's left spine."

## ⚠️ Pitfalls
- Don't push both children in the constructor — only the left spine.
- `next()` must push the right child's left spine after popping.
- `hasNext()` is O(1) — just check `!stack.isEmpty()`.
- Thread safety is a follow-up concern, not required unless asked.

## ✍️ Your turn
1. Constructor: push all left-spine nodes starting from root onto stack.
2. `hasNext()`: return `!stack.isEmpty()`.
3. `next()`: pop from stack → this is the next smallest. Then push left spine of `popped.right`.
4. Return the popped node's value.
5. Dry-run on the tree above in your notebook, tracing stack state after each `next()`.
