# Detect Cycle in LL
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP059
> **Companies:** Amazon, Apple, Google, Meta, Microsoft, Nvidia, Oracle, Paytm
> **LeetCode:** [linked-list-cycle](https://leetcode.com/problems/linked-list-cycle/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a singly linked list, determine if the list contains a cycle. A cycle exists if some node's next pointer points back to a previously visited node, causing traversal to loop forever.

## 🧠 Intuition & Visualization
**Floyd's Tortoise and Hare:** a slow pointer moves 1 step, a fast pointer moves 2 steps. If there's a cycle they will eventually meet inside it; if there's no cycle fast hits null.

Think of a circular running track: the faster runner always laps the slower one — they must meet.

| Step | slow | fast | Same node? |
|------|------|------|------------|
| 0 | 1 | 1 | — |
| 1 | 2 | 3 | no |
| 2 | 3 | 2 (via cycle) | no |
| 3 | 4 | 4 | **YES — cycle detected** |

(List: `1→2→3→4→2…` with cycle at node 2)

## 🐌 Brute Force
Use a HashSet. Traverse node by node; if the current node is already in the set, a cycle exists. If we reach null, no cycle.  
**Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Floyd's Cycle Detection (Tortoise and Hare)**  
- Initialize slow = fast = head.
- Loop: advance slow by 1, fast by 2.
- If fast or fast.next is null → no cycle, return false.
- If slow == fast → cycle detected, return true.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The problem is to detect a cycle in a linked list. The naive approach is storing visited nodes in a hash set — O(n) space. The optimal solution is Floyd's two-pointer algorithm: a slow pointer moves one step and a fast pointer moves two steps per iteration. If a cycle exists, the fast pointer must eventually catch up to the slow pointer inside the cycle — they will meet. If fast reaches null, there's no cycle. This is O(n) time and O(1) space. Edge cases: empty list, single node pointing to itself."

## 🔑 Pattern & Mnemonic
**Pattern:** Floyd's Cycle Detection  
**Mnemonic:** "Tortoise and Hare on a track — if there's a loop, the hare always laps the tortoise."

## ⚠️ Pitfalls
- Check `fast != null && fast.next != null` before advancing — null pointer exception otherwise.
- Starting both pointers at head: you need to move before the first equality check, or check after moving.
- Don't confuse this with finding the cycle start (that's the next problem).
- A single node with `next = null` has no cycle; a single node with `next = self` does.

## ✍️ Your turn
1. Initialize `slow = head`, `fast = head`.
2. Loop while `fast != null && fast.next != null`.
3. Advance `slow = slow.next`, `fast = fast.next.next`.
4. Check `if slow == fast` → return true.
5. After loop return false. Dry-run `3→2→0→-4→(back to 2)` in your notebook.
