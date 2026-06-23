# Meeting Rooms II
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q008
> **Companies:** Amazon, Google, Meta, Microsoft, Uber, Bloomberg, Salesforce
> **LeetCode:** [meeting-rooms-ii](https://leetcode.com/problems/meeting-rooms-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of meeting intervals `[start, end]`, find the minimum number of conference rooms required to schedule all meetings without conflicts. (LeetCode 253 — premium; classic interval problem.)

## 🧠 Intuition & Visualization
**Key insight:** The minimum number of rooms needed equals the maximum number of meetings overlapping at any single point in time.

**Two approaches:**
1. **Min-heap on end times** — greedily assign rooms.
2. **Sweep line / event sort** — count concurrent events.

**Dry run: intervals = [[0,30],[5,10],[15,20]] using sweep line:**

| Event | Time | Type | Active rooms |
|-------|------|------|--------------|
| 1 | 0 | Start | 1 |
| 2 | 5 | Start | 2 |
| 3 | 10 | End | 1 |
| 4 | 15 | Start | 2 |
| 5 | 20 | End | 1 |
| 6 | 30 | End | 0 |

Peak = **2 rooms**.

## 🐌 Brute Force
Try all room assignments — exponential. Not practical.

## ⚡ Optimal
**Method 1: Min-heap of end times.**
- Sort intervals by start time.
- Use a min-heap to track when each room becomes free (the earliest end time).
- For each meeting: if heap.min ≤ current start, reuse that room (pop and push new end); else add a new room (push).
- Return heap size.

**Time: O(n log n) / Space: O(n)**

**Method 2: Sweep line (split events).**
- Create two sorted arrays: starts and ends.
- Two pointers on starts and ends; when a start < end, need new room; when a start >= end, reuse.

**Time: O(n log n) / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"The minimum rooms needed equals the peak concurrent meetings. I sort intervals by start time and use a min-heap that stores the end times of ongoing meetings. For each meeting, I check if the earliest-ending room is free (heap top ≤ current start) — if so, reuse it by updating the end time; otherwise allocate a new room. At the end, heap size = rooms allocated. O(n log n) time due to sort and heap operations. Edge case: no meetings → 0 rooms; back-to-back meetings (end = next start) don't overlap."

## 🔑 Pattern & Mnemonic
**Min-heap of end times tracks available rooms.** Mnemonic: "Your earliest-ending meeting is your first free room — check it first."

## ⚠️ Pitfalls
- Back-to-back meetings: if meeting A ends at 10 and meeting B starts at 10, they do NOT conflict (B can use A's room). Use `<=` not `<`.
- Forgetting to sort by start time first.
- Sweep-line approach: ends must be processed before starts at same time point.
- The heap size at the end gives the answer (not the number of pops or total inserts).

## ✍️ Your turn
1. Sort intervals by start time.
2. Initialize a min-heap; push first meeting's end time.
3. For each remaining meeting: if heap.min <= meeting.start, poll (reuse room); push meeting.end.
4. Return heap.size().
5. Dry-run [[7,10],[2,4]] in your notebook — sorted order and heap trace.
