# Implement a Trie
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** AP131
> **Companies:** Google
> **LeetCode:** [implement-trie-prefix-tree](https://leetcode.com/problems/implement-trie-prefix-tree/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Implement a Trie (prefix tree) with three operations: `insert(word)` — insert a word into the trie; `search(word)` — return true if word exists in the trie; `startsWith(prefix)` — return true if any previously inserted word starts with the given prefix.

## 🧠 Intuition & Visualization
A Trie is a tree where each node represents a character. Words sharing a prefix share the same nodes. Each node has up to 26 children (for lowercase letters) and a flag `isEnd` marking word completions.

Think of a branching dictionary: the root is empty, and each level adds one more character. "apple" and "app" share the path a→p→p; the node at "p" (depth 3) would be marked `isEnd=true` for "app".

**Trie after inserting "app", "apple", "apt":**

```
root
└─ a
   └─ p
      ├─ p (isEnd=true for "app")
      │  └─ l
      │     └─ e (isEnd=true for "apple")
      └─ t (isEnd=true for "apt")
```

| Operation | Traverse path | Result |
|-----------|--------------|--------|
| search("app") | a→p→p, isEnd=true | true |
| search("ap") | a→p, isEnd=false | false |
| startsWith("ap") | a→p, path exists | true |
| search("apt") | a→p→t, isEnd=true | true |

## 🐌 Brute Force
Use a HashSet of strings. `insert` adds to set, `search` checks set, `startsWith` iterates all strings checking prefix. **Time: O(m) insert/search, O(n·m) startsWith / Space: O(n·m).**

## ⚡ Optimal
**Trie node with children array of size 26 and isEnd flag.**
- `TrieNode`: `children[26]`, `isEnd = false`.
- `insert(word)`: traverse from root, create nodes as needed, mark last node `isEnd=true`.
- `search(word)`: traverse from root following characters; if any node is null, return false; at end return `node.isEnd`.
- `startsWith(prefix)`: same as search but return true as long as path exists (ignore `isEnd`).

**Time: O(m) for all operations where m = word length / Space: O(n·m) total**

## 🎤 How to Explain to the Interviewer
"A Trie stores words character-by-character in a tree where shared prefixes share nodes. Each node has an array of 26 children (one per letter) and an end-of-word flag. Insert walks from root creating nodes for each character then marks the last node as end. Search walks the same path — if any character is missing it returns false, otherwise checks the end flag. startsWith is just like search but ignores the end flag — if the path exists at all, the prefix exists. All three operations are O(m) where m is the word length, independent of the number of words stored."

## 🔑 Pattern & Mnemonic
**Pattern:** Trie node with children array + isEnd flag; traverse character by character.
**Mnemonic:** "Trie = prefix dictionary. Walk letters. Mark the end. startsWith stops early."

## ⚠️ Pitfalls
- `search` requires `isEnd=true` at the last node; `startsWith` does NOT — easy to mix up.
- Children array index: `ch - 'a'` for 0-indexed lowercase letters.
- Creating a new node only in `insert` — never in `search` or `startsWith`.
- If the problem allows uppercase or digits, children array size changes — clarify with interviewer.

## ✍️ Your turn
1. Define `TrieNode` class: `TrieNode[] children = new TrieNode[26]`, `boolean isEnd`.
2. `insert`: start at root, for each char c compute `idx = c - 'a'`; if `children[idx]` null, create new node; move to it; after loop set `isEnd=true`.
3. `search`: traverse same way; if null encountered return false; at end return `node.isEnd`.
4. `startsWith`: traverse; if null return false; at end return true.
5. Dry-run inserting "car", "card", "care", then search "car" and startsWith "ca" in your notebook.
