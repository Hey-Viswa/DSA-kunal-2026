# Median of 2 Sorted Arrays

> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `BinarySearch` · **ID:** AP032
> **Companies:** Amazon, Google, Microsoft, Samsung
> **LeetCode:** [median-of-two-sorted-arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given two sorted arrays `nums1` (size m) and `nums2` (size n), find the median of the combined sorted array in O(log(min(m,n))) time. Do not actually merge the arrays.

## 🧠 Intuition & Visualization

**Key insight:** The median divides the merged array into two equal halves. If we can find a partition point in the smaller array such that the left halves of both arrays together form exactly half the total elements — and the partition satisfies `max(left1, left2) ≤ min(right1, right2)` — we have our answer.

**Example:** nums1 = [1, 3], nums2 = [2]  → merged = [1,2,3] → median = 2

Binary search the partition in nums1 (the smaller array):

| cut1 (in nums1) | cut2 (in nums2) | L1 | L2 | R1 | R2 | Valid? |
|-----------------|-----------------|----|----|----|----|--------|
| 1               | 1               | 1  | 2  | 3  | ∞  | max(1,2)=2 ≤ min(3,∞)=3 ✓ |

Median = max(L1, L2) = 2.

## 🐌 Brute Force

Merge both sorted arrays into one, then pick the middle element(s). **Time:** O(m+n) · **Space:** O(m+n)

## ⚡ Optimal

**Binary Search on Partition**

- Ensure `nums1` is the shorter array (swap if needed).
- Binary search `cut1` in `[0, m]` (number of elements taken from nums1 for left half).
- `cut2 = (m + n + 1) / 2 - cut1` (remaining left-half elements come from nums2).
- Compute boundary values: `L1, L2, R1, R2` (handle out-of-bounds with ±∞).
- If `L1 ≤ R2` and `L2 ≤ R1` → valid partition. Median = max(L1,L2) if odd total, else (max(L1,L2) + min(R1,R2)) / 2.0.
- If `L1 > R2` → move `cut1` left; else move right.

**Time:** O(log(min(m,n))) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"I need the median of two sorted arrays in log time, so I can't merge. The insight is: the median partitions the merged array into two halves. I binary search for a cut in the smaller array, derive the cut in the larger array so the total left-half size is (m+n+1)/2, then check if the partition is valid — left max ≤ right min on both sides. If valid, compute the median from the four boundary values. If not, adjust the cut direction. This is O(log(min(m,n))). Edge cases: one array is empty, arrays of very different sizes, even vs odd total length."

## 🔑 Pattern & Mnemonic

**Partition Binary Search** — find the cut, not the value. Mnemonic: **"Cut the smaller, derive the bigger, check the walls."**

## ⚠️ Pitfalls

- Always binary search on the shorter array to keep complexity O(log(min(m,n))).
- Handle boundary values when cut is at 0 or m (left boundary = -∞, right boundary = +∞).
- Total-length-odd vs even changes the final formula.
- `cut2` can go negative if `cut1` is too large — validate or let the binary search handle it.

## ✍️ Your turn

1. Swap arrays so nums1 is smaller.
2. Set `lo = 0`, `hi = m`.
3. Compute `cut1 = (lo + hi) / 2`, `cut2 = (m + n + 1) / 2 - cut1`.
4. Extract L1, L2, R1, R2 with ±∞ guards.
5. Check validity; adjust lo/hi; return median when valid.
6. Dry-run with nums1=[1,3], nums2=[2,4] (even total, median=2.5) in your notebook.
