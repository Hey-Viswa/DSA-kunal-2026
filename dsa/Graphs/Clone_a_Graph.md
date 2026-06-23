# Clone a Graph
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** AP152
> **Companies:** Flipkart, Meta, Microsoft, Pinterest, Samsung, Uber
> **LeetCode:** [clone-graph](https://leetcode.com/problems/clone-graph/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a reference to a node in a **connected undirected graph**, return a **deep copy (clone)** of the graph. Each node has a `val` and a list of `neighbors`. Node values are unique integers 1 to n.

## 🧠 Intuition & Visualization
Do a BFS/DFS traversal. The key challenge is handling the same node being referenced as a neighbor from multiple nodes — you must not create duplicate clones. Use a **HashMap<original, clone>** as a visited map and a memo for already-cloned nodes.

**Example:** Graph: `1 -- 2 -- 3 -- 4 -- 1` (cycle)

| Step | Action | Map state |
|------|--------|-----------|
| Visit 1 | Create clone(1), enqueue neighbors [2,4] | {1→c1} |
| Visit 2 | Create clone(2), add c2 to c1.neighbors, enqueue [1,3] | {1→c1, 2→c2} |
| Visit 1 again | Already in map → use c1, add to c2.neighbors | no new clone |
| Visit 3 | Create clone(3)... | {1,2,3} |
| Visit 4 | Create clone(4)... | {1,2,3,4} |

## 🐌 Brute Force
Same as optimal — there is no simpler approach since you must traverse the entire graph.

## ⚡ Optimal
**BFS with HashMap:**
1. Create a `HashMap<Node, Node>` mapping original → clone.
2. Clone the starting node; add to map and BFS queue.
3. For each dequeued node, iterate its neighbors:
   - If neighbor not in map: create clone, add to map and queue.
   - Add the neighbor's clone to current clone's neighbors list.
4. Return map.get(given_node).

- **Time:** O(V + E) — visit each node and edge once
- **Space:** O(V) for the hashmap and queue

## 🎤 How to Explain to the Interviewer
"I use BFS combined with a HashMap that maps each original node to its clone. When I first encounter a node, I create its clone and store the mapping. For each node, I iterate through its neighbors — if a neighbor is already cloned, I use the existing clone; otherwise I create a new clone and enqueue it. This ensures no duplicate clones and handles cycles correctly. Time and space are both O(V+E). Edge case: if the input is null, return null."

## 🔑 Pattern & Mnemonic
**Graph traversal + memoization** to avoid duplicate object creation.
Mnemonic: "HashMap is the bridge between the original and clone worlds."

## ⚠️ Pitfalls
- Without the HashMap, cycles cause infinite loops.
- Must add neighbors to clone's neighbor list using the **cloned** neighbor, not the original.
- Null input: return null immediately.
- DFS works equally well — recursion naturally handles the traversal with the same map.

## ✍️ Your turn
1. Handle null input.
2. Initialize `HashMap<Node, Node> map`; clone start node, add to map and queue.
3. BFS: for each node's neighbor, create clone if absent in map, enqueue it, then add `map.get(neighbor)` to `map.get(node).neighbors`.
4. Return `map.get(node)` where node is the input.
5. Dry-run a simple 4-node cycle graph in your notebook, tracking the map after each step.
