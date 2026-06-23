# Merge overlapping intervals
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Intervals` · **ID:** AP014
> **Companies:** Google
> **LeetCode:** [merge-intervals](https://leetcode.com/problems/merge-intervals/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of intervals [start, end], merge all overlapping intervals and return the resulting array of non-overlapping intervals that cover all intervals in the input.

## 🧠 Intuition & Visualization
**Sort by start time**: Once sorted, intervals that overlap must be adjacent. Walk through and extend the current interval's end when the next interval's start is <= current end.

Sort [1,3],[2,6],[8,10],[15,18]:

| Current interval | Next | Overlap? | Action |
|-----------------|------|----------|--------|
| [1,3] | [2,6] | yes (2≤3) | extend end to 6 → [1,6] |
| [1,6] | [8,10] | no (8>6) | push [1,6], start new |
| [8,10] | [15,18] | no (15>10) | push [8,10], start new |
| [15,18] | — | — | push [15,18] |

Result: [[1,6],[8,10],[15,18]]

## 🐌 Brute Force
For every pair of intervals, check if they overlap and merge them. Repeat until no more merges are possible.
- **Time:** O(n²) · **Space:** O(n)

## ⚡ Optimal
**Sort + Linear scan**:
- Sort intervals by start time.
- Initialize result with the first interval.
- For each subsequent interval: if its start <= last interval's end, merge (update end to max of both ends). Otherwise, add it as a new interval.
- **Time:** O(n log n) · **Space:** O(n) for output

## 🎤 How to Explain to the Interviewer
"We need to merge overlapping intervals. The key insight is: after sorting by start time, any overlapping intervals must be adjacent. So I sort in O(n log n), then do a single linear pass. I keep the current merged interval and check if the next interval's start is within the current end. If yes, extend the end. If no, finalize and push to result, start new. Merging means taking max of the two ends, not just the next end. Time is O(n log n) dominated by sort, space is O(n) for output."

## 🔑 Pattern & Mnemonic
**Sort + Greedy merge** — sorting makes the problem one-directional.
Mnemonic: **SEMI** — Sort, Extend (merge), Move to next, Include result.

## ⚠️ Pitfalls
- When merging, use `max(curr_end, next_end)` — the next interval might be fully contained inside the current one (e.g., [1,10] and [2,5]).
- Don't forget to add the last interval to results after the loop ends.
- Input might already be sorted — still handle it generically.
- Touching intervals like [1,2] and [2,3] — is start <= end, so they merge to [1,3]. Check the problem statement.

## ✍️ Your turn
1. Sort intervals by start: `Arrays.sort(intervals, (a, b) -> a[0] - b[0])`.
2. Initialize result list with `intervals[0]`.
3. Loop from index 1: `last = result.get(result.size()-1)`. If `intervals[i][0] <= last[1]`: `last[1] = max(last[1], intervals[i][1])`. Else: add `intervals[i]` to result.
4. Convert result list to array and return.
5. Dry-run [[1,4],[4,5],[2,3],[7,9]] in your notebook — sort first, then trace merges.
