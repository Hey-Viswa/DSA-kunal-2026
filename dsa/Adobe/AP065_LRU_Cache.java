import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP065
 * Question: LRU Cache
 * Companies: Amazon, Microsoft, Google, Meta, Adobe, Oracle, Nvidia, Infosys,
 * MorganStanley, Siemens
 *
 * 🧠 THE VISUALIZATION (The "VIP Lounge" Bouncer, capacity = 2):
 *
 * Cache drawn as [MRU ... LRU]. Every time a key is touched it jumps to the
 * FRONT (Most Recently Used). When the lounge is full, the person at the BACK
 * (Least Recently Used) gets thrown out.
 *
 * Op         | Cache (MRU..LRU) | Map keys | Returns
 * ----------------------------------------------------------
 * put(1,1)   | [1]              | {1}      | -
 * put(2,2)   | [2, 1]           | {1,2}    | -
 * get(1)     | [1, 2]           | {1,2}    | 1   (1 jumps to front)
 * put(3,3)   | [3, 1]           | {1,3}    | -   (2 was LRU -> evicted)
 * get(2)     | [3, 1]           | {1,3}    | -1  (gone)
 * put(4,4)   | [4, 3]           | {3,4}    | -   (1 was LRU -> evicted)
 * get(1)     | [4, 3]           | {3,4}    | -1
 * get(3)     | [3, 4]           | {3,4}    | 3
 * get(4)     | [4, 3]           | {3,4}    | 4
 * ----------------------------------------------------------
 *
 * 🔱 THE PROTOCOL:
 * get(key)  : miss -> -1 ; hit -> move node to FRONT (MRU), return value.
 * put(key,v): exists -> update + move to front ;
 *             new    -> if full, evict LRU (back), then insert at front.
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute : HashMap + ArrayList order) : get/put O(capacity)
 *  - APPROACH 2 (Optimal: HashMap + Doubly Linked List) : get/put O(1)
 */
public class AP065_LRU_Cache {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (HashMap for values + ArrayList for recency)
     * ---------------------------------------------------------------------
     * `order` keeps keys in usage order: index 0 = LRU, last = MRU.
     * Every get/put does a linear order.remove(key) to re-position the key,
     * so each operation costs O(capacity). Dead simple to reason about, but
     * too slow for a real high-throughput cache.
     * ===================================================================== */
    static class LRUCacheBrute {
        private final int capacity;
        private final Map<Integer, Integer> values = new HashMap<>();
        private final List<Integer> order = new ArrayList<>(); // [LRU ... MRU]

        LRUCacheBrute(int capacity) {
            this.capacity = capacity;
        }

        int get(int key) {
            if (!values.containsKey(key)) return -1;
            order.remove(Integer.valueOf(key)); // O(n) pull the key out
            order.add(key);                      // push it to the MRU end
            return values.get(key);
        }

        void put(int key, int value) {
            if (capacity <= 0) return;
            if (values.containsKey(key)) {
                order.remove(Integer.valueOf(key));   // will be re-added as MRU
            } else if (values.size() == capacity) {
                int lru = order.remove(0);            // evict front = LRU
                values.remove(lru);
            }
            values.put(key, value);
            order.add(key);                            // freshest -> MRU end
        }
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (HashMap + Doubly Linked List) -> O(1) get/put
     * ---------------------------------------------------------------------
     * map : key -> Node.  A doubly linked list keeps usage order between two
     * dummy sentinels:  head <-> ... <-> tail.
     *   front (head.next) = MRU      back (tail.prev) = LRU
     * remove() / insert() are pure pointer swaps, so both are O(1).
     * ===================================================================== */
    static class LRUCacheOptimal {
        private class Node {
            Node prev, next;
            int key, value;

            Node(int key, int value) {
                this.key = key;
                this.value = value;
            }
        }

        private final Node head = new Node(0, 0);
        private final Node tail = new Node(0, 0);
        private final Map<Integer, Node> map = new HashMap<>();
        private final int capacity;

        LRUCacheOptimal(int capacity) {
            this.capacity = capacity;
            head.next = tail;   // empty list:  head <-> tail
            tail.prev = head;
        }

        int get(int key) {
            if (!map.containsKey(key)) return -1;
            Node node = map.get(key);
            remove(node);   // detach from its current spot
            insert(node);   // re-attach at the front (MRU)
            return node.value;
        }

        void put(int key, int value) {
            if (capacity <= 0) return;
            if (map.containsKey(key)) {
                remove(map.get(key));      // drop the stale node first
            } else if (map.size() == capacity) {
                remove(tail.prev);         // cache full -> evict the LRU
            }
            insert(new Node(key, value));  // freshest -> front
        }

        // Unlink a node from BOTH the list and the map.
        private void remove(Node node) {
            map.remove(node.key);          // FIX: remove by key, not by Node object
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        // Insert a node right after head (the MRU slot) + register in map.
        private void insert(Node node) {
            map.put(node.key, node);
            Node first = head.next;
            head.next = node;
            node.prev = head;
            node.next = first;
            first.prev = node;
        }
    }

    public static void main(String[] args) {
        System.out.println(">> AP065: LRU Cache (capacity = 2) — Brute vs Optimal\n");

        System.out.println("[Approach 1: Brute Force]");
        LRUCacheBrute b = new LRUCacheBrute(2);
        b.put(1, 1);
        b.put(2, 2);
        System.out.println("get(1) = " + b.get(1)); // 1
        b.put(3, 3);                                 // evicts key 2
        System.out.println("get(2) = " + b.get(2)); // -1
        b.put(4, 4);                                 // evicts key 1
        System.out.println("get(1) = " + b.get(1)); // -1
        System.out.println("get(3) = " + b.get(3)); // 3
        System.out.println("get(4) = " + b.get(4)); // 4

        System.out.println("\n[Approach 2: Optimal]");
        LRUCacheOptimal o = new LRUCacheOptimal(2);
        o.put(1, 1);
        o.put(2, 2);
        System.out.println("get(1) = " + o.get(1)); // 1
        o.put(3, 3);                                 // evicts key 2
        System.out.println("get(2) = " + o.get(2)); // -1
        o.put(4, 4);                                 // evicts key 1
        System.out.println("get(1) = " + o.get(1)); // -1
        System.out.println("get(3) = " + o.get(3)); // 3
        System.out.println("get(4) = " + o.get(4)); // 4
    }
}
