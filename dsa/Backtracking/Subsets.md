# Subsets
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** Q114
> **Companies:** Adobe
> **LeetCode:** [subsets](https://leetcode.com/problems/subsets/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums` of **distinct** integers, return all possible subsets (the power set). The solution set must not contain duplicate subsets; order of subsets doesn't matter.

## 🧠 Intuition & Visualization
At each index we have two choices: include or exclude the element. This gives 2^n subsets.

nums = [1,2,3]:

| decision path | subset |
|--------------|--------|
| skip 1,skip 2,skip 3 | [] |
| skip 1,skip 2,take 3 | [3] |
| skip 1,take 2,skip 3 | [2] |
| skip 1,take 2,take 3 | [2,3] |
| take 1,skip 2,skip 3 | [1] |
| take 1,skip 2,take 3 | [1,3] |
| take 1,take 2,skip 3 | [1,2] |
| take 1,take 2,take 3 | [1,2,3] |

All 2^3 = 8 subsets.

## 🐌 Brute Force
Same structure as optimal — generate all 2^n subsets. No "bad" brute force here since all subsets must be enumerated.

## ⚡ Optimal
**Backtracking (recursive):**
1. `backtrack(start, current)`: add current to result; iterate i from start to n-1: add nums[i] to current, recurse(i+1, current), remove nums[i].

**OR Bit manipulation:** for mask from 0 to 2^n - 1: bits set in mask indicate which elements to include.

Both are **Time: O(n · 2^n)** (n elements per subset × 2^n subsets) / **Space: O(n · 2^n)**.

## 🎤 How to Explain to the Interviewer
"I need all 2^n subsets of a distinct-element array. Backtracking is the natural fit: I maintain a current subset and recurse through indices starting from the current position. At each recursive call I add the current state to the result (including the empty subset at the root). Then I try including each remaining element, recurse, and backtrack by removing it. This gives every subset exactly once since we only move forward in index (no duplicates). Time is O(n·2^n) — building each of 2^n subsets takes O(n). The bit-mask approach is an elegant alternative. Distinct elements means no deduplication logic needed."

## 🔑 Pattern & Mnemonic
**"Backtracking: add current state at every node"** (not just leaves). Mnemonic: *every node in the decision tree is a valid subset — collect them all, not just leaves.*

## ⚠️ Pitfalls
- Add to result at the start of recursion (before choosing), not only at leaf nodes.
- Start the loop from `start` (not 0) to avoid using elements before the current position — prevents duplicates.
- Distinct elements guaranteed → no need for sorting + skipping duplicates (that's Subsets II).
- Empty subset [] must be included.

## ✍️ Your turn
1. result = [], current = []. Call backtrack(0).
2. In backtrack(start): result.append(list(current)). For i from start to n-1: current.append(nums[i]); backtrack(i+1); current.pop().
3. Return result.
4. Also implement the bitmask version: for mask 0..2^n-1, extract bits.
5. Dry-run [1,2,3] in your notebook — draw the backtracking tree with current state at each node.
