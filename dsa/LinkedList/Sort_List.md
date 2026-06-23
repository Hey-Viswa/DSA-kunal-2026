# Sort List
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** Q050
> **Companies:** Google
> **LeetCode:** [sort-list](https://leetcode.com/problems/sort-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a linked list, return the list sorted in ascending order. Sort it in O(n log n) time and O(1) space (bottom-up merge sort for constant space).

## 🧠 Intuition & Visualization
Merge sort on a linked list: find the middle using slow/fast pointers, split into two halves, recursively sort each, merge the sorted halves.

Example: `4 → 2 → 1 → 3`

| Step | Left half | Right half | Merged |
|------|-----------|-----------|--------|
| Split | 4 → 2 | 1 → 3 | — |
| Split left | 4 | 2 | — |
| Merge left | 4, 2 → | → | 2 → 4 |
| Split right | 1 | 3 | — |
| Merge right | 1, 3 → | → | 1 → 3 |
| Merge all | 2 → 4 | 1 → 3 | 1 → 2 → 3 → 4 |

## 🐌 Brute Force
Collect all values, sort the array (O(n log n)), then rewrite values into the list.
- **Time:** O(n log n)
- **Space:** O(n) — for the array

## ⚡ Optimal
Top-down merge sort: O(n log n) time, O(log n) space (call stack).
Bottom-up merge sort: O(n log n) time, O(1) space.

**Top-down (simpler to code):**
1. Find middle with slow/fast pointers.
2. Split: `mid.next = null`.
3. Recursively sort left and right halves.
4. Merge the two sorted halves.

**Merge two sorted lists:**
Dummy node technique — compare heads, always attach smaller, advance that pointer.

- **Time:** O(n log n)
- **Space:** O(log n) top-down / O(1) bottom-up

## 🎤 How to Explain to the Interviewer
"Sorting a linked list in O(n log n) is naturally done with merge sort since linked lists don't support random access (which rules out quick sort / heap sort efficiently). I find the midpoint with slow/fast pointers, split the list, recursively sort each half, then merge. Merging two sorted linked lists is classic — use a dummy head and always advance the pointer with the smaller value. Time is O(n log n), space is O(log n) for the recursion stack. For O(1) space, the bottom-up approach iterates in passes of increasing merge size (1, 2, 4, 8...) without recursion. Edge cases: empty list or single node → return as-is."

## 🔑 Pattern & Mnemonic
**Merge Sort on LL: find-middle → split → sort → merge**
Mnemonic: "Find mid with tortoise-hare, split, recurse, merge."

## ⚠️ Pitfalls
- Fast pointer starting at `head.next` vs `head` for finding middle — affects which half gets the extra node for odd-length lists. Be consistent.
- Not setting `mid.next = null` — the list isn't split, causing infinite recursion.
- Returning `head` (not `tail.next`) from merge — merge must return the new head of merged list.
- Forgetting to handle remaining nodes when one list is exhausted in the merge step.

## ✍️ Your turn
1. Write `findMid(head)` using slow/fast — return the node just before the second half.
2. In `sortList(head)`: base case null or single node. Find mid, split, recurse both halves, merge.
3. Write `merge(l1, l2)` with a dummy head, compare and link.
4. Dry-run `[4,2,1,3]` tracing all splits and merges.
5. Test edge: `[1]` → `[1]`, `[]` → `[]`, `[2,1]` → `[1,2]`.
