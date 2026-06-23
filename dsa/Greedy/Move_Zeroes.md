# Move Zeroes

> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Greedy` · **ID:** Q087
> **Companies:** GoldmanSachs
> **LeetCode:** [move-zeroes](https://leetcode.com/problems/move-zeroes/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an integer array `nums`, move all `0`s to the end while maintaining the relative order of non-zero elements. Do this in-place without making a copy of the array.

## 🧠 Intuition & Visualization

Use a slow pointer `insertPos` to track where the next non-zero should go. Scan with a fast pointer — whenever a non-zero is found, place it at `insertPos` and advance.

Example: `nums = [0, 1, 0, 3, 12]`

| step | fast | nums[fast] | insertPos | array after |
|------|------|------------|-----------|-------------|
| 0 | 0 | 0 | 0 | no change |
| 1 | 1 | 1 | 0→1 | [1,1,0,3,12] |
| 2 | 2 | 0 | 1 | no change |
| 3 | 3 | 3 | 1→2 | [1,3,0,3,12] |
| 4 | 4 | 12 | 2→3 | [1,3,12,3,12] |
| fill zeros | — | — | — | [1,3,12,0,0] |

## 🐌 Brute Force

- Create a new array, copy non-zeros, fill rest with zeros. But this uses extra space.
- **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal

**Technique:** Two-pointer (slow/fast) in-place.

1. `insertPos = 0`.
2. Scan `fast` from 0 to n-1: if `nums[fast] != 0`, set `nums[insertPos++] = nums[fast]`.
3. Fill `nums[insertPos..n-1]` with 0.

Alternative (fewer writes): swap `nums[insertPos]` and `nums[fast]` when `nums[fast] != 0` and `insertPos != fast`.

**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"I use two pointers: a slow pointer insertPos and a fast scanner. Whenever the fast pointer finds a non-zero, I write it to insertPos and advance insertPos. After the scan, all non-zeros are placed at the front in original order, and I fill the remaining positions with zeros. This is O(n) time, O(1) space, in-place. The swap variant is also valid and avoids the fill step but does more swaps overall."

## 🔑 Pattern & Mnemonic

**Two-pointer partition**: "insertPos chases non-zeros. Compact to front, fill rest with zeros."

## ⚠️ Pitfalls

- Must maintain relative order — can't sort or just move zeros.
- After compacting non-zeros, remember to zero-fill from insertPos to end.
- Swap variant: `if insertPos < fast` before swapping, or you'll do redundant self-swaps.
- All zeros → insertPos never advances, entire array gets zero-filled (already zeros, no harm).

## ✍️ Your turn

1. Init `insertPos = 0`.
2. Loop fast from 0 to n-1: if non-zero, `nums[insertPos++] = nums[fast]`.
3. Loop from insertPos to n-1: `nums[i] = 0`.
4. Dry-run `[0,0,1]` in your notebook — verify result `[1,0,0]`.
5. Also try the swap variant: swap when `nums[fast]!=0 && fast > insertPos`.
