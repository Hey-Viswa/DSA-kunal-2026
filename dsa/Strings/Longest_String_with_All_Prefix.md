# Longest String with All Prefix
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** AP132
> **Companies:** Adobe, Amazon, Flipkart, Microsoft, Ola, Samsung, Saplabs
> **LeetCode:** [longest-word-in-dictionary](https://leetcode.com/problems/longest-word-in-dictionary/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of strings `words`, find the longest word such that every prefix of that word is also present in `words`. If there are multiple results with the same length, return the one that is lexicographically smallest. (LeetCode 720: Longest Word in Dictionary.)

## 🧠 Intuition & Visualization
Insert all words into a Trie. A word qualifies only if you can walk from root to its last character and every node along the path is marked `isEnd=true` (meaning every prefix is itself a word). Do a DFS/BFS from root, only moving to children where `isEnd=true`.

Think of building a word ladder where every rung exists: you can only step on a rung (prefix) that is itself a valid word.

**Example: words = ["a","banana","app","appl","ap","apply","apple"]**

| Prefix Path | All prefixes in words? | Valid? |
|-------------|----------------------|--------|
| a→p→p→l→e = "apple" | "a", "ap", "app", "appl", "apple" — all present | Yes, len=5 |
| a→p→p→l→y = "apply" | "a", "ap", "app", "appl", "apply" — all present | Yes, len=5 |
| b→a→n→a→n→a = "banana" | "b" not in words | No |

Both "apple" and "apply" qualify with length 5. Lexicographically, "apple" < "apply" → answer = **"apple"**.

## 🐌 Brute Force
Sort words by length. Use a HashSet. For each word, check if all prefixes exist in the set. Track the longest. **Time: O(n·m²) / Space: O(n·m).**

## ⚡ Optimal
**Trie-based DFS.**
- Insert all words into the Trie, marking `isEnd`.
- BFS/DFS from root, only visiting children nodes where `isEnd=true`.
- At each valid node, compare word (by reconstructing from path) with current best.

Or simpler: **Sort + HashSet.**
- Sort words lexicographically (so shorter words come before longer).
- Use a HashSet. For each word, if its prefix (all but last char) is in set, it's valid; add to set and update answer.
- This works because if `word[0..n-2]` is in set, all its prefixes were already validated.

**Time: O(n·m log n) for sort + O(n·m) scan / Space: O(n·m)**

## 🎤 How to Explain to the Interviewer
"I need to find the longest word where every prefix is also a valid word. The Trie approach inserts everything and then DFS-walks only through isEnd nodes. But a simpler approach is: sort the words, then iterate using a HashSet. For each word, if its own prefix (word without last character) is in the set, then all of its prefixes are valid too — so add this word to the set and update the answer. Sorting ensures we see shorter words first, so by the time we process a longer word, its valid shorter prefixes are already in the set. Time: O(n·m log n)."

## 🔑 Pattern & Mnemonic
**Pattern:** Sort + HashSet chain validation — each word validates by checking its immediate predecessor in the set.
**Mnemonic:** "Every longer word inherits validity from its one-shorter prefix."

## ⚠️ Pitfalls
- Sort lexicographically (natural order), not by length, for the HashSet approach to work for tie-breaking.
- Actually for the HashSet approach, sort by length first, then lexicographically — or handle tie-breaking separately.
- The single-character words must all be in the set as base cases (their prefix is the empty string, which is always valid).
- Don't forget: empty string `""` is the prefix of every 1-character word — add `""` to the initial HashSet.

## ✍️ Your turn
1. Sort `words` array lexicographically.
2. Initialize HashSet with `""` (empty string).
3. Initialize `result = ""`.
4. For each word: if `set.contains(word.substring(0, word.length()-1))`, add word to set; if length > result.length(), update result.
5. Dry-run on `["a","banana","app","appl","ap","apply","apple"]` in your notebook.
