# Clone Graph
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Graphs` · **ID:** Q061
> **Companies:** Google
> **LeetCode:** [clone-graph](https://leetcode.com/problems/clone-graph/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a reference to a node in a connected undirected graph, return a deep copy (clone) of the graph. Each node contains a value and a list of neighbors.

## 🧠 Intuition & Visualization
Use a HashMap `visited` mapping original nodes to their clones. During DFS/BFS, before visiting a node, check if it's already cloned (to handle cycles).

Graph: 1 — 2 — 3 — 4 — 1 (cycle)

| Step | node | visited map |
|------|------|-------------|
| DFS(1) | clone 1′ | {1→1′} |
| DFS(2) | clone 2′ | {1→1′, 2→2′} |
| DFS(3) | clone 3′ | {1→1′, 2→2′, 3→3′} |
| DFS(4) | clone 4′ | {1→1′, 2→2′, 3→3′, 4→4′} |
| DFS(1) again | already in map | return 1′ (no re-visit) |

Neighbors of each clone are filled in recursively.

## 🐌 Brute Force
No real brute force — deep copying a graph inherently requires visiting all nodes. The key variation is DFS vs BFS.

## ⚡ Optimal (DFS + HashMap)
1. If node is null, return null.
2. If node is in `visited`, return `visited[node]`.
3. Create `clone = new Node(node.val)`, add to `visited`.
4. For each neighbor, recursively clone and add to `clone.neighbors`.
5. Return clone.

**Time:** O(V + E) · **Space:** O(V) for the hashmap + recursion stack

## 🎤 How to Explain to the Interviewer
"This is a graph deep-copy problem. The challenge is handling cycles — if I naively clone a node's neighbors, I'll loop forever. The fix is a visited hashmap from original node to its clone. Before cloning a node, check if it's already in the map; if so, return the existing clone. Otherwise, create a new clone, register it, then recursively clone all neighbors. Time is O(V+E) since every node and edge is processed once. Space O(V) for the map. Edge case: single node with no neighbors, single node with self-loop."

## 🔑 Pattern & Mnemonic
**Graph copy = DFS/BFS + visited map from original → clone.**
Mnemonic: "Map old to new before recursing — prevents infinite cycles."

## ⚠️ Pitfalls
- Must add the clone to `visited` BEFORE recursing into neighbors (otherwise cycles cause infinite recursion).
- Self-loop: node is its own neighbor — the visited check handles this.
- Null input: return null immediately.

## ✍️ Your turn
1. Initialize `HashMap<Node, Node> visited`.
2. Write `clone(node)`: if null return null; if in visited return visited.get(node).
3. Create `newNode = new Node(node.val)`, put in visited.
4. For each neighbor: `newNode.neighbors.add(clone(neighbor))`.
5. Dry-run the 4-node cycle graph above, tracing the hashmap state.
