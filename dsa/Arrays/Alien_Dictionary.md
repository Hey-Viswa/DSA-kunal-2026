# Alien Dictionary
> **Source:** Apna Sheet · **Difficulty:** `Hard` · **Topic:** `Arrays` · **ID:** AP150
> **Companies:** Adobe, Amazon, Google, Meta, Uber
> **LeetCode:** [alien-dictionary](https://leetcode.com/problems/alien-dictionary/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a list of words sorted lexicographically by the rules of an alien language, derive the order of characters in the alien alphabet. If no valid order exists (cycle), return `""`. If multiple valid orders exist, return any one. (LeetCode 269 — premium; common in interviews.)

## 🧠 Intuition & Visualization
Compare **adjacent words** in the sorted list. The first position where two adjacent words differ reveals a character ordering rule: `word[i][j] < word[i+1][j]` in the alien alphabet. Collect all such rules as directed edges, then **topological sort** the character graph.

**Example:** `["wrt","wrf","er","ett","rftt"]`

| Adjacent pair | First diff | Edge |
|---------------|------------|------|
| wrt vs wrf | pos 2: t→f | t → f |
| wrf vs er | pos 0: w→e | w → e |
| er vs ett | pos 1: r→t | r → t |
| ett vs rftt | pos 0: e→r | e → r |

Edges: `t→f, w→e, r→t, e→r` → topo sort → `w,e,r,t,f`

## 🐌 Brute Force
Try all permutations of the unique characters, validate each against all word pairs. O(K! × N×L) — infeasible.

## ⚡ Optimal
**Topological Sort (Kahn's BFS):**
1. Collect all unique characters; build adjacency list and in-degree map.
2. Compare each adjacent pair of words: find the first differing character → add directed edge.
   Edge case: if word A is a prefix of word B but longer (e.g., "abc" before "ab") → invalid, return `""`.
3. Kahn's BFS on the character graph.
4. If topo order length < number of unique chars → cycle → return `""`.

- **Time:** O(N×L + K) where N = words, L = max length, K = unique chars
- **Space:** O(K) for graph

## 🎤 How to Explain to the Interviewer
"I extract ordering constraints by comparing each pair of adjacent words — the first character position where they differ gives me a directed edge in the character-ordering graph. I then topological sort this graph using Kahn's BFS. If BFS produces an order covering all unique characters, I've found the alien alphabet. If not, there's a cycle and I return empty string. Special edge case: if a longer word appears before its prefix, that's immediately invalid. Time is O(N·L + K), space O(K)."

## 🔑 Pattern & Mnemonic
**Topo Sort on an implicit graph built from comparisons.**
Mnemonic: "Compare neighbors, extract edge, topo sort = alien order."

## ⚠️ Pitfalls
- Invalid case: `["abc","ab"]` — longer word before prefix → return `""` immediately.
- Don't add duplicate edges (use a set per adjacency list).
- Characters with no ordering constraint (isolated nodes) must still appear in the output.
- Single-character words or identical adjacent words add no edges — skip gracefully.

## ✍️ Your turn
1. Extract all unique chars; initialize `inDegree` and adjacency list for each.
2. Loop through adjacent word pairs; find first diff index; add edge if not duplicate. Check prefix-invalid case.
3. Kahn's BFS from all in-degree-0 chars.
4. If result length == total unique chars, return result string; else return `""`.
5. Dry-run with `["wrt","wrf","er","ett","rftt"]` in your notebook — list edges first, then trace BFS.
