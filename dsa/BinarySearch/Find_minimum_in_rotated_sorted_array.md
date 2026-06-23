# Find Minimum in Rotated Sorted Array

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `BinarySearch` · **ID:** Q081
> **Companies:** Atlassian
> **LeetCode:** [find-minimum-in-rotated-sorted-array](https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

A sorted array of unique integers has been rotated at some pivot. Given this rotated array, find the minimum element. You must achieve O(log n) time.

## 🧠 Intuition & Visualization

After rotation, the array has two sorted halves. The minimum is the "inflection point" — where the sorted order breaks. Binary search: if `nums[mid] > nums[hi]`, the minimum is in the right half (including mid is impossible since mid > hi means mid is in the bigger half). Otherwise, it's in the left half (including mid).

Example: `[4, 5, 6, 7, 0, 1, 2]`

| lo | hi | mid | nums[mid] | nums[hi] | action |
|----|-----|-----|-----------|----------|--------|
| 0 | 6 | 3 | 7 | 2 | 7 > 2 → lo = 4 |
| 4 | 6 | 5 | 1 | 2 | 1 < 2 → hi = 5 |
| 4 | 5 | 4 | 0 | 1 | 0 < 1 → hi = 4 |
| lo == hi | 4 | — | — | — | answer = nums[4] = **0** |

## 🐌 Brute Force

- Linear scan to find minimum.
- **Time:** O(n) · **Space:** O(1)

## ⚡ Optimal

**Technique:** Binary search on the pivot.

1. `lo = 0`, `hi = n-1`.
2. While `lo < hi`: `mid = lo + (hi-lo)/2`.
   - If `nums[mid] > nums[hi]`: minimum is in `[mid+1, hi]`, so `lo = mid+1`.
   - Else: minimum is in `[lo, mid]`, so `hi = mid`.
3. Return `nums[lo]`.

**Time:** O(log n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"A rotated sorted array has two sorted subarrays. The minimum is at the pivot. I binary search: compare mid with hi. If mid is greater than hi, the pivot is to the right, so lo = mid+1. Otherwise the pivot is at mid or to the left, so hi = mid. Loop until lo == hi. This is O(log n). Edge cases: not rotated (nums is fully sorted), then nums[0] is minimum, and the algorithm handles it correctly since nums[mid] ≤ nums[hi] always holds."

## 🔑 Pattern & Mnemonic

**Rotated array binary search**: "Compare mid to hi — if mid > hi, minimum is right; else minimum is left-or-mid."

## ⚠️ Pitfalls

- Compare `nums[mid]` with `nums[hi]`, NOT `nums[lo]` (comparing with lo leads to incorrect logic).
- Don't do `mid = (lo+hi)/2` for large indices — use `lo + (hi-lo)/2`.
- When `nums[mid] < nums[hi]`, set `hi = mid` (not `mid-1`) — mid itself could be the minimum.
- Array with all same elements (follow-up): need to handle `nums[mid] == nums[hi]` by decrementing hi.

## ✍️ Your turn

1. Set `lo = 0`, `hi = n-1`.
2. Binary search loop: if `nums[mid] > nums[hi]`, move `lo = mid+1`; else `hi = mid`.
3. Return `nums[lo]`.
4. Dry-run `[3,4,5,1,2]` in your notebook — trace lo/hi/mid each iteration.
5. Also trace `[1,2,3]` (no rotation) to verify correctness.
