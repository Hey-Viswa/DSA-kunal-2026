# AP010 — 3Sum

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Arrays`
> **Companies:** Adobe, Amazon, Microsoft, Morganstanley, Samsung
> **LeetCode:** [3sum](https://leetcode.com/problems/3sum/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums`, return all **unique triplets** `[nums[i], nums[j], nums[k]]`
such that `i != j != k` and `nums[i] + nums[j] + nums[k] == 0`.
The solution set must not contain duplicate triplets.

## 🧠 Intuition & Visualization
**Sort first, then fix one element and shrink a two-pointer window.**
After sorting, for a fixed `nums[i]`, the problem collapses to "find a pair in the
remaining subarray that sums to `-nums[i]`" — exactly the Two-Sum II approach.

```
nums = [-4, -1, -1, 0, 1, 2]   (sorted)
         i   L              R

Fix i=0  (-4): need pair summing to 4
  L=1(-1) R=5(2) → sum=-3 < 0 → L++
  L=2(-1) R=5(2) → sum= 1 < 0 → L++    (skip duplicate -1 handled here)
  L=3( 0) R=5(2) → sum= 2 < 0 → L++
  L=4( 1) R=5(2) → sum= 3 < 0 → L++
  L=5 == R → stop

Fix i=1  (-1): need pair summing to 1
  L=2(-1) R=5(2) → sum= 1 == 0 ✅ → add [-1,-1,2], then L++, R--
  L=3( 0) R=4(1) → sum= 1 == 0 ✅ → add [-1, 0,1], then L++, R--
  L=4 == R → stop

Fix i=2  (-1): nums[2] == nums[1] → SKIP (duplicate outer)
Fix i=3  ( 0): need pair summing to 0
  L=4(1) R=5(2) → sum= 3 > 0 → R--
  L=4 == R → stop
```

| Step | i (fixed) | L | R | sum | action |
|------|-----------|---|---|-----|--------|
| 1 | -1 | -1 | 2 | 0 | ✅ record `[-1,-1,2]`, advance both |
| 2 | -1 | 0 | 1 | 0 | ✅ record `[-1,0,1]`, advance both |
| 3 | -1 | — | — | — | L≥R, stop inner loop |

## 🐌 Brute Force
Three nested loops over all index triples `(i,j,k)`, collect sums equal to 0,
store each sorted triplet in a `HashSet` to deduplicate.
- **Time:** `O(n³)` · **Space:** `O(n)` for the set.

## ⚡ Optimal
**Sort + two pointers:**
1. Sort the array — `O(n log n)`.
2. Iterate `i` from `0` to `n-3`; skip if `nums[i] > 0` (no valid triple possible).
3. Skip duplicate values for `i`: if `nums[i] == nums[i-1]` (and `i > 0`), continue.
4. Set `L = i+1`, `R = n-1`.
5. While `L < R`:
   - `sum = nums[i] + nums[L] + nums[R]`
   - `sum == 0` → record triplet; skip duplicate `L` values; skip duplicate `R` values; `L++`, `R--`.
   - `sum < 0` → `L++`.
   - `sum > 0` → `R--`.

- **Time:** `O(n²)` · **Space:** `O(1)` extra (output list aside).

## 🔑 Pattern & Mnemonic
**"Sort → Fix → Squeeze."**
Every multi-sum problem on a sorted array follows the same skeleton:
fix the outermost pointer, then squeeze two pointers inward.
Mnemonic: *"Pin one, chase two."*

## ⚠️ Pitfalls
- **Duplicate outer element:** skip `i` when `nums[i] == nums[i-1]` (check `i > 0` first to avoid out-of-bounds).
- **Duplicate inner elements:** after recording a hit, advance `L` past duplicates AND `R` past duplicates before the next iteration.
- **Array must be sorted** before any pointer logic — easy to forget, hard to debug.
- Early exit: if `nums[i] > 0`, all remaining sums are positive → break immediately.

## ✍️ Your turn
1. Sort `nums` in-place.
2. Loop `i` from 0 to `n-3`; if `nums[i] > 0` break; if `nums[i] == nums[i-1]` (and `i>0`) skip.
3. Set `L = i+1`, `R = n-1`; enter inner while `L < R`.
4. Compute `sum`; on match add triplet and skip duplicates on both ends before advancing pointers.
5. On `sum < 0` do `L++`; on `sum > 0` do `R--`.
