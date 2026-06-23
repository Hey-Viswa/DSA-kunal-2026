# Reverse Nodes in K Groups
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP067
> **Companies:** Adobe, Amazon, Apple, Deshaw, Google, Meta, Microsoft, Tcs, Uber, Zepto
> **LeetCode:** [reverse-nodes-in-k-group](https://leetcode.com/problems/reverse-nodes-in-k-group/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a linked list and an integer `k`, reverse every k consecutive nodes of the list. If the remaining nodes at the end are fewer than k, leave them as-is. Return the new head.

## 🧠 Intuition & Visualization
Process the list in chunks of k. For each chunk: check if at least k nodes remain, then reverse those k nodes in-place, link the reversed chunk to the previously processed chunk, and move to the next chunk.

Example: `1 → 2 → 3 → 4 → 5`, k=3

| Chunk | Before | After reversal |
|-------|--------|----------------|
| 1 | `1→2→3` | `3→2→1` |
| 2 | `4→5` | `4→5` (only 2 < k, leave as-is) |

Result: `3 → 2 → 1 → 4 → 5`

Use a dummy node. After reversing each group, the original group head becomes the tail of that reversed group — link it to the next group.

## 🐌 Brute Force
Collect node values in an array, reverse every group of k in the array, rewrite node values. No pointer manipulation.  
**Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Iterative group reversal with dummy node**  
1. Use `dummy.next = head`; `groupPrev = dummy`.
2. Check if k nodes exist ahead (count k nodes); if not, stop.
3. Reverse k nodes starting from `groupPrev.next`.
4. Link `groupPrev.next` to reversed group head; update `groupPrev` to the original group head (now tail).
5. Repeat from step 2.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We reverse every k-node group of the linked list. I use a dummy node and a `groupPrev` pointer to track where each group connects. For each group, I first verify k nodes exist — if not, we stop and leave the remainder unchanged. I reverse the k nodes in-place and reattach by updating `groupPrev.next` to the new group head, then advance `groupPrev` to the original group head (which is now the group's tail). O(n) time, O(1) space. Edge case: if n is not divisible by k, the last partial group stays unreversed."

## 🔑 Pattern & Mnemonic
**Pattern:** Dummy node + group-by-group reversal  
**Mnemonic:** "Dummy at the gate; count k, flip, reconnect, advance gate — repeat."

## ⚠️ Pitfalls
- Check k nodes exist before reversing — don't reverse a partial group.
- After reversal, `groupPrev.next` (the old group tail) must point to the head of the next group, not null.
- Track the `kth` node (end of current group) before reversing — you need to link `kth.next` correctly.
- Recursive solution is elegant but uses O(n/k) stack space.

## ✍️ Your turn
1. Create `dummy.next = head`; `groupPrev = dummy`.
2. Helper: `getKth(node, k)` — return the kth node from `node`, or null if fewer than k nodes remain.
3. Loop: `kth = getKth(groupPrev.next, k)`; if null, break.
4. Save `groupNext = kth.next`, then reverse from `groupPrev.next` to `kth`.
5. Reconnect: `groupPrev.next = kth` (new head of reversed group), original head's next = `groupNext`. Advance `groupPrev`. Dry-run `1→2→3→4→5` with k=2 in your notebook.
