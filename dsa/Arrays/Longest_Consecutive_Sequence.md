# Longest Consecutive Sequence
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q051
> **Companies:** Google
> **LeetCode:** [longest-consecutive-sequence](https://leetcode.com/problems/longest-consecutive-sequence/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an unsorted array of integers `nums`, return the length of the longest consecutive elements sequence. You must write an algorithm that runs in O(n) time.

## 🧠 Intuition & Visualization
Insert all numbers into a HashSet. For each number, check if it is the START of a sequence (i.e., `num-1` is NOT in the set). If so, count how long the sequence goes by checking `num+1`, `num+2`, etc.

Example: `nums = [100, 4, 200, 1, 3, 2]`
Set: `{100, 4, 200, 1, 3, 2}`

| num | Is start? (num-1 not in set) | Sequence | Length |
|-----|----------------------------|----------|--------|
| 100 | Yes (99 not in set) | 100 | 1 |
| 4 | No (3 in set) | — | — |
| 200 | Yes (199 not in set) | 200 | 1 |
| 1 | Yes (0 not in set) | 1,2,3,4 | 4 |
| 3 | No (2 in set) | — | — |
| 2 | No (1 in set) | — | — |

Answer = **4** (sequence 1,2,3,4)

## 🐌 Brute Force
Sort the array, then scan linearly for the longest consecutive run.
- **Time:** O(n log n) — limited by sorting
- **Space:** O(1) or O(n) depending on sort

## ⚡ Optimal
HashSet approach — each element is visited at most twice (once as start check, once while counting).
- **Time:** O(n)
- **Space:** O(n) for the HashSet

Steps:
1. Add all elements to a HashSet.
2. For each `num` in set: if `num-1` not in set (it's a sequence start):
   - Count consecutive elements `num, num+1, num+2, ...` while they exist in set.
   - Update max length.
3. Return max length.

## 🎤 How to Explain to the Interviewer
"The key constraint is O(n) time. Sorting would be O(n log n). The insight: put everything in a HashSet for O(1) lookups. For each number, only start counting if it's the beginning of a sequence — meaning `num-1` is NOT in the set. Then count how long the streak goes. This prevents redundant work — each number is the start of at most one sequence, and each number is visited at most twice across all sequence counting. Overall O(n) time, O(n) space. Edge cases: empty array returns 0, all duplicates returns 1 (HashSet deduplicates)."

## 🔑 Pattern & Mnemonic
**HashSet + only start counting from sequence beginnings**
Mnemonic: "Only enter the race at the starting line — skip midpoints."

## ⚠️ Pitfalls
- Trying to count from every element — this degrades to O(n^2).
- Using a sorted array/TreeSet instead of HashSet — that's O(n log n), violating the constraint.
- Duplicate values in input: HashSet handles this automatically.
- Empty array: return 0 explicitly.

## ✍️ Your turn
1. Add all `nums` into a `HashSet<Integer> set`.
2. Initialize `maxLen = 0`.
3. For each `num` in `set`: if `!set.contains(num-1)` → it's a start. Count streak: while `set.contains(currentNum)` → `currentNum++`, `streak++`. Update `maxLen`.
4. Return `maxLen`.
5. Dry-run `[0,3,7,2,5,8,4,6,0,1]` → expected 9 (sequence 0-8).
