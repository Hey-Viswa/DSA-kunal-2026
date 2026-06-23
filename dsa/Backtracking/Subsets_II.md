# Subsets II

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** AP050
> **Companies:** Adobe, Amazon, Apple, Flipkart, Google, Meta, Microsoft, Swiggy, Tcs, Uber
> **LeetCode:** [subsets-ii](https://leetcode.com/problems/subsets-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an integer array `nums` that may contain duplicates, return all possible subsets (the power set). The solution set must not contain duplicate subsets. Return the result in any order.

## 🧠 Intuition & Visualization

**Key insight:** Sort the array. Use backtracking with an index. At each recursion level, skip elements that are the same as the previous element at the same level (same as Combination Sum II's duplicate-skip trick).

**Example:** nums = [1, 2, 2]

After sort: [1, 2, 2]

| State | Current subset | Result added |
|-------|---------------|--------------|
| start=0 | []           | [] ✓         |
| pick 1  | [1]          | [1] ✓        |
| pick 2  | [1,2]        | [1,2] ✓      |
| pick 2  | [1,2,2]      | [1,2,2] ✓    |
| skip 2 (dup at lvl) | — | —         |
| back to start=0, skip 1 |          |              |
| pick 2  | [2]          | [2] ✓        |
| pick 2  | [2,2]        | [2,2] ✓      |
| skip 2 (dup at lvl) | — | —         |

Result: [[], [1], [1,2], [1,2,2], [2], [2,2]]

## 🐌 Brute Force

Generate all 2^n subsets, convert each to a sorted list, put into a HashSet to deduplicate. **Time:** O(2^n · n) · **Space:** O(2^n · n)

## ⚡ Optimal

**Backtracking with sort + skip duplicates at same level**

- Sort `nums`.
- `backtrack(start, current)`:
  - Add a copy of `current` to result.
  - Loop from `start` to end:
    - Skip if `i > start && nums[i] == nums[i-1]`.
    - Add `nums[i]`, recurse(`i+1`, current), remove.

**Time:** O(2^n · n) · **Space:** O(n) recursion depth

## 🎤 How to Explain to the Interviewer

"Subsets II is the power set problem with duplicates. I sort the array first so duplicates are adjacent. In backtracking, I immediately add the current subset to the result (including empty). I then loop from the current start index, skipping any element that equals the previous element at the same recursive level — condition: i > start AND nums[i] == nums[i-1]. This prevents duplicate subsets. Unlike Combination Sum, here I add the subset at every level (not just at a target), so the base case is implicit. Edge cases: all elements the same, empty input."

## 🔑 Pattern & Mnemonic

**Subset backtracking with duplicate skip** — "add immediately, skip same-level duplicates." Mnemonic: **"Add now, advance with skip-on-dup."**

Same pattern as: Combination Sum II, Permutations II.

## ⚠️ Pitfalls

- Add the current subset at the START of each call (not just at a leaf) — every node in the recursion tree is a valid subset.
- Skip condition is `i > start` not `i > 0` — you CAN pick the same value at a deeper level.
- Sort is mandatory; without it the duplicate-skip doesn't work.
- Always add a copy (deep copy) of `current`, not a reference.

## ✍️ Your turn

1. Sort `nums`.
2. Write `backtrack(int start, List<Integer> current)`.
3. At the top of the function: `result.add(new ArrayList<>(current))`.
4. Loop from start: skip-dup check; add nums[i]; recurse(i+1); remove.
5. Dry-run with nums=[1,1,2,2] in your notebook — list all 9 unique subsets.
