# Median from Stream
> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `HeapPriorityQueue` · **ID:** AP126
> **Companies:** Adobe, Amazon, Deshaw, Flipkart, Meta, Microsoft, Phonepe
> **LeetCode:** [find-median-from-data-stream](https://leetcode.com/problems/find-median-from-data-stream/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a data structure that supports two operations: `addNum(int num)` — add a number from the data stream to the data structure, and `findMedian()` — return the median of all elements so far. The median is the middle value if the count is odd, or the average of the two middle values if even.

## 🧠 Intuition & Visualization
Maintain two heaps that split the stream at the median: a max-heap for the lower half and a min-heap for the upper half. Keep them balanced so their sizes differ by at most 1. The median is either the top of the max-heap (odd total) or the average of both tops (even total).

Think of it as two sorted piles face-down. The left pile (max-heap) shows its largest card on top; the right pile (min-heap) shows its smallest card on top. The median lives between these two top cards.

**Dry run: stream = [5, 15, 1, 3]**

| addNum | maxHeap (lower) | minHeap (upper) | findMedian |
|--------|-----------------|-----------------|------------|
| 5 | [5] | [] | 5.0 |
| 15 | [5] | [15] | (5+15)/2 = 10.0 |
| 1 | [5, 1] | [15] | 5.0 |
| 3 | [3, 1] | [5, 15] | (3+5)/2 = 4.0 |

## 🐌 Brute Force
Store all numbers in a list. On each `findMedian()`, sort the list and return the middle. **Time: addNum O(1), findMedian O(n log n) / Space: O(n).**

## ⚡ Optimal
**Two-heap approach (max-heap + min-heap).**
- `addNum(num)`:
  1. Push to max-heap (lower half). If `num > minHeap.top()`, rebalance by popping from max-heap and pushing to min-heap.
  2. Balance sizes: if `|maxHeap.size - minHeap.size| > 1`, move top of larger heap to smaller.
- `findMedian()`: if sizes equal → average of both tops; else → top of larger heap.

**Time: addNum O(log n), findMedian O(1) / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"The challenge is getting O(1) median after each insertion. If I keep numbers sorted, insertion is O(n). The insight is: I only need the two middle elements at all times — I don't need full sorted order. Two heaps give me that: a max-heap for the lower half and a min-heap for the upper half. After each insertion I balance their sizes so they differ by at most 1. The median is then either the top of the larger heap (odd count) or the average of both tops (even count). AddNum is O(log n) due to heap operations, findMedian is O(1). Space is O(n) to store all elements."

## 🔑 Pattern & Mnemonic
**Pattern:** Two-heap balancing for streaming median.
**Mnemonic:** "Left pile max, right pile min — median lives in between." Balance after every insert.

## ⚠️ Pitfalls
- Always add to max-heap first, then conditionally move to min-heap — not the other way.
- After adding, always check balance: sizes must not differ by more than 1.
- Java: max-heap needs `Collections.reverseOrder()` comparator in PriorityQueue.
- Integer overflow when averaging two ints — cast to long or double before averaging.

## ✍️ Your turn
1. Initialize `maxHeap` (max-heap) and `minHeap` (min-heap).
2. In `addNum`: push to maxHeap; if `maxHeap.peek() > minHeap.peek()`, move max to min; then rebalance sizes.
3. In `findMedian`: check sizes, return appropriately.
4. Dry-run on stream `[5, 15, 1, 3, 8]` tracking both heaps after each insertion.
5. Verify: after each step, every element in maxHeap ≤ every element in minHeap.
