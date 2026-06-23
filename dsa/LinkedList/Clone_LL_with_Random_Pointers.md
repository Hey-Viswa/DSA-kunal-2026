# Clone LL with Random Pointers
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** AP062
> **Companies:** Amazon, Flipkart, Google, Intel, Meta, Microsoft, Nvidia, Oracle, Uber, Walmartlabs
> **LeetCode:** [copy-list-with-random-pointer](https://leetcode.com/problems/copy-list-with-random-pointer/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Each node in a linked list has a `val`, a `next` pointer, and a `random` pointer that can point to any node in the list or null. Create a deep copy (clone) of the list — new nodes, same structure including random pointers.

## 🧠 Intuition & Visualization
**Interleaving trick:** weave cloned nodes in between original nodes, set randoms, then separate.

Original: `A → B → C`  
After step 1 (interleave): `A → A' → B → B' → C → C' → null`

| Node | random |
|------|--------|
| A | C |
| B | A |
| C | null |

Step 2 — set clone randoms:  
`A'.random = A.random.next = C.next = C'` ✓  
`B'.random = B.random.next = A.next = A'` ✓

Step 3 — separate lists by relinking next pointers.

## 🐌 Brute Force
Two passes with a HashMap: first pass create all clone nodes (store `original → clone` mapping). Second pass set `clone.next = map[orig.next]` and `clone.random = map[orig.random]`.  
**Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Interleaving (no extra space)**  
1. Pass 1: for each node A, create clone A' and insert it right after A.
2. Pass 2: for each original node A, set `A'.random = A.random != null ? A.random.next : null`.
3. Pass 3: separate the two interleaved lists by restoring original's next and setting clone's next correctly.  
**Time:** O(n) · **Space:** O(1) (excluding output)

## 🎤 How to Explain to the Interviewer
"We need to deep-copy a linked list where each node also has a random pointer. The hashmap approach uses O(n) space to map originals to clones. The optimal trick interleaves clones directly into the original list: after each original node A we insert its clone A'. This lets us set A'.random to A.random.next in a second pass — because A.random.next is exactly the clone of A.random. Finally a third pass separates the two chains. This is O(n) time and O(1) extra space. Edge case: random pointer can be null."

## 🔑 Pattern & Mnemonic
**Pattern:** Interleave → set randoms → separate  
**Mnemonic:** "Weave clones in, copy randoms via .next shortcut, then untangle."

## ⚠️ Pitfalls
- During separation (pass 3), must restore original's `next` pointer — otherwise you corrupt the original list.
- `random` can be null — always null-check before dereferencing `.next`.
- Pass 3 must handle the last clone node's `next = null` explicitly.
- Don't accidentally skip a node while relinking during pass 3 by storing `next` before overwriting.

## ✍️ Your turn
1. Pass 1: traverse, create clone after each node: `curr.next = new Node(curr.val); curr.next.next = savedNext`.
2. Pass 2: for each original, `curr.next.random = curr.random != null ? curr.random.next : null`.
3. Pass 3: extract clones while restoring originals — use two pointers.
4. Return the head of the clone list.
5. Dry-run `A(random→C) → B(random→A) → C(random→null)` through all 3 passes in your notebook.
