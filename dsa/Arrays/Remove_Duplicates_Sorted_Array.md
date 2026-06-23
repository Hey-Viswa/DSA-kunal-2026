# Remove Duplicates Sorted Array
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** Q001
> **Companies:** Amazon, Google, Microsoft, Meta
> **LeetCode:** [remove-duplicates-from-sorted-array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a sorted array `nums` in non-decreasing order, remove duplicates in-place so each element appears only once. Return the count `k` of unique elements. The first k elements of nums should contain the unique elements in order. (LeetCode 26.)

## 🧠 Intuition & Visualization
Two-pointer technique: `slow` pointer marks the last confirmed unique position; `fast` pointer scans ahead.

**Dry run: nums = [1,1,2,3,3,4]:**

| fast | nums[fast] | slow | Action |
|------|-----------|------|--------|
| 0 | 1 | 0 | Initialize |
| 1 | 1 | 0 | Same as nums[slow], skip |
| 2 | 2 | 1 | Different → slow++, nums[slow]=2 |
| 3 | 3 | 2 | Different → slow++, nums[slow]=3 |
| 4 | 3 | 2 | Same, skip |
| 5 | 4 | 3 | Different → slow++, nums[slow]=4 |

Result: nums = [1,2,3,4,...], k = 4.

## 🐌 Brute Force
Use a set to collect unique elements, copy back to array. **Time: O(n) / Space: O(n)** — but violates in-place constraint.

## ⚡ Optimal
**Two-pointer in-place.**
- `slow = 0`; loop `fast` from 1 to n-1.
- If `nums[fast] != nums[slow]`: `slow++; nums[slow] = nums[fast]`.
- Return `slow + 1`.

**Time: O(n) / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"Since the array is sorted, duplicates are adjacent. I use two pointers: slow tracks the last unique element position, fast scans forward. Whenever fast finds a value different from slow's value, I advance slow and write that value there. At the end, slow+1 is the count of unique elements. This runs in O(n) time and O(1) space — fully in-place. Edge cases: empty array returns 0; array of all same elements returns 1; array with no duplicates returns n."

## 🔑 Pattern & Mnemonic
**Two-pointer: slow writes, fast reads.** Mnemonic: "Slow is the last unique stamp; fast explores ahead."

## ⚠️ Pitfalls
- Starting fast at index 0 (should start at 1) causing off-by-one.
- Returning `slow` instead of `slow + 1` (slow is 0-indexed).
- Forgetting that the array must be sorted for this to work (adjacent duplicates).
- Modifying elements beyond index slow is fine (problem doesn't care about remaining elements).

## ✍️ Your turn
1. Handle edge case: empty array → return 0.
2. Initialize `slow = 0`.
3. Loop `fast` from 1 to n-1; on mismatch, increment slow and copy.
4. Return `slow + 1`.
5. Dry-run [0,0,1,1,1,2,2,3,3,4] in your notebook — trace slow and fast pointers.
