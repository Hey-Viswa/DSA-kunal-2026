# Flatten LL
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP061
> **Companies:** Adobe, Amazon, Google, Meta, Microsoft, Oracle, Qualcomm, Uber
> **LeetCode:** [flatten-a-multilevel-doubly-linked-list](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You are given a multilevel doubly linked list where each node may have a `child` pointer pointing to another doubly linked list. Flatten it so all nodes appear in a single-level doubly linked list. The child lists should be inserted after the node that owns the child pointer, before that node's original next.

## 🧠 Intuition & Visualization
When you encounter a node with a child, you need to "insert" the entire child sublist between the current node and its next. Think of it as splicing.

Example: `1 ↔ 2 ↔ 3` where node 2 has child `7 ↔ 8`:

| Step | Action |
|------|--------|
| At node 2, has child | Save `next = 3` |
| Link 2 → 7 (child head) | connect 2's next to child |
| Traverse child list to its tail (8) | find tail |
| Link 8 → 3 | connect child tail to saved next |
| Repair prev pointers | 7.prev = 2, 3.prev = 8 |

Result: `1 ↔ 2 ↔ 7 ↔ 8 ↔ 3`

## 🐌 Brute Force
DFS/recursion: recursively flatten each child list, then merge. Conceptually same complexity but uses recursion stack.  
**Time:** O(n) where n = total nodes · **Space:** O(depth) for recursion stack

## ⚡ Optimal
**Iterative with splice + find-tail**  
For each node while traversing:
1. If node has a child:
   - Save `next = node.next`.
   - Find the tail of the child list.
   - Splice: `node.next = child`, `child.prev = node`, `tail.next = next`, if `next != null` then `next.prev = tail`.
   - Set `node.child = null`.
2. Continue traversal (you'll naturally traverse the child list next).  
**Time:** O(n) · **Space:** O(1) (ignoring output)

## 🎤 How to Explain to the Interviewer
"We need to flatten a multilevel doubly linked list in-place. When we hit a node with a child, we splice the entire child sublist between the current node and its original next — so we link current to child head, then traverse to child tail, then link child tail to the saved next, updating prev pointers. Setting node.child to null cleans up. We continue iterating naturally through the now-flattened child list. Total time is O(n) since each node is visited once. Edge cases: node with both child and next, child being null, the last node having a child."

## 🔑 Pattern & Mnemonic
**Pattern:** Iterative splice — find tail of child, stitch it in  
**Mnemonic:** "When you see a child, adopt it immediately — splice, stitch, and continue."

## ⚠️ Pitfalls
- Must update `prev` pointers (it's a doubly linked list) — forgetting this breaks the structure.
- Save `node.next` before overwriting it.
- Don't forget to set `node.child = null` after splicing.
- Finding the tail of the child list requires an inner loop — O(depth × width) worst case if not careful, but total nodes still O(n).

## ✍️ Your turn
1. Traverse the list with a `curr` pointer.
2. When `curr.child != null`: save `nxt = curr.next`, find `tail` of child list.
3. Wire up: `curr.next = curr.child`, `curr.child.prev = curr`, `tail.next = nxt`, `if nxt != null: nxt.prev = tail`.
4. Set `curr.child = null`.
5. Continue: `curr = curr.next`. Dry-run the 3-node example with child at node 2 in your notebook.
