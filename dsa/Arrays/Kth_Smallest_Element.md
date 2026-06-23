# Kth Smallest Element
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP125
> **Companies:** Amazon, Apple, GoldmanSachs, Google, Meta, Microsoft, Oracle, Paypal, Pinterest
> **LeetCode:** [kth-largest-element-in-an-array](https://leetcode.com/problems/kth-largest-element-in-an-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an unsorted array of n distinct integers, find the kth smallest element. (Canonical interview version: find kth smallest in an unsorted array using a max-heap of size k.)

## 🧠 Intuition & Visualization
Maintain a max-heap of size k. For each new element, if it's smaller than the heap top, pop the top and push the new element. After processing all elements, the heap top is the kth smallest.

Think of it as keeping a "top-k smallest candidates" club. The bouncer at the door is the current worst in the club (max-heap root). Anyone smaller than the bouncer kicks them out and enters.

**Dry run: arr = [7, 10, 4, 3, 20, 15], k = 3**

| Element | Action | Max-Heap (sorted desc) | Heap Top |
|---------|--------|------------------------|----------|
| 7 | push | [7] | 7 |
| 10 | push | [10, 7] | 10 |
| 4 | push | [10, 7, 4] | 10 |
| 3 | 3 < 10 → pop 10, push 3 | [7, 4, 3] | 7 |
| 20 | 20 > 7 → skip | [7, 4, 3] | 7 |
| 15 | 15 > 7 → skip | [7, 4, 3] | **7** |

Answer: heap top = **7** (correct: sorted = [3,4,7,10,15,20], 3rd smallest = 7).

## 🐌 Brute Force
Sort the array, return arr[k-1]. **Time: O(n log n) / Space: O(1) if in-place sort.**

## ⚡ Optimal
**Max-heap of size k.**
- Push first k elements into a max-heap.
- For each remaining element, if it's less than the heap top, pop the top and push the element.
- After all elements, return the heap top.

**Time: O(n log k) / Space: O(k)**

Alternative: QuickSelect gives O(n) average time, O(1) space — but O(n²) worst case.

## 🎤 How to Explain to the Interviewer
"I want to find the kth smallest element efficiently. A naive approach sorts the array in O(n log n). The optimal approach uses a max-heap of size k: I keep the k smallest elements seen so far, with the largest of them at the top. For each new element, if it's smaller than the current max in the heap, I pop the max and push the new element. This way after scanning all n elements, the heap top is my kth smallest. Time is O(n log k) and space is O(k). An alternative is QuickSelect for O(n) average, but heap gives guaranteed O(n log k) with easy implementation."

## 🔑 Pattern & Mnemonic
**Pattern:** Max-heap of size k for kth smallest; Min-heap of size k for kth largest.
**Mnemonic:** "Opposite heap" — for kth SMALLEST, use MAX-heap (so you can evict the too-big ones).

## ⚠️ Pitfalls
- Don't confuse: kth smallest → max-heap; kth largest → min-heap.
- When k=1, the answer is just the minimum.
- QuickSelect is in-place but modifies the array — mention that tradeoff.
- For duplicate elements, behavior depends on problem definition (clarify with interviewer).

## ✍️ Your turn
1. Build a max-heap class or use PriorityQueue with a comparator.
2. Push the first k elements.
3. Iterate remaining elements: if `arr[i] < heap.peek()`, pop and push `arr[i]`.
4. Return `heap.peek()`.
5. Dry-run on `[7, 10, 4, 3, 20, 15]` with k=3 in your notebook.
