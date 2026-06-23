# Heap Sort
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `HeapPriorityQueue` · **ID:** AP124
> **Companies:** Amazon, Apple, Meta, Phonepe, Salesforce
> **LeetCode:** [sort-an-array](https://leetcode.com/problems/sort-an-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Sort an array of n integers in-place using the heap sort algorithm. The algorithm must use O(1) extra space and run in O(n log n) time in all cases.

## 🧠 Intuition & Visualization
Heap Sort works in two phases: first build a max-heap (the largest element sits at the root), then repeatedly extract the maximum by swapping root with the last element and heapifying down on the shrinking heap.

Think of it like a tournament bracket — you first run everyone through to find the champion (build heap), then remove the champion and re-run the bracket on the remaining players.

**Dry run on `[4, 10, 3, 5, 1]`:**

| Step | Action | Array |
|------|--------|-------|
| Build heap (heapify from n/2-1) | heapify index 1 → no swap (10 > children 5,1) | `[4, 10, 3, 5, 1]` |
| heapify index 0 → swap 4,10, then sift: swap 4,5 | root becomes 10 | `[10, 5, 3, 4, 1]` |
| Heap built | max-heap ready | `[10, 5, 3, 4, 1]` |
| Extract 1 | swap arr[0] & arr[4], heapify(0,4) | `[5, 4, 3, 1, 10]` |
| Extract 2 | swap arr[0] & arr[3], heapify(0,3) | `[4, 1, 3, 5, 10]` |
| Extract 3 | swap arr[0] & arr[2], heapify(0,2) | `[3, 1, 4, 5, 10]` |
| Extract 4 | swap arr[0] & arr[1], heapify(0,1) | `[1, 3, 4, 5, 10]` |
| Done | sorted ascending | `[1, 3, 4, 5, 10]` |

## 🐌 Brute Force
Just use comparison sort (merge sort / quicksort). **Time: O(n log n) / Space: O(n)** — works, but uses extra space for merge sort.

## ⚡ Optimal
**Heap Sort using in-place max-heap.**
- Phase 1: Build max-heap — call heapify on all non-leaf nodes from index `n/2 - 1` down to 0.
- Phase 2: Extract max n-1 times — swap root with last, reduce heap size by 1, heapify root down.
- `heapify(arr, n, i)`: compare node `i` with its children `2i+1` and `2i+2`, swap with the largest, recurse if swapped.

**Time: O(n log n) / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"We need to sort in-place in O(n log n). Heap sort does this perfectly. First I build a max-heap from the array bottom-up — that's O(n). Then I extract the maximum n-1 times: each extraction swaps the root with the last element and calls heapify-down on the remaining heap, costing O(log n) each time. Total: O(n log n) time and O(1) space. Edge cases: empty array and single-element arrays just return as-is. The key helper is heapify-down which ensures the max-heap property is restored after each extraction."

## 🔑 Pattern & Mnemonic
**Pattern:** Build max-heap → repeatedly extract max to end of array.
**Mnemonic:** "BUILD then SHRINK" — build the heap once, then shrink from the back.

## ⚠️ Pitfalls
- Children indices are `2i+1` and `2i+2` (0-indexed). Off-by-one errors are common.
- Build phase goes from `n/2 - 1` down to `0`, not from the leaves.
- Heapify bound must shrink each round — don't heapify over already-sorted suffix.
- Heap sort is NOT stable — equal elements may be reordered.

## ✍️ Your turn
1. Write `heapify(arr, n, i)` — find largest among `i`, `2i+1`, `2i+2`; swap and recurse.
2. Write `buildMaxHeap(arr)` — loop `i` from `n/2 - 1` to `0`, call `heapify`.
3. Write `heapSort(arr)` — call `buildMaxHeap`, then loop extracting max.
4. Dry-run on `[4, 10, 3, 5, 1]` in your notebook tracking `heap_size` at each step.
5. Verify: after build heap the root must be the array maximum.
