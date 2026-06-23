# Longest Word in Dictionary through Deleting

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Strings` · **ID:** Q093
> **Companies:** GoldmanSachs
> **LeetCode:** [longest-word-in-dictionary-through-deleting](https://leetcode.com/problems/longest-word-in-dictionary-through-deleting/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given a string `s` and a dictionary of strings `dictionary`, find the longest string in `dictionary` that is a subsequence of `s`. If there is a tie in length, return the lexicographically smallest one. If no valid word exists, return an empty string.

## 🧠 Intuition & Visualization

A word `w` is a subsequence of `s` if you can match all characters of `w` in order within `s` using two pointers.

Example: `s = "abpcplea"`, `dictionary = ["ale","apple","monkey","plea"]`

| word | subsequence check in "abpcplea" | length |
|------|-------------------------------|--------|
| ale | a(0)→l(4)→e(6) ✓ | 3 |
| apple | a(0)→p(2)→p(4)→l(5)→e(6) ✓ | 5 |
| monkey | m? not in s ✗ | — |
| plea | p(2)→l(5)→e(6)→a? no 'a' after 6 ✗ | — |

Longest valid: "apple" (length 5). Answer: `"apple"`.

Tie-breaking: if "apple" and "appla" both length 5 and valid, return lexicographically smaller.

## 🐌 Brute Force

- Same as optimal — checking subsequence is already O(|s|). No worse approach needed.
- **Time:** O(d * |s|) where d = dictionary size · **Space:** O(1)

## ⚡ Optimal

**Technique:** For each dictionary word, check if it's a subsequence of `s` using two pointers. Track best.

1. Initialize `result = ""`.
2. For each `word` in dictionary:
   - Check if `word` is a subsequence of `s` using two pointers (i for s, j for word; match chars in order).
   - If valid and (`word.length() > result.length()` OR `(same length AND word < result)`): update result.
3. Return result.

**Time:** O(d * |s|) · **Space:** O(1) extra

## 🎤 How to Explain to the Interviewer

"For each word in the dictionary, I use two pointers to check if it's a subsequence of s — scan s from left, advance the word pointer when characters match. If I exhaust the word, it's a valid subsequence. I track the best answer: prefer longer words, break ties lexicographically. Total time is O(d * |s|) where d is dictionary size. No sorting needed — just iterate and compare."

## 🔑 Pattern & Mnemonic

**Subsequence check = two pointers**: "i walks s, j walks word; when j reaches end, word is a subsequence."

## ⚠️ Pitfalls

- Tie-breaking: same length → lexicographically smaller wins. Use `word.compareTo(result) < 0`.
- Empty result: if no word is a subsequence, return `""`.
- Subsequence ≠ substring: characters don't need to be contiguous.
- Sorting the dictionary by length desc then lex asc first can enable early exit, but isn't required.

## ✍️ Your turn

1. Write a helper `isSubsequence(s, word)` using two pointers.
2. Init `result = ""`.
3. For each word: if isSubsequence AND (longer OR (same length AND lex smaller)) → update result.
4. Return result.
5. Dry-run `s="abpcplea"`, `dictionary=["ale","apple","monkey","plea"]` — verify "apple".
