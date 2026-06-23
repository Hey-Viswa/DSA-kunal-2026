# Linked List Cycle
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `LinkedList` · **ID:** Q032
> **Companies:** Microsoft
> **LeetCode:** [linked-list-cycle](https://leetcode.com/problems/linked-list-cycle/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a linked list, determine if it contains a cycle. Return `true` if there is a cycle, `false` otherwise. A cycle exists if some node's `next` pointer points back to a previous node.

## 🧠 Intuition & Visualization
Use Floyd's cycle detection (tortoise and hare): a slow pointer moves 1 step, a fast pointer moves 2 steps. If there's a cycle, they will eventually meet inside the cycle.

Example list: `1 → 2 → 3 → 4 → 2` (cycle at node 2)

| Step | slow | fast |
|------|------|------|
| 0 | 1 | 1 |
| 1 | 2 | 3 |
| 2 | 3 | 2 |
| 3 | 4 | 4 |
| 4 | 2 | 2 → Meet! |

Fast caught slow inside the cycle → cycle detected.

## 🐌 Brute Force
Use a HashSet: traverse the list, and for each node, check if it was already visited. If yes → cycle.
- **Time:** O(n)
- **Space:** O(n) — stores visited nodes

## ⚡ Optimal
Floyd's slow and fast pointer algorithm.
- **Time:** O(n)
- **Space:** O(1)

Steps:
1. Initialize `slow = head`, `fast = head`.
2. While `fast != null` and `fast.next != null`: move `slow` one step, `fast` two steps.
3. If `slow == fast` → return true.
4. If loop exits → return false.

## 🎤 How to Explain to the Interviewer
"We need to detect if a linked list has a cycle. A simple approach uses a HashSet to track visited nodes — O(n) time and space. The optimal insight is Floyd's algorithm: if you have a slow pointer moving 1 step and a fast pointer moving 2 steps, and there's a cycle, the fast pointer will eventually lap the slow pointer and they'll meet. If no cycle, the fast pointer reaches null. This is O(n) time and O(1) space. Edge cases: empty list and single node with no self-loop both return false."

## 🔑 Pattern & Mnemonic
**Floyd's Tortoise and Hare — cycle detection**
Mnemonic: "If the hare laps the tortoise, there's a cycle."

## ⚠️ Pitfalls
- Checking `fast == null` before `fast.next == null` — both must be checked to avoid NullPointerException.
- Starting both from `head` vs from `head.next` — starting from the same node is safe since the meeting condition is checked after movement.
- Null/empty list: must handle `head == null` or `head.next == null` returning false.

## ✍️ Your turn
1. Handle null head → return false.
2. Initialize `slow = head`, `fast = head`.
3. Loop: while `fast != null && fast.next != null`, advance both, check if they meet.
4. Return false if loop exits normally.
5. Dry-run a list with cycle `[3→2→0→-4→back to 2]` in your notebook tracing each step.
