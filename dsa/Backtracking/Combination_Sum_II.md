# Combination Sum II

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** AP045
> **Companies:** Adobe, Amazon, GoldmanSachs, Microsoft, Oracle
> **LeetCode:** [combination-sum-ii](https://leetcode.com/problems/combination-sum-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given a collection `candidates` (may contain duplicates) and a `target`, find all unique combinations that sum to `target`. Each element may be used only once. The solution set must not contain duplicate combinations.

## 🧠 Intuition & Visualization

**Key insight:** Sort first. Use each element at most once (pass `i+1` for recursion). Skip duplicate elements at the same recursion level to avoid duplicate combinations: if `candidates[i] == candidates[i-1]` and `i > start`, skip.

**Example:** candidates=[1,1,2,5,6,7,10], target=8

After sort: [1,1,2,5,6,7,10]

| Level | Choice | Path so far | Note |
|-------|--------|-------------|------|
| 0     | [0]=1  | [1]         | first 1, OK |
| 1     | [1]=1  | [1,1]       | OK (this is i=start, not skipped) |
| 2     | [2]=2  | [1,1,2]     | ... |
| 0     | [1]=1  | [1]         | SKIP — same as candidates[0], i>start |
| 0     | [2]=2  | [2]         | OK |
| ...   |        | [1,7] → sum=8 ✓, [2,6] → sum=8 ✓, [1,2,5] → sum=8 ✓ | |

## 🐌 Brute Force

Generate all subsets, filter by sum == target, deduplicate using a Set of sorted lists. **Time:** O(2^n · n) · **Space:** O(2^n)

## ⚡ Optimal

**Backtracking with duplicate-skip**

- Sort `candidates`.
- `backtrack(start, current, remaining)`:
  - Base: remaining == 0 → add copy.
  - Loop from `start` to end:
    - **Skip duplicates at same level**: if `i > start && candidates[i] == candidates[i-1]`, continue.
    - If `candidates[i] > remaining`, break (sorted → no point continuing).
    - Add, recurse(`i+1`, ...), remove.

**Time:** O(2^n) worst case · **Space:** O(n) recursion depth

## 🎤 How to Explain to the Interviewer

"The key difference from Combination Sum I is two things: each element can be used only once, so I recurse with i+1; and candidates have duplicates, so I must skip them at the same recursive level to avoid duplicate results. I sort first, then in the loop, if the current element equals the previous one and we're not at the start of this level, I skip it. This elegantly eliminates all duplicate combinations. Edge cases: multiple copies of the same number (some valid, like using two 1s when three 1s exist), all elements the same."

## 🔑 Pattern & Mnemonic

**Backtracking + sort + skip-duplicate-at-same-level** — "i+1 for no reuse, skip if same as prev and i>start." Mnemonic: **"Sort, step forward, skip same sibling."**

## ⚠️ Pitfalls

- The skip condition is `i > start` (not `i > 0`) — you can pick the same value at a deeper level, just not the same position at the same level.
- Use `i+1` (not `i`) in the recursive call — no reuse.
- Sort is mandatory for the duplicate-skip trick to work.
- Early break when `candidates[i] > remaining` requires sorted order.

## ✍️ Your turn

1. Sort candidates.
2. Write `backtrack(int start, List<Integer> current, int remaining)`.
3. In the loop: check `i > start && candidates[i] == candidates[i-1]` → skip; check `candidates[i] > remaining` → break.
4. Add, recurse(i+1, ...), remove.
5. Dry-run with candidates=[1,1,1,2], target=3 in your notebook — verify only [1,2] and [1,1,1] appear once each.
