# Merge K Sorted Arrays
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP122
> **Companies:** Amazon, GoldmanSachs, Google, Meta, Microsoft, Oracle, Salesforce, Uber
> **LeetCode:** [merge-k-sorted-lists](https://leetcode.com/problems/merge-k-sorted-lists/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given k sorted arrays (or linked lists), merge them into one sorted array (or list) and return it. (Note: this is canonically asked as "Merge K Sorted Linked Lists" on LeetCode 23, but the array version is the Apna College problem. Both use the same approach.)

## 🧠 Intuition & Visualization
Use a Min-Heap (priority queue) to always extract the globally smallest current element. Initialize with the first element of each array. Pop min, push the next element from that array.

Arrays: `[[1,4,7], [2,5,8], [3,6,9]]`

| Step | Heap (val, arr, idx) | Pop | Push next |
|------|---------------------|-----|-----------|
| Init | {(1,0,0),(2,1,0),(3,2,0)} | — | — |
| 1    | → pop (1,0,0), push (4,0,1) | 1 | 4 |
| 2    | {(2,1,0),(3,2,0),(4,0,1)} → pop (2,1,0) | 2 | 5 |
| 3    | {(3,2,0),(4,0,1),(5,1,1)} → pop (3,2,0) | 3 | 6 |
| ...  | ...continues...     | ... | ... |

Result: `[1,2,3,4,5,6,7,8,9]`

## 🐌 Brute Force
Dump all elements into one array, sort it.
- **Time:** O(N·K log(N·K)) where N = avg array length · **Space:** O(N·K)

## ⚡ Optimal
Min-Heap of size K. Each entry stores (value, array-index, element-index). Extract min, push next element from same array.
- **Time:** O(N·K log K) — N·K elements, each heap op is O(log K)
- **Space:** O(K) heap + O(N·K) output

## 🎤 How to Explain to the Interviewer
"Brute force: dump everything and sort — O(NK log NK). Optimal insight: use a min-heap of size K. Start with the first element from each array in the heap. Always pop the minimum, add it to result, then push the next element from the same source array. Each element is pushed and popped once, and each heap operation is O(log K), giving O(NK log K) total. Space is O(K) for the heap. Edge cases: empty arrays in the input, k=1."

## 🔑 Pattern & Mnemonic
**Pattern:** K-way merge with min-heap  
**Mnemonic:** "K races on a track — always advance the current leader. Min-heap picks the leader."

## ⚠️ Pitfalls
- Heap entry must store array index and element index (not just value) to know where to pull the next element.
- Skip empty arrays during initialization.
- For linked lists: store (node.val, node) in the heap; push node.next after popping.
- Compare carefully — default heap in Java/Python is a min-heap.

## ✍️ Your turn
1. Initialize min-heap. For each of k arrays, push (arr[i][0], i, 0) if array is non-empty.
2. While heap not empty: pop (val, arrIdx, elemIdx). Add val to result.
3. If `elemIdx + 1 < arr[arrIdx].length`, push `(arr[arrIdx][elemIdx+1], arrIdx, elemIdx+1)`.
4. Return result.
5. Dry-run on `[[1,4],[2,6],[0,5]]` — expect `[0,1,2,4,5,6]`. Trace heap state in your notebook.
