# Design File System
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Design` · **ID:** Q069
> **Companies:** Atlassian
> **LeetCode:** [design-file-system](https://leetcode.com/problems/design-file-system/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Design a file system that supports: `createPath(path, value)` — creates a new path and associates a value with it (returns false if path already exists or parent doesn't exist); `get(path)` — returns the value of the path or -1 if not found.

## 🧠 Intuition & Visualization
Use a Trie (prefix tree) or simply a HashMap from path string to value. The HashMap approach is simpler: to create a path, verify the parent path exists in the map.

| Op | path | value | map state | return |
|----|------|-------|-----------|--------|
| create | "/a" | 1 | {"/a":1} | true |
| create | "/a/b" | 2 | {"/a":1,"/a/b":2} | true |
| create | "/c/d" | 3 | unchanged | false (parent "/c" doesn't exist) |
| create | "/a" | 4 | unchanged | false (already exists) |
| get | "/a/b" | — | — | 2 |
| get | "/c" | — | — | -1 |

## 🐌 Brute Force
Same as optimal for this problem — a HashMap is already O(1) per operation. A Trie is more memory-efficient for many shared prefixes.

## ⚡ Optimal (HashMap)
- `createPath(path, value)`: extract parent by `path.lastIndexOf('/')`, check parent exists in map (or parent == ""), check path doesn't already exist, then insert.
- `get(path)`: return `map.getOrDefault(path, -1)`.

**Time:** O(L) per operation where L = path length · **Space:** O(N·L) for N paths

## 🎤 How to Explain to the Interviewer
"I store a HashMap from path strings to integer values. For createPath, I extract the parent path by taking everything before the last slash. If the parent is non-empty and not in the map, the parent doesn't exist so I return false. I also check that the path itself isn't already in the map. Otherwise I insert and return true. For get, I simply look up in the map. Time is O(L) for string operations on a path of length L. Edge cases: root-level paths like '/a' where parent is '' or '/', paths with many nested levels."

## 🔑 Pattern & Mnemonic
**HashMap for path→value. Parent validation = lastIndexOf('/') to find parent.**
Mnemonic: "Split at the last slash to find the parent; validate parent exists."

## ⚠️ Pitfalls
- Root `/` itself may or may not be pre-inserted; handle root-level paths (parent is `""` or `/`).
- `path.lastIndexOf('/')` gives the position of the last slash — parent is `path.substring(0, lastSlash)`.
- Must check both: parent exists AND path itself doesn't exist yet.
- Trie alternative handles prefix queries better if the problem had range queries.

## ✍️ Your turn
1. Initialize `HashMap<String, Integer> map` and optionally pre-insert `("", -1)` as root sentinel.
2. `createPath(path, val)`: find `parentPath = path.substring(0, path.lastIndexOf('/'))`.
3. Check `!parentPath.isEmpty() && !map.containsKey(parentPath)` → return false.
4. Check `map.containsKey(path)` → return false.
5. `map.put(path, val)` and return true. Dry-run the table above in your notebook.
