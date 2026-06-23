# Remove Cycle in LL
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP060
> **Companies:** Amazon, Apple, Meta
> **LeetCode:** [linked-list-cycle-ii](https://leetcode.com/problems/linked-list-cycle-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a linked list that may contain a cycle, find the node where the cycle begins and remove it (set that node's `next` to null). LeetCode 142 asks you to return the cycle start node; this variant asks you to remove the cycle.

## 🧠 Intuition & Visualization
Use Floyd's algorithm to detect the meeting point, then find the cycle start.

**Key math:** if slow and fast meet after the slow pointer has traveled distance `d`, then:
- Distance from head to cycle start = distance from meeting point to cycle start (within cycle).
- So reset one pointer to head; advance both one step at a time — they meet at the cycle start.

Walk through list `1→2→3→4→5→(back to 3)`:

| Phase | ptr1 | ptr2 | Note |
|-------|------|------|------|
| detect | head | head | run fast×2, slow×1 |
| meeting | — | — | meet at node 4 (example) |
| find start | reset ptr1 to head | stay at node 4 | advance both ×1 |
| — | node 2 | node 5 | — |
| — | node 3 | node 3 | **cycle start = node 3** |

To remove: track the node just before the cycle start, set its `next = null`.

## 🐌 Brute Force
HashSet: traverse nodes, storing each in the set. When a node's `next` is already in the set, set that node's `next = null`.  
**Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Floyd's detection + reset technique**  
1. Detect meeting point with slow/fast pointers.
2. Reset one pointer to head; keep other at meeting point.
3. Advance both by 1 until they meet — that node is the cycle start.
4. To remove: keep a `prev` pointer one step behind the second pointer; set `prev.next = null`.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"First I detect whether a cycle exists using Floyd's two-pointer technique. Once slow and fast meet, I use the mathematical property that the distance from the head to the cycle start equals the distance from the meeting point to the cycle start (measured within the cycle). So I reset one pointer to head and advance both one step at a time until they meet — that's the cycle start. Then I track one step behind to break the link. Overall O(n) time, O(1) space. Edge case: check that slow actually equals fast before the second phase."

## 🔑 Pattern & Mnemonic
**Pattern:** Floyd's detection + reset to find cycle entry  
**Mnemonic:** "Meet, reset one to head, walk together to the door of the cycle."

## ⚠️ Pitfalls
- Must first confirm a cycle exists before the reset phase.
- The `prev` pointer technique to remove: advance `prev` parallel to the second pointer, not just the second.
- If the cycle starts at the head itself, the reset logic still works but verify carefully.
- Don't set `slow.next = null` at the wrong node — you want the node *just before* the cycle start.

## ✍️ Your turn
1. Run Floyd's detection to find the meeting point.
2. If no cycle, return — nothing to remove.
3. Reset `ptr1 = head`, `ptr2 = meeting point`; also initialize `prev = null`.
4. Advance both one step at a time, tracking `prev = ptr2` each iteration.
5. When `ptr1 == ptr2`, set `prev.next = null` (or handle head-cycle edge case). Dry-run `1→2→3→4→(back to 2)` in your notebook.
