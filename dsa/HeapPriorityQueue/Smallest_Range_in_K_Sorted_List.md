# Smallest Range in K Sorted List
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `HeapPriorityQueue` · **ID:** AP127
> **Companies:** Accenture, Amazon, Deloitte, Google, Infosys, Oracle, Tcs, Visa
> **LeetCode:** [smallest-range-in-k-sorted](https://leetcode.com/problems/smallest-range-covering-elements-from-k-lists/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given k sorted lists of integers, find the smallest range [lo, hi] such that there is at least one number from each of the k lists in the range [lo, hi]. If there are multiple such ranges with the same length, return the one with the smaller left endpoint.

## 🧠 Intuition & Visualization
Use a min-heap to track one element from each list (the current "frontier"). The range spans from the heap minimum to the current maximum among tracked elements. Advance the pointer in the list from which the minimum came, updating the range if it improved.

Think of it as k runners in a race: you track the gap between the slowest (heap min) and fastest (current max). To shrink the gap, you push the slowest runner forward. You stop when any list is exhausted.

**Dry run: lists = [[4,10,15,24,26],[0,9,12,20],[5,18,22,30]]**

| Heap (val, list, idx) | curMin | curMax | Range | Best |
|-----------------------|--------|--------|-------|------|
| {(0,1,0),(4,0,0),(5,2,0)} | 0 | 5 | [0,5] | [0,5] |
| advance list 1: push 9; {(4,0,0),(5,2,0),(9,1,1)} | 4 | 9 | [4,9] | [0,5] |
| advance list 0: push 10; {(5,2,0),(9,1,1),(10,0,1)} | 5 | 10 | [5,10] | [0,5] |
| advance list 2: push 18; {(9,1,1),(10,0,1),(18,2,1)} | 9 | 18 | [9,18] | [0,5] |
| ... continue until a list is exhausted | | | | **[20,24]** |

## 🐌 Brute Force
Generate all possible ranges by picking one element from each list, compute all combinations. **Time: O(n^k) where n = max list length / Space: O(k).**

## ⚡ Optimal
**Min-heap + tracking current max.**
- Push the first element from each list into a min-heap storing `(value, listIndex, elementIndex)`.
- Track `curMax` as the maximum among initially pushed elements.
- While heap is not empty:
  - Pop `(val, li, ei)` — this is `curMin`.
  - Update best range if `curMax - curMin < best`.
  - If `ei + 1 >= list[li].size()`, stop (a list is exhausted).
  - Push `list[li][ei+1]`, update `curMax`.

**Time: O(n·k·log k) where n = avg list length / Space: O(k)**

## 🎤 How to Explain to the Interviewer
"I need to find the tightest window that covers all k lists. I use a min-heap to always know which list has the current minimum element. I also track the current maximum. The current range is [heap_min, cur_max]. To potentially shrink the range, I advance the list that gave the minimum — pop it from the heap, push the next element from that list, update cur_max. The range can only shrink if the new minimum is larger while max stays same or drops. I stop as soon as any list runs out because I can't cover it anymore. Time is O(nk log k), space O(k)."

## 🔑 Pattern & Mnemonic
**Pattern:** K-way merge with sliding window tracking min and max.
**Mnemonic:** "Chase the minimum, track the maximum — stop when any list dies."

## ⚠️ Pitfalls
- Must initialize `curMax` from the first elements of all lists before the loop.
- Stop condition: when any list is exhausted after advancing, not when heap is empty in general.
- Range comparison: smaller length wins; tie-break on smaller left endpoint.
- The heap stores `(value, listIndex, elementIndex)` — all three fields needed.

## ✍️ Your turn
1. Initialize heap by pushing `(lists[i][0], i, 0)` for all i; track initial `curMax`.
2. Set `bestRange = [curMin, curMax]`.
3. Loop: pop min, check if update is needed, break if list exhausted, push next element, update `curMax`.
4. Dry-run on `[[4,10,15],[0,9,12],[5,18,22]]` in your notebook tracking heap and curMax each step.
5. Verify the final answer covers at least one element from each list.
