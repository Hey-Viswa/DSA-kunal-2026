# AP150 — Alien Dictionary

> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `Graphs`
> **Companies:** Adobe, Amazon, Google, Meta, Uber
> **LeetCode:** [alien-dictionary](https://leetcode.com/problems/alien-dictionary/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a list of words **sorted** by the rules of an unknown alphabet, derive a possible
ordering of its letters. Return `""` if no valid order exists.

## 🧠 Intuition & Visualization
Sorting tells you precedence **only at the first differing character** between two
adjacent words. Each such pair = one directed edge `a → b` ("a comes before b").
Collect all edges, then **topologically sort** the letter graph.

Words: `["wrt", "wrf", "er", "ett", "rftt"]`

| Adjacent pair | first diff | edge |
|---------------|-----------|------|
| wrt vs wrf | t vs f | `t → f` |
| wrf vs er  | w vs e | `w → e` |
| er  vs ett | r vs t | `r → t` |
| ett vs rftt| e vs r | `e → r` |

Topological order of `w→e→r→t→f` → **`wertf`**.

## 🐌 Brute Force
Try permutations of the distinct letters and test each against all adjacency rules.
- **Time:** `O(k! · …)` for `k` letters — infeasible beyond a handful. Don't.

## ⚡ Optimal — Graph + Topological Sort
1. Nodes = all distinct letters. 2. For each adjacent word pair, add edge at first diff.
3. Kahn's BFS (in-degree queue) **or** DFS post-order. If you can't place every letter
(a cycle remains) → return `""`.
- **Time:** `O(C)` total characters · **Space:** `O(1)` alphabet (≤ 26) for the graph.

## 🔑 Pattern & Mnemonic
**Topological sort over derived constraints.** Mnemonic: *"adjacent words whisper one rule each."*

## ⚠️ Pitfalls
- **Prefix trap:** if `word1` is longer than `word2` but `word2` is its prefix
  (e.g. `["abc","ab"]`) → invalid input, return `""`.
- Add **every** letter as a node, even those with no edges (disconnected letters still belong).
- A cycle ⇒ contradictory rules ⇒ no valid order.
- Multiple valid orders can exist — any one is accepted.

## ✍️ Your turn
1. Initialize a node for every distinct letter (in-degree 0, empty adj).
2. For each adjacent pair, find first differing char → add edge + in-degree; handle the prefix trap.
3. Push all in-degree-0 letters into a queue (Kahn's).
4. Pop, append to result, decrement neighbors' in-degree, enqueue new zeros.
5. If result length < number of letters → return `""`; else return the order.
