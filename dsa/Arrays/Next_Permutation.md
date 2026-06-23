# Next Permutation
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q031
> **Companies:** Adobe, GoldmanSachs, Microsoft, Uber
> **LeetCode:** [next-permutation](https://leetcode.com/problems/next-permutation/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of integers `nums`, rearrange it into the lexicographically next greater permutation. If no such permutation exists (array is in descending order), rearrange to the lowest possible order (ascending). Do this in-place with O(1) extra space.

## 🧠 Intuition & Visualization
The idea: find the rightmost "dip" (where an element is smaller than its right neighbor), swap it with the smallest element to its right that is larger than it, then reverse the suffix.

Example: `[1, 3, 5, 4, 2]`

| Step | Action | Array |
|------|--------|-------|
| Start | — | [1, 3, 5, 4, 2] |
| Find dip | index 1 (nums[1]=3 < nums[2]=5) | pivot at idx 1 |
| Find successor | rightmost element > 3 in suffix [5,4,2] → 4 at idx 3 | — |
| Swap | swap nums[1] and nums[3] | [1, 4, 5, 3, 2] |
| Reverse suffix | reverse [5, 3, 2] → [2, 3, 5] | [1, 4, 2, 3, 5] |

Result: `[1, 4, 2, 3, 5]` — the next permutation.

## 🐌 Brute Force
Generate all permutations in sorted order and find the one after the current. Factorial time — impractical.
- **Time:** O(n! × n)
- **Space:** O(n!)

## ⚡ Optimal
Three-step in-place algorithm:
1. Find pivot: scan right-to-left, find last index `i` where `nums[i] < nums[i+1]`.
2. Find successor: scan right-to-left, find last index `j` where `nums[j] > nums[i]`. Swap `nums[i]` and `nums[j]`.
3. Reverse suffix: reverse the subarray from `i+1` to end.
- **Time:** O(n)
- **Space:** O(1)

Special case: if no pivot found (entire array descending), just reverse the whole array.

## 🎤 How to Explain to the Interviewer
"We need the next lexicographic permutation in-place. The brute-force of generating all permutations is O(n!) — not acceptable. The key insight is that the next permutation only changes the first 'dip' from the right — the leftmost position where the sequence stops increasing from right to left. I find that pivot index, then find the smallest number to its right that is still larger than the pivot, swap them, and finally reverse the suffix after the pivot to get the smallest arrangement. This is O(n) time and O(1) space. Edge case: if the array is fully descending (no pivot), just reverse the whole array to get the smallest permutation."

## 🔑 Pattern & Mnemonic
**Find dip → swap with successor → reverse suffix**
Mnemonic: "Dip, Swap, Flip" — three steps, done.

## ⚠️ Pitfalls
- Scanning left-to-right for the dip instead of right-to-left — gives wrong pivot.
- When finding successor, you need the rightmost one > pivot (to get the smallest increase).
- Forgetting the reverse step — swapping alone doesn't give next permutation, the suffix must be ascending.
- All-descending array (e.g., `[3,2,1]`) — no pivot found, reverse entire array.

## ✍️ Your turn
1. Scan from right to find `i` where `nums[i] < nums[i+1]`. If none, reverse all and return.
2. Scan from right to find `j` where `nums[j] > nums[i]`. Swap `nums[i]` and `nums[j]`.
3. Reverse the suffix `nums[i+1..end]`.
4. Dry-run `[2, 3, 1]` → expected `[3, 1, 2]` in your notebook.
5. Test edge: `[3, 2, 1]` → expected `[1, 2, 3]`.
