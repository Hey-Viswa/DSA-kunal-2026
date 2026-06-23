# Partition List
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `LinkedList` · **ID:** Q019
> **Companies:** Amazon
> **LeetCode:** [partition-list](https://leetcode.com/problems/partition-list/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given the head of a linked list and a value `x`, partition the list so that all nodes with values **less than** `x` come before nodes with values **greater than or equal to** `x`. The **relative order** within each partition must be preserved.

## 🧠 Intuition & Visualization
Build two separate lists in one pass: one for nodes `< x` and one for nodes `>= x`. Then connect the tail of the first list to the head of the second. Use dummy heads for both to avoid null-checking.

**Example:** `head: 1→4→3→2→5→2`, `x=3`

| Node | Value | Partition |
|------|-------|-----------|
| 1    | 1     | less (< 3)|
| 4    | 4     | greater (≥ 3)|
| 3    | 3     | greater (≥ 3)|
| 2    | 2     | less (< 3)|
| 5    | 5     | greater (≥ 3)|
| 2    | 2     | less (< 3)|

Less list: `1→2→2`, Greater list: `4→3→5`  
Connect: `1→2→2→4→3→5`

## 🐌 Brute Force
Collect all values, sort with custom comparator (stable sort on partition), rebuild list.
- **Time:** O(n log n)  
- **Space:** O(n)

## ⚡ Optimal
**Two-list partition (O(n)):**
1. Create dummy heads `lessHead` and `greaterHead`
2. Use pointers `less = lessHead`, `greater = greaterHead`
3. Traverse original list: if `node.val < x`, append to less list; else append to greater list
4. `less.next = greaterHead.next` (connect partitions)
5. `greater.next = null` (terminate the list)
6. Return `lessHead.next`

- **Time:** O(n)  
- **Space:** O(1) — only pointer manipulation

## 🎤 How to Explain to the Interviewer
"We partition a linked list around x, preserving relative order. Instead of sorting, I use two dummy-headed sub-lists: one collects nodes less than x, the other collects nodes greater-than-or-equal. One pass through the original list appends each node to the correct partition. Then I connect the less-list tail to the greater-list head and terminate. This is O(n) time and O(1) space since we're just re-linking nodes. Key edge cases: all nodes less than x (greater list stays empty), all nodes >= x (less list stays empty), and remember to null-terminate the greater list to avoid cycles."

## 🔑 Pattern & Mnemonic
**Split-then-merge** — partition linked list into two sub-lists, then concatenate.

Mnemonic: *"Two dummy heads, one pass, then chain them."*

## ⚠️ Pitfalls
- Not null-terminating `greater.next = null` — the original `next` pointers can create a cycle
- Using `< x` vs `<= x`: nodes equal to x go to the greater partition (problem says "less than x" vs "greater than or equal")
- Forgetting to use dummy heads → null pointer exception on first node attachment
- Losing the original `next` pointer before reassigning it (in-place modification risk)

## ✍️ Your turn
1. Create `ListNode lessD = new ListNode(0), greaterD = new ListNode(0)`
2. Pointers `less = lessD, greater = greaterD, curr = head`
3. While curr != null: check curr.val < x → append to less, else append to greater; advance curr
4. `less.next = greaterD.next; greater.next = null`
5. Return `lessD.next`
6. Dry-run `[1,4,3,2,5,2]` x=3 in your notebook — trace both lists being built simultaneously
