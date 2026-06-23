# AP065 — LRU Cache

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** Design
> **Companies:** Adobe, Amazon, Google, Infosys, Meta, Microsoft, MorganStanley, Nvidia, Oracle, Siemens
> **LeetCode:** [lru-cache](https://leetcode.com/problems/lru-cache/)
> **Status:** ✅ DONE · **Last solved:** 23/06/2026 · **Revision 1:** PENDING

Design a cache that holds at most `capacity` items. On `get`/`put` the touched key
becomes **Most Recently Used (MRU)**; when the cache overflows, the **Least Recently
Used (LRU)** key is evicted. Both ops must be fast.

---

## 🧠 Visualization

Cache drawn as `[MRU … LRU]`. Touch a key → it jumps to the **front**. Full lounge →
the person at the **back** (LRU) is thrown out.

| Op         | Cache (MRU..LRU) | Map keys | Returns | Note                  |
|------------|------------------|----------|---------|-----------------------|
| `put(1,1)` | `[1]`            | `{1}`    | –       |                       |
| `put(2,2)` | `[2, 1]`         | `{1,2}`  | –       |                       |
| `get(1)`   | `[1, 2]`         | `{1,2}`  | **1**   | 1 jumps to front      |
| `put(3,3)` | `[3, 1]`         | `{1,3}`  | –       | 2 was LRU → evicted   |
| `get(2)`   | `[3, 1]`         | `{1,3}`  | **-1**  | gone                  |
| `put(4,4)` | `[4, 3]`         | `{3,4}`  | –       | 1 was LRU → evicted   |
| `get(1)`   | `[4, 3]`         | `{3,4}`  | **-1**  |                       |
| `get(3)`   | `[3, 4]`         | `{3,4}`  | **3**   |                       |
| `get(4)`   | `[4, 3]`         | `{3,4}`  | **4**   |                       |

**Protocol**
- `get(key)` → miss returns `-1`; hit moves node to **front (MRU)** and returns value.
- `put(key,v)` → exists: update + move to front; new: if full evict **LRU (back)**, then insert at front.

---

## 🐌 Brute Force

Keep values in a `HashMap` and recency order in an `ArrayList` (`index 0 = LRU`,
`last = MRU`). Every op does a linear `order.remove(key)` to re-position it.

- **Time:** `O(capacity)` per `get`/`put` (linear scan to move/evict)
- **Space:** `O(capacity)`

```java
static class LRUCacheBrute {
    private final int capacity;
    private final Map<Integer, Integer> values = new HashMap<>();
    private final List<Integer> order = new ArrayList<>(); // [LRU ... MRU]

    LRUCacheBrute(int capacity) { this.capacity = capacity; }

    int get(int key) {
        if (!values.containsKey(key)) return -1;
        order.remove(Integer.valueOf(key)); // O(n) pull out
        order.add(key);                      // push to MRU end
        return values.get(key);
    }

    void put(int key, int value) {
        if (capacity <= 0) return;
        if (values.containsKey(key)) {
            order.remove(Integer.valueOf(key));
        } else if (values.size() == capacity) {
            int lru = order.remove(0);       // evict front = LRU
            values.remove(lru);
        }
        values.put(key, value);
        order.add(key);                      // freshest -> MRU end
    }
}
```

---

## ⚡ Optimal

`map: key -> Node`. A doubly linked list keeps usage order between two dummy
sentinels `head <-> ... <-> tail`. `front (head.next) = MRU`, `back (tail.prev) = LRU`.
`remove()`/`insert()` are pure pointer swaps → **O(1)**.

- **Time:** `O(1)` per `get`/`put`
- **Space:** `O(capacity)`

```java
static class LRUCacheOptimal {
    private class Node { Node prev, next; int key, value;
        Node(int key, int value) { this.key = key; this.value = value; } }

    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);
    private final Map<Integer, Node> map = new HashMap<>();
    private final int capacity;

    LRUCacheOptimal(int capacity) {
        this.capacity = capacity;
        head.next = tail; tail.prev = head;   // empty list
    }

    int get(int key) {
        if (!map.containsKey(key)) return -1;
        Node node = map.get(key);
        remove(node); insert(node);           // bump to front (MRU)
        return node.value;
    }

    void put(int key, int value) {
        if (capacity <= 0) return;
        if (map.containsKey(key))        remove(map.get(key)); // drop stale
        else if (map.size() == capacity) remove(tail.prev);    // evict LRU
        insert(new Node(key, value));         // freshest -> front
    }

    private void remove(Node node) {
        map.remove(node.key);                 // remove by KEY, not by Node object
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insert(Node node) {
        map.put(node.key, node);
        Node first = head.next;
        head.next = node; node.prev = head;
        node.next = first; first.prev = node;
    }
}
```

---

## 🎤 How to Explain to the Interviewer

"The problem asks me to design a cache of fixed capacity where every `get` and `put` marks the touched key as most recently used, and when we're full the least recently used key gets evicted — all in O(1).

A naive approach is a HashMap plus an ArrayList to track recency order. That works correctly, but moving a key to the MRU position requires a linear scan, giving O(n) per operation — too slow.

The key insight is: if I pair a HashMap with a **doubly linked list**, I can locate any node in O(1) via the map and re-link it to the front in O(1) with just pointer swaps. Two dummy sentinel nodes — `head` for MRU and `tail` for LRU — eliminate all null checks.

So on `get`: if the key is in the map I detach the node from its current position and re-insert it right after `head`. On `put`: if the key already exists I remove the stale node; if we're at capacity I evict `tail.prev` (the LRU); then I insert a fresh node at the front.

Both operations are O(1) time and O(capacity) space. Edge cases: capacity zero should be a no-op on put; evicting `tail.prev` must also remove its entry from the map — the subtle bug is calling `map.remove(node)` instead of `map.remove(node.key)`, which silently does nothing since the map is keyed by Integer."

---

## 🔑 Pattern & Mnemonic

**Pattern:** HashMap + Doubly Linked List → O(1) ordered eviction.

**Mnemonic:** "**Map to find, List to order.**" The map gives instant lookup; the DLL gives instant re-ordering. Two dummy sentinels (`head = MRU`, `tail = LRU`) keep edge-case code away.

---

## ⚠️ Pitfalls

1. **Constructor named `LRUCache`** inside class `AP065_LRU_Cache` → won't compile. A
   constructor must match its class name.
2. **`map.remove(node)`** removed by the *Node object* instead of the key. The map is
   keyed by `Integer`, so this silently removed nothing → stale entries + wrong evictions.
   Fix: `map.remove(node.key)`.
3. **No `capacity <= 0` guard** → a zero-capacity cache would try to insert.

---

## 🗒️ Notes

- Java shortcut for interviews: `LinkedHashMap` with `accessOrder=true` + `removeEldestEntry`
  gives an LRU in ~10 lines, but hand-rolling the DLL is what interviewers want to see.
- Follow-up: `Q015_LRU_Cache_Hard_Foundational` is the same idea, build it from scratch again.
