# Combination Sum I

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** AP044
> **Companies:** Adobe, Amazon, Deshaw, Microsoft, Oracle, Salesforce
> **LeetCode:** [combination-sum](https://leetcode.com/problems/combination-sum/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an array `candidates` of distinct positive integers and a target integer `target`, find all unique combinations where the chosen numbers sum to `target`. Each number in `candidates` may be used an unlimited number of times. The solution set must not contain duplicate combinations.

## 🧠 Intuition & Visualization

**Key insight:** Use backtracking with an index pointer. At each step, either include `candidates[i]` again (stay at index i — allows reuse) or move to `candidates[i+1]` (skip current). Prune when the remaining target goes negative.

**Recursion tree for candidates=[2,3,6,7], target=7:**

```
pick(idx=0, rem=7)
├── pick(0, 5) [took 2]
│   ├── pick(0, 3) [took 2]
│   │   ├── pick(0, 1) [took 2]
│   │   │   ├── pick(0,-1) ✗
│   │   │   └── pick(1,-2) ✗
│   │   └── pick(1, 0) [took 3] → ✓ [2,2,3]
│   └── pick(1, 2) [took 3]
│       └── pick(1,-1) ✗
├── pick(1, 4) [took 3]
│   └── pick(1, 1) [took 3]
│       └── pick(1,-2) ✗ ...
└── pick(3, 0) [took 7] → ✓ [7]
```

Result: [[2,2,3], [7]]

## 🐌 Brute Force

Generate all subsets (with repetition), filter those that sum to target. **Time:** exponential · **Space:** O(target/min_candidate) for depth

## ⚡ Optimal

**Backtracking with index**

- Sort candidates (optional but helps prune early).
- `backtrack(idx, currentList, remaining)`:
  - Base: remaining == 0 → add copy of currentList to result.
  - Base: remaining < 0 → return.
  - Loop from `idx` to end: add `candidates[i]`, recurse with same `i` (reuse allowed), remove (backtrack).

**Time:** O(n^(T/M)) where T=target, M=min candidate · **Space:** O(T/M) recursion depth

## 🎤 How to Explain to the Interviewer

"This is a classic backtracking problem. At each recursive call I have an index and a remaining target. I try adding each candidate from index i onwards — I don't go below i to avoid duplicate combinations like [3,2] and [2,3]. Since reuse is allowed, I pass the same index i when recursing. If remaining hits 0, I found a valid combination. If remaining goes negative, I prune. Sorting candidates first allows early termination when candidates[i] already exceeds remaining. Time is exponential in the worst case but the pruning makes it practical."

## 🔑 Pattern & Mnemonic

**Backtracking with index for combinations (with repetition)** — "same index for reuse, next index for next element." Mnemonic: **"Stay at i to reuse, advance to i+1 to move on."**

## ⚠️ Pitfalls

- To allow repetition, pass `i` (not `i+1`) in the recursive call.
- Always add a copy (not reference) of the current list to results when target is reached.
- Sorting + early break when `candidates[i] > remaining` improves performance significantly.
- If candidates can be 0, infinite recursion risk — problem guarantees positive integers.

## ✍️ Your turn

1. Sort the candidates array.
2. Write `backtrack(int idx, List<Integer> current, int remaining)`.
3. Base cases: remaining==0 → collect; loop with early break when candidates[i] > remaining.
4. For each i: add, recurse(i, ...), remove.
5. Dry-run with candidates=[2,3,5], target=8 in your notebook — draw the recursion tree.
