# Search in rotated sorted
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `BinarySearch` · **ID:** AP026
> **Companies:** Adobe, Amazon, Deshaw, Flipkart, Google, Hike, Intuit, Makemytrip, Microsoft, Paytm
> **LeetCode:** [search-in-rotated-sorted-array](https://leetcode.com/problems/search-in-rotated-sorted-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a sorted integer array that has been rotated at some unknown pivot, and a target value, find the index of the target. Return -1 if not found. Array has no duplicates.

## 🧠 Intuition & Visualization
**Modified Binary Search**: At any mid point, at least one of the two halves (left or right) is guaranteed to be sorted. Determine which half is sorted, then check if target lies in that sorted half. If yes, search there; otherwise search the other half.

Array: [4, 5, 6, 7, 0, 1, 2], target = 0

| Step | low | high | mid | arr[mid] | sorted half | target in? | action |
|------|-----|------|-----|----------|-------------|------------|--------|
| 1 | 0 | 6 | 3 | 7 | left [4..7] sorted | 0 in [4,7]? No | search right |
| 2 | 4 | 6 | 5 | 1 | left [0..1] sorted | 0 in [0,1)? Yes | search left |
| 3 | 4 | 4 | 4 | 0 | — | found! | return 4 |

## 🐌 Brute Force
Linear scan through the array until target is found.
- **Time:** O(n) · **Space:** O(1)

## ⚡ Optimal
**Modified Binary Search**:
- At mid: if `arr[low] <= arr[mid]`, left half is sorted.
  - If `arr[low] <= target < arr[mid]`: search left. Else: search right.
- Else: right half is sorted.
  - If `arr[mid] < target <= arr[high]`: search right. Else: search left.
- **Time:** O(log n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The array is sorted but rotated, so we can't do plain binary search. The key insight: in any split at mid, at least one of the two halves must be fully sorted. We check which side is sorted by comparing arr[low] with arr[mid]. Then we check if target falls within that sorted range — if yes, binary search there; if no, search the other half. We do this at every level, maintaining O(log n). Key edge cases: equal values are handled by the strict conditions; if array is not rotated at all, the algorithm still works."

## 🔑 Pattern & Mnemonic
**One side is always sorted** — identify it, check target membership, recurse.
Mnemonic: **SORT-CHECK** — one half is Sorted, Check target range, recurse to Other side if not.

## ⚠️ Pitfalls
- Condition to identify sorted left: `arr[low] <= arr[mid]` (not strict <), handles single-element left halves.
- Target range check for sorted half must be inclusive: `arr[low] <= target < arr[mid]` for left, `arr[mid] < target <= arr[high]` for right.
- With duplicates (LC 81 variant), the `arr[low] == arr[mid]` case is ambiguous — you'd need to increment low and decrement high (O(n) worst case).
- Pivot itself doesn't need to be found explicitly.

## ✍️ Your turn
1. Initialize `low = 0`, `high = n-1`.
2. While `low <= high`: compute `mid = (low + high) / 2`. If `arr[mid] == target` return mid.
3. If `arr[low] <= arr[mid]` (left sorted): if `arr[low] <= target < arr[mid]` then `high = mid-1` else `low = mid+1`.
4. Else (right sorted): if `arr[mid] < target <= arr[high]` then `low = mid+1` else `high = mid-1`.
5. Dry-run [6, 7, 1, 2, 3, 4, 5], target=3 in your notebook step by step.
