# Implement a Phone Directory
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Design` · **ID:** AP130
> **Companies:** Amazon, Apple, Google, Meta, Nvidia, Samsung, Uber
> **LeetCode:** [implement-a-phone-directory](https://leetcode.com/problems/design-phone-directory/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a phone directory that manages `maxNumbers` slots (0 to maxNumbers-1). Support: `get()` — provide an available number or return -1 if none; `check(number)` — check if a number is available; `release(number)` — recycle a number back to available. (LeetCode 379: Design Phone Directory.)

## 🧠 Intuition & Visualization
Use a Queue (or Set) to track available numbers and a Set/boolean array to track which are in use.

Think of a ticket counter: a queue holds ticket numbers to hand out. When someone returns a ticket, it goes back in the queue. Checking if a ticket is free just looks up the "in-use" set.

**Example with maxNumbers = 3:**

| Operation | Available Queue | InUse Set | Result |
|-----------|----------------|-----------|--------|
| get() | [1, 2] | {0} | returns 0 |
| get() | [2] | {0, 1} | returns 1 |
| check(2) | [2] | {0, 1} | true (2 is free) |
| get() | [] | {0, 1, 2} | returns 2 |
| get() | [] | {0, 1, 2} | returns -1 (none) |
| release(1) | [1] | {0, 2} | — |
| check(1) | [1] | {0, 2} | true |
| get() | [] | {0, 1, 2} | returns 1 |

## 🐌 Brute Force
Scan through all maxNumbers slots each time get() is called, find first free one. **Time: O(n) per get() / Space: O(n) for in-use tracking.**

## ⚡ Optimal
**Queue + HashSet.**
- Initialize a Queue with all numbers 0 to maxNumbers-1.
- `get()`: if queue empty return -1; else poll from queue, add to `inUse` set, return the number.
- `check(number)`: return `!inUse.contains(number)`.
- `release(number)`: if number in `inUse`, remove from `inUse` and add back to queue.

**Time: O(1) per operation / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"I need O(1) get, check, and release operations. I use a Queue pre-loaded with all available numbers 0 to n-1, and a HashSet to track numbers currently in use. get() polls from the queue — O(1) amortized — and marks the number in-use. check(num) just looks up the inUse set — O(1). release(num) removes from inUse and adds back to the queue — O(1). The queue ensures we always have a ready pool of free numbers. This gives O(1) for all three operations and O(n) space."

## 🔑 Pattern & Mnemonic
**Pattern:** Free-pool queue + in-use set for constant-time slot allocation.
**Mnemonic:** "Queue = free tickets, Set = claimed tickets — swap between them."

## ⚠️ Pitfalls
- `release()` must check that the number is actually in use before releasing (avoid double-releasing).
- Don't release a number that was never allocated (validate range: 0 to maxNumbers-1).
- Queue poll vs peek — poll removes and returns, peek just looks.
- If using a boolean array instead of HashSet, `check()` is O(1) directly.

## ✍️ Your turn
1. Constructor: initialize queue with 0..maxNumbers-1, initialize empty inUse HashSet.
2. `get()`: poll queue, add to inUse, return (or -1 if empty).
3. `check(number)`: return `!inUse.contains(number)`.
4. `release(number)`: if inUse contains number, remove and offer back to queue.
5. Dry-run on maxNumbers=3 with the sequence: get, get, get, check(2), release(1), get in your notebook.
