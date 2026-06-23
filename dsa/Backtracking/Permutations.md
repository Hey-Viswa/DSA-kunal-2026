# Permutations
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** Q049
> **Companies:** Google
> **LeetCode:** [permutations](https://leetcode.com/problems/permutations/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `nums` of distinct integers, return all possible permutations. You can return the answer in any order.

## 🧠 Intuition & Visualization
Backtracking: at each step, choose one of the remaining (unused) numbers to place at the current position. After recursing, undo the choice (backtrack).

Example: `nums = [1, 2, 3]`

Decision tree (partial):
```
[]
├── [1] → [1,2] → [1,2,3] ✓
│       → [1,3] → [1,3,2] ✓
├── [2] → [2,1] → [2,1,3] ✓
│       → [2,3] → [2,3,1] ✓
├── [3] → [3,1] → [3,1,2] ✓
│       → [3,2] → [3,2,1] ✓
```

| Call | current | remaining | Adds to result |
|------|---------|-----------|---------------|
| top | [] | [1,2,3] | — |
| choose 1 | [1] | [2,3] | — |
| choose 2 | [1,2] | [3] | — |
| choose 3 | [1,2,3] | [] | [1,2,3] ✓ |

## 🐌 Brute Force
Same structure — there's no way to avoid visiting all n! permutations since we must output them all.

## ⚡ Optimal
Backtracking with a visited boolean array OR in-place swap approach.

**Swap approach** (avoids extra space for visited):
1. `permute(nums, start, result)`: if `start == nums.length`, add copy to result.
2. For i from start to end: swap `nums[start]` and `nums[i]`, recurse with `start+1`, swap back.

- **Time:** O(n × n!) — n! permutations, each copy takes O(n)
- **Space:** O(n) recursion depth

## 🎤 How to Explain to the Interviewer
"We need all permutations of distinct integers. Backtracking is the natural fit: fix one element at the current position, recursively permute the rest, then backtrack. The swap-based approach fixes position `start` by swapping each element from `start` to end into that position, recursing, then swapping back. This avoids a separate 'used' array. Time is O(n × n!) — there are n! permutations and each takes O(n) to copy. Space is O(n) for the recursion stack. Edge case: single element array returns `[[nums[0]]]`, empty array returns `[[]]`."

## 🔑 Pattern & Mnemonic
**Backtracking with swap-and-recurse**
Mnemonic: "Fix position, swap in each candidate, recurse, swap back."

## ⚠️ Pitfalls
- Forgetting to make a copy when adding to results — the array is mutated during backtracking.
- Using the swap approach for arrays with duplicates — swap approach generates duplicates; use visited array instead for LC 47 (Permutations II).
- Off-by-one in loop bounds: `for i from start to n-1`.

## ✍️ Your turn
1. Write `permute(int[] nums, int start, List<List<Integer>> result)`.
2. Base: `start == nums.length` → add `new ArrayList<>` from nums to result.
3. For i from start to nums.length-1: swap(nums, start, i), recurse(start+1), swap back.
4. Dry-run `[1,2,3]` on paper showing the full swap tree.
5. Bonus: modify for Permutations II (with duplicates) — what changes?
