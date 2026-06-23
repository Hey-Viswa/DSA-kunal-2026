# Merge Intervals
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Intervals` · **ID:** Q059
> **Companies:** Google
> **LeetCode:** [merge-intervals](https://leetcode.com/problems/merge-intervals/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of intervals `[start, end]`, merge all overlapping intervals and return the merged list. Intervals `[a,b]` and `[c,d]` overlap if `c <= b`.

## 🧠 Intuition & Visualization
Sort intervals by start. Walk left to right: if the current interval overlaps with the last merged one, extend the end. Otherwise, push a new interval.

Input: [[1,3],[2,6],[8,10],[15,18]]

| i | current | last merged | Action |
|---|---------|-------------|--------|
| 0 | [1,3] | — | push [1,3] |
| 1 | [2,6] | [1,3] | 2≤3 → extend to [1,6] |
| 2 | [8,10] | [1,6] | 8>6 → push [8,10] |
| 3 | [15,18] | [8,10] | 15>10 → push [15,18] |

Result: [[1,6],[8,10],[15,18]]

## 🐌 Brute Force
For every pair of intervals check overlap; if overlapping, merge them and restart. Very slow.
**Time:** O(n²) · **Space:** O(n)

## ⚡ Optimal
Sort by start → single pass merging.
**Time:** O(n log n) for sort + O(n) pass = O(n log n) · **Space:** O(n) for output

## 🎤 How to Explain to the Interviewer
"After sorting by start time, any overlapping intervals must be adjacent — so I only need one pass. I maintain the last merged interval; if the current interval's start is within the last merged end, I extend the end to the max of both ends. Otherwise I start a new interval. Sorting costs O(n log n), the merge pass is O(n). Edge cases: single interval, all intervals disjoint, all intervals overlapping into one, intervals given in reverse order."

## 🔑 Pattern & Mnemonic
**Sort by start, then greedy single-pass merge.**
Mnemonic: "Sort first, then just check if current start ≤ last end."

## ⚠️ Pitfalls
- Extend end as `max(lastEnd, currentEnd)` — don't just take currentEnd (a smaller interval fully inside another could shrink it).
- Sort stability doesn't matter here but sorting is mandatory.
- Intervals where `[a,b]` and `[b,c]` share an endpoint: they DO overlap (c ≤ b is false but b ≤ b is true).

## ✍️ Your turn
1. Sort `intervals` by `intervals[i][0]`.
2. Initialize result list; push `intervals[0]`.
3. For each subsequent interval: if `current[0] <= last[1]`, update `last[1] = max(last[1], current[1])`, else push current as new.
4. Return result.
5. Dry-run [[1,4],[4,5]] in your notebook (expect [[1,5]]).
