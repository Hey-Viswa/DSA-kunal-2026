# Find Duplicate
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP020
> **Companies:** Amazon, Deshaw, Flipkart, Paytm, Qualcomm
> **LeetCode:** [find-the-duplicate-number](https://leetcode.com/problems/find-the-duplicate-number/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of n+1 integers where each integer is in [1, n], there is exactly one repeated number. Find that duplicate without modifying the array and using only O(1) extra space. *(Note: The LeetCode ID maps to "Find the Duplicate Number" — LC 287, not "Find Duplicate Subtrees". This card covers LC 287.)*

## 🧠 Intuition & Visualization
**Floyd's Cycle Detection (tortoise and hare)**: Treat the array as a linked list where `nums[i]` is the next pointer from node i. Since one value appears twice, two indices point to the same node — creating a cycle. The cycle entry point is the duplicate.

Array: [1, 3, 4, 2, 2] (indices 0-4, values are next pointers)

| Step | slow | fast | notes |
|------|------|------|-------|
| start | 0 | 0 | — |
| 1 | 1 | 3 | slow=nums[0]=1; fast=nums[nums[0]]=nums[1]=3 |
| 2 | 3 | 4 | slow=nums[1]=3; fast=nums[nums[3]]=nums[2]=4 |
| 3 | 2 | 4 | slow=nums[3]=2; fast=nums[nums[4]]=nums[2]=4 |
| 4 | 4 | 4 | slow=nums[2]=4; fast=nums[nums[4]]=nums[2]=4; met! |

Now reset slow to 0, keep fast at meeting point (4), advance both by 1 until they meet:

| Step | slow | fast |
|------|------|------|
| 1 | 1 | 2 |
| 2 | 3 | 4 |
| 3 | 2 | 2 | ← meet at 2 = duplicate |

## 🐌 Brute Force
Sort the array and check adjacent elements; or use a HashSet to detect the first repeated element.
- **Time:** O(n log n) or O(n) · **Space:** O(1) or O(n)

## ⚡ Optimal
**Floyd's Cycle Detection**:
1. Phase 1: Find meeting point inside cycle (slow moves 1 step, fast moves 2 steps).
2. Phase 2: Reset slow to start (index 0). Advance both by 1 step until they meet — meeting point is the duplicate.
- **Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We need the duplicate with O(1) space and without modifying the array. The insight is to model this as a linked list where nums[i] points to the next node. Since one value appears twice, two nodes point to the same destination — forming a cycle. I apply Floyd's cycle detection: slow and fast pointers, phase 1 finds the cycle intersection, phase 2 finds the cycle entry which is the duplicate. Time O(n), space O(1). The constraint that all values are in [1,n] ensures no index out of bounds."

## 🔑 Pattern & Mnemonic
**Array-as-linked-list + Floyd's cycle** — duplicate creates a cycle entry point.
Mnemonic: **MEET** — Move pointers, Entry point = duplicate.

## ⚠️ Pitfalls
- Start both pointers at index `0` (not `nums[0]`); they each take their first step via `nums[slow]` / `nums[nums[fast]]`.
- Phase 2: reset slow to index 0, keep fast at the phase-1 meeting point, advance both one step at a time.
- This only works because values are in [1,n] — no zeros and no out-of-bounds access.
- If constraints allow sorting or modification, simpler O(n log n) or sign-marking solutions exist.

## ✍️ Your turn
1. Initialize `slow = 0`, `fast = 0` (start at index 0).
2. Phase 1: do `slow = nums[slow]; fast = nums[nums[fast]]` until `slow == fast`.
3. Phase 2: `slow = 0`. Do `slow = nums[slow]; fast = nums[fast]` until `slow == fast`.
4. Return `slow`.
5. Dry-run [3, 1, 3, 4, 2] in your notebook, tracing both phases step by step.
