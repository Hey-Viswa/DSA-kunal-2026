# Find Pivot Element
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `BinarySearch` · **ID:** Q099
> **Companies:** GoldmanSachs
> **LeetCode:** [find-pivot-index](https://leetcode.com/problems/find-pivot-index/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, return the **pivot index** — the index where the sum of all elements to the left equals the sum of all elements to the right. If no such index exists, return -1. If there are multiple, return the leftmost.

## 🧠 Intuition & Visualization
Precompute total sum. For each index i, left sum = prefix[i], right sum = total - prefix[i] - nums[i]. Check equality without scanning each time.

| idx | 0 | 1 | 2 | 3 | 4 | 5 |
|-----|---|---|---|---|---|---|
| nums | 1 | 7 | 3 | 6 | 5 | 6 |
| leftSum | 0 | 1 | 8 | 11 | 17 | 22 |
| rightSum (total=28-nums[i]-leftSum) | 27 | 20 | 14 | 11 | 6 | 0 |
| equal? | N | N | N | **Y(i=3)** | N | N |

Pivot at index 3: leftSum=11, rightSum=11.

## 🐌 Brute Force
For each index i, compute left sum and right sum by scanning. **Time: O(n²)** / **Space: O(1)**.

## ⚡ Optimal
**Prefix sum trick:**
1. Compute `total = sum(nums)`.
2. Maintain `leftSum = 0`.
3. For each i: `rightSum = total - leftSum - nums[i]`. If leftSum == rightSum, return i.
4. Add nums[i] to leftSum.
5. Return -1.

**Time: O(n)** / **Space: O(1)**.

## 🎤 How to Explain to the Interviewer
"The pivot index splits the array so left sum equals right sum. I compute the total sum first. Then I scan left-to-right maintaining a running left sum. The right sum at index i is just total minus left sum minus nums[i] — no second scan needed. If they're equal, I've found the leftmost pivot and return immediately. This is O(n) time and O(1) space. Edge cases: empty array returns -1; single element always has 0 on both sides so it's the pivot; multiple pivots — leftmost is returned by the scan order."

## 🔑 Pattern & Mnemonic
**"Total sum minus running prefix"** to find balance point. Mnemonic: *left + pivot + right = total → left == right when pivot = total - 2*left - nums[i] ... just check left == total - left - nums[i].*

## ⚠️ Pitfalls
- The pivot element itself is NOT included in either left or right sum.
- Index 0 is a valid pivot if right sum == 0 (and nums[0] contributes nothing to left).
- Index n-1 is a valid pivot if left sum == 0.
- Return the first match, not just any match.

## ✍️ Your turn
1. Compute total sum.
2. Initialize leftSum = 0.
3. Loop i from 0 to n-1: check leftSum == total - leftSum - nums[i]; update leftSum += nums[i].
4. Return -1 after loop.
5. Dry-run [1,7,3,6,5,6] in your notebook — confirm index 3.
