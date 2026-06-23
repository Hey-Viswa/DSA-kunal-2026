# LRU Cache Hard Foundational
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `Design` · **ID:** Q015
> **Companies:** Amazon
> **LeetCode:** [lru-cache](https://leetcode.com/problems/lru-cache/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a data structure that follows the **Least Recently Used (LRU)** cache eviction policy with capacity `cap`. Implement `get(key)` — return value or -1 if not found (marks as recently used) — and `put(key, value)` — insert/update key; if over capacity, evict the **least recently used** key. Both operations must run in **O(1)**.

## 🧠 Intuition & Visualization
O(1) lookup → **HashMap**. O(1) insertion/deletion at both ends + ordering → **Doubly Linked List**. Combine them: HashMap maps key → DLL node; DLL maintains access order (MRU at head, LRU at tail).

```
HashMap: {1→NodeA, 2→NodeB, 3→NodeC}
DLL (most recent → least recent):
[HEAD] ↔ [NodeC: key=3] ↔ [NodeB: key=2] ↔ [NodeA: key=1] ↔ [TAIL]
```

**Operations:**

| Operation | Action |
|-----------|--------|
| `get(2)`  | Find NodeB in map, move it to head (most recent), return value |
| `put(4,v)` | Create NodeD, add to head; if over capacity, remove TAIL.prev (LRU = NodeA), remove from map |

After `get(2)`: `[HEAD] ↔ [2] ↔ [3] ↔ [1] ↔ [TAIL]`

## 🐌 Brute Force
Use an ArrayList to track insertion order + HashMap. On access, move element to front. Evict last element.
- **Time:** O(n) for move-to-front operation  
- **Space:** O(capacity)

## ⚡ Optimal
**HashMap + Doubly Linked List:**
1. Use dummy `head` and `tail` nodes to avoid null checks
2. `get(key)`: find node in map, remove from current DLL position, insert after head, return value
3. `put(key, val)`: if key exists, update and move to head; else create new node, add to head, add to map; if size > capacity, remove `tail.prev` from DLL and map

- **Time:** O(1) for both get and put  
- **Space:** O(capacity)

Java hint: `LinkedHashMap` with `accessOrder=true` gives this behavior in 3 lines but understand the internals.

## 🎤 How to Explain to the Interviewer
"LRU cache needs O(1) get and put. HashMap gives O(1) lookup but has no ordering. A doubly linked list gives O(1) insertion and removal if you have the node reference. Combining them: the HashMap stores key→DLL node pointers, the DLL maintains access order with MRU at head and LRU at tail. On get, I find the node via map and move it to head. On put, I add to head; if over capacity I remove tail.prev and its map entry. I use sentinel head and tail nodes to avoid edge-case null checks. Both operations are O(1) and space is O(capacity). Edge case: accessing a key that's about to be evicted should save it — handled since get updates ordering."

## 🔑 Pattern & Mnemonic
**HashMap + DLL = O(1) ordered cache** — the two-structure combo that powers LRU.

Mnemonic: *"Map for lookup, list for order. Head = hot, tail = cold."*

## ⚠️ Pitfalls
- Using a singly linked list (can't remove a node in O(1) without predecessor reference)
- Not removing the old entry from the map when evicting
- Not handling the `put` when key already exists (update value + move to head, don't add duplicate)
- Forgetting to update `size` counter on eviction
- Off-by-one: capacity 1 means evict immediately on second put

## ✍️ Your turn
1. Create a `Node` class with `key, val, prev, next`
2. Initialize dummy `head` and `tail`, link them together
3. Write helpers: `addToHead(node)` and `removeNode(node)`
4. Implement `get`: map lookup, removeNode + addToHead, return val (or -1)
5. Implement `put`: if exists update+move to head; else create+addToHead+map.put; if size > cap, remove tail.prev + map.remove
6. Dry-run capacity=2: put(1,1), put(2,2), get(1), put(3,3) — trace which node gets evicted
