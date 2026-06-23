# Activity Selection
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP184
> **Companies:** Adobe, Amazon, Apple, Bloomberg, Swiggy (and others — classic greedy problem)
> **LeetCode:** [activity-selection](https://leetcode.com/problems/activity-selection/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given n activities with start and finish times, select the maximum number of activities that can be performed by a single person (no two activities can overlap). A person can only do one activity at a time. (Classic greedy / CLRS problem; similar to LC 646 / 435.)

## 🧠 Intuition & Visualization
**Greedy insight:** Always pick the activity that ends the earliest among all activities compatible with the last selected one. This leaves maximum time for future activities.

**Dry run: activities sorted by finish time:**

| Activity | Start | Finish | Include? | Reason |
|----------|-------|--------|----------|--------|
| A1 | 1 | 2 | Yes | First |
| A2 | 3 | 4 | Yes | start(3) >= finish(2) |
| A3 | 0 | 6 | No | start(0) < finish(4) |
| A4 | 5 | 7 | Yes | start(5) >= finish(4) |
| A5 | 8 | 9 | Yes | start(8) >= finish(7) |

Selected: A1, A2, A4, A5 → **4 activities**.

## 🐌 Brute Force
Try all subsets of activities and check compatibility; pick largest valid set. **Time: O(2^n) / Space: O(n).**

## ⚡ Optimal
**Greedy — sort by finish time, scan once.**
- Sort activities by finish time ascending.
- Select first activity; update `lastFinish`.
- For each subsequent activity: if `start >= lastFinish`, select it and update `lastFinish`.
- Return count of selected activities.

**Time: O(n log n) for sort + O(n) / Space: O(1)**

## 🎤 How to Explain to the Interviewer
"Activity selection is the canonical greedy problem. The proof is by exchange argument: suppose we pick an activity that ends later than the earliest-ending compatible activity. We can always swap it for the earlier-ending one without losing any subsequent activities — in fact gaining opportunities. So sorting by finish time and greedily picking non-overlapping activities is optimal. Time O(n log n). Edge cases: all activities at the same time → pick 1; non-overlapping activities → pick all."

## 🔑 Pattern & Mnemonic
**Greedy: sort by end time, always pick earliest-finishing compatible activity.** Mnemonic: "End early, start fresh — finish the meeting that ends soonest."

## ⚠️ Pitfalls
- Sorting by start time instead of finish time — this does NOT give optimal solution.
- Condition: `start[i] >= lastFinish` (activities that start at the exact finish time ARE compatible).
- If problem asks for earliest-starting approach — that's wrong for maximization.
- If ties in finish time, break by start time (doesn't affect correctness but good practice).

## ✍️ Your turn
1. Create pairs of (start, finish) and sort by finish time.
2. Select first activity; `lastFinish = finish[0]`, `count = 1`.
3. Loop from index 1: if `start[i] >= lastFinish`, select it, update lastFinish, count++.
4. Return count (or the list of selected activities).
5. Dry-run [(1,4),(3,5),(0,6),(5,7),(3,9),(5,9),(6,10),(8,11),(8,12),(2,14),(12,16)] in your notebook.
