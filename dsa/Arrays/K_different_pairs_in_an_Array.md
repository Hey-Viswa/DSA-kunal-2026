# K different pairs in an Array
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** Q101
> **Companies:** GoldmanSachs
> **LeetCode:** [k-diff-pairs-in-an-array](https://leetcode.com/problems/k-diff-pairs-in-an-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums` and an integer `k`, return the number of **unique k-diff pairs** in the array. A k-diff pair is (nums[i], nums[j]) where i ≠ j and |nums[i] - nums[j]| = k. Pairs are unordered; duplicates in output not counted.

## 🧠 Intuition & Visualization
Use a hash map/set. For each element x, check if x+k exists (and if k==0, count must be ≥ 2).

nums = [3,1,4,1,5], k=2:

| num x | look for x+k | found? |
|-------|--------------|--------|
| 3     | 5            | yes → count (3,5) |
| 1     | 3            | yes → count (1,3) |
| 4     | 6            | no    |
| 1     | 3            | already counted (use set of unique x) |
| 5     | 7            | no    |

Result = 2 pairs: (1,3) and (3,5).

## 🐌 Brute Force
All pairs i<j: check |nums[i]-nums[j]|==k, add pair to a set. **Time: O(n²)** / **Space: O(n)** for set.

## ⚡ Optimal
**Hash map:**
1. If k < 0: return 0.
2. Build a frequency map `freq`.
3. For each unique key x in freq: if k == 0, check freq[x] ≥ 2; if k > 0, check (x+k) in freq.
4. Count valid pairs.

**Time: O(n)** / **Space: O(n)**.

## 🎤 How to Explain to the Interviewer
"I need unique pairs with absolute difference k. The key insight: fix the smaller element x and look up x+k in a frequency map — that gives the pair uniquely. I build a frequency map, then iterate over unique keys. For k=0, the pair is (x,x) which requires at least two occurrences. For k>0, I just check if x+k exists. Pairs are inherently unique because I iterate unique x values and always look for x+k, so I never double-count. Time O(n), space O(n). Edge case: k < 0 → impossible since |diff| is non-negative."

## 🔑 Pattern & Mnemonic
**"Fix one, look up the other in a map"** for pair-counting. Mnemonic: *store frequencies, then for each x just ask "is x+k home?"*

## ⚠️ Pitfalls
- k = 0 is a special case: need ≥ 2 copies of same number.
- k < 0: return 0 immediately.
- Duplicate elements in input should not produce duplicate pairs — use unique keys for iteration.
- Don't use pairs (a,b) and (b,a) both — always look for x+k with x being the smaller.

## ✍️ Your turn
1. Return 0 if k < 0.
2. Build freq map from nums.
3. count = 0; for each unique x in freq: if k==0 and freq[x]>=2 count++; elif k>0 and x+k in freq count++.
4. Return count.
5. Dry-run [3,1,4,1,5], k=2 and [1,3,1,5,4], k=0 in your notebook.
