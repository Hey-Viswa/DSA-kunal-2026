# Median of Two Sorted Arrays
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `BinarySearch` · **ID:** Q027
> **Companies:** Amazon
> **LeetCode:** [median-of-two-sorted-arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two sorted arrays `nums1` and `nums2` of size m and n respectively, return the **median** of the two sorted arrays combined. The solution must run in **O(log(m+n))** time.

## 🧠 Intuition & Visualization
The median divides the combined array into two equal halves. Binary search for the **correct partition point** in the smaller array that simultaneously creates the correct partition in the larger array.

For partition at index `i` in nums1 and `j` in nums2 (where `i+j = (m+n+1)/2`):
- Left half: `nums1[0..i-1]` + `nums2[0..j-1]`
- Right half: `nums1[i..m-1]` + `nums2[j..n-1]`

Valid partition when: `nums1[i-1] <= nums2[j]` AND `nums2[j-1] <= nums1[i]`

**Example:** `nums1=[1,3]`, `nums2=[2]`

| i (nums1 cut) | j (nums2 cut) | Left max | Right min | Valid? |
|---------------|---------------|----------|-----------|--------|
| 1             | 1             | max(1,2)=2 | min(3,∞)=3 | 1≤∞ and 2≤3 YES |

Combined sorted: [1,2,3], median = 2.0

**Example 2:** `nums1=[1,2]`, `nums2=[3,4]`
- Partition: i=1, j=1 → left=[1,3], right=[2,4] → 3>2 invalid → shift right
- i=2, j=0 → left=[1,2], right=[3,4] → 2≤3, -∞≤+∞ → valid → median=(2+3)/2=2.5

## 🐌 Brute Force
Merge both sorted arrays (O(m+n)), find median directly.
- **Time:** O(m + n)  
- **Space:** O(m + n)

## ⚡ Optimal
**Binary search on the smaller array:**
1. Ensure nums1 is the smaller array (swap if needed)
2. Binary search `i` in `[0, m]`: partition nums1 at i, nums2 at `j = half - i`
3. Compute `maxLeft1, minRight1` from nums1, `maxLeft2, minRight2` from nums2 (use ±∞ for out-of-bounds)
4. If `maxLeft1 <= minRight2 && maxLeft2 <= minRight1`: found! Compute median
5. Else if `maxLeft1 > minRight2`: too much from nums1, move left (`hi = i-1`)
6. Else: move right (`lo = i+1`)

- **Time:** O(log(min(m,n)))  
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We need O(log(m+n)) — that means binary search. The key insight: the median divides the combined sorted sequence into two equal halves. I binary search for a partition in the smaller array that simultaneously partitions both arrays correctly. The correct partition satisfies: max of left partition ≤ min of right partition (for both cross-array comparisons). I always binary search the smaller array for efficiency. The O(log(min(m,n))) time and O(1) space. Edge cases: one array is empty (median of the other), total length odd vs even (compute differently), and boundary partitions (i=0 or i=m use ±infinity sentinels)."

## 🔑 Pattern & Mnemonic
**Binary search on partition index** — find the cut that balances left and right halves across both arrays.

Mnemonic: *"Binary search the split. Max-left must be ≤ Min-right across both."*

## ⚠️ Pitfalls
- Not ensuring nums1 is the smaller array — binary search must be on the smaller to keep j valid
- Out-of-bounds partition: use `Integer.MIN_VALUE` for empty left and `Integer.MAX_VALUE` for empty right
- Even vs odd total length: `(m+n)` even → average of maxLeft and minRight; odd → maxLeft (use `(m+n+1)/2` formula)
- j = half - i can be negative if i is too large — the swap to ensure m ≤ n prevents this

## ✍️ Your turn
1. Ensure `nums1.length <= nums2.length` (swap if needed)
2. `half = (m+n+1)/2`, binary search `i` from 0 to m
3. `j = half - i`; compute `maxL1, minR1, maxL2, minR2` with ±INF for boundaries
4. If `maxL1 <= minR2 && maxL2 <= minR1`: return median (check odd/even)
5. Dry-run `nums1=[1,3], nums2=[2,4]` in your notebook — trace binary search steps and final partition
