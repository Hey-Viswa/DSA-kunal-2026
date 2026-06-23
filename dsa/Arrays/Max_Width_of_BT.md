# Max Width of BT
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP103
> **Companies:** Adobe, Amazon, Ebay, Flipkart, Google, Meta, Microsoft, Oracle, Walmartlabs
> **LeetCode:** [maximum-width-of-binary-tree](https://leetcode.com/problems/maximum-width-of-binary-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the root of a binary tree, return the maximum width of the tree. The width of a level is the number of nodes between the leftmost and rightmost non-null nodes (inclusive), counting null nodes in between.

## 🧠 Intuition & Visualization
Assign index numbers to each node as if the tree were a complete binary tree: root = 1, left child = 2*i, right child = 2*i+1. The width of any level = (last index on that level) − (first index on that level) + 1.

Do BFS level by level and track the index of every node. To prevent integer overflow, normalize indices at each level by subtracting the minimum index of that level.

| Level | Leftmost idx | Rightmost idx | Width |
|-------|-------------|--------------|-------|
| 0     | 1           | 1            | 1     |
| 1     | 2           | 3            | 2     |
| 2     | 4           | 7            | 4     |

If a null node exists in the middle (say index 5 is null but 4 and 7 exist), the width is still 4.

## 🐌 Brute Force
DFS to record the first index seen at each depth and the last index seen. Track max difference.
- **Time:** O(N) · **Space:** O(N) recursion stack

## ⚡ Optimal
Level-order BFS with index tracking (normalized per level).
- Key DS: Queue of (node, index) pairs.
- At each level: width = last − first + 1. Normalize by subtracting `first` from all indices at that level to prevent Long overflow.
- **Time:** O(N) · **Space:** O(N) queue

## 🎤 How to Explain to the Interviewer
"We want the maximum horizontal span across any level of the tree, including gaps from null nodes. Brute force would be a DFS tracking first and last positions per depth. The key insight is to treat the tree like a heap array: for node at index i, its children are at 2i and 2i+1. Using BFS level by level, I assign each node an index and compute width as last minus first plus one per level. I normalize indices at each level start to prevent integer overflow. Time is O(N), space is O(N). Edge cases: a single node returns 1, and I must handle index normalization carefully."

## 🔑 Pattern & Mnemonic
**Pattern:** BFS + heap-style indexing  
**Mnemonic:** "Treat the tree like a 1-indexed array, measure from leftmost to rightmost node per row."

## ⚠️ Pitfalls
- Integer overflow when indices get large — normalize at each level by subtracting the minimum.
- Don't count the null nodes themselves, only the span between leftmost and rightmost.
- Ensure you use `long` / big integer for indices before normalization.
- Single child trees: width is always 1 for those levels.

## ✍️ Your turn
1. Create a BFS queue storing (node, index) pairs; enqueue (root, 1).
2. For each level: record `first` (index of first dequeued node), iterate all nodes, record `last`.
3. Width at this level = last − first + 1. Normalize children indices: left = 2*(idx−first)+2... actually simpler: shift = first; push left child with 2*(idx−shift), right with 2*(idx−shift)+1.
4. Update global max width.
5. Dry-run on tree `[1, 3, 2, 5, 3, null, 9]` in your notebook — expected answer is 4.
