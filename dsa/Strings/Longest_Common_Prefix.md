# Longest Common Prefix
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q056
> **Companies:** Adobe, Amazon, Flipkart, Google, Intuit, Netflix, Oracle, Salesforce, Uber, Walmartlabs
> **LeetCode:** [longest-common-prefix](https://leetcode.com/problems/longest-common-prefix/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of strings, find the longest string that is a prefix of all strings in the array. Return `""` if there is no common prefix.

## 🧠 Intuition & Visualization
Use the first string as a running candidate prefix. Compare it against each subsequent string — shrink the candidate from the right until it matches the start of that string.

words = ["flower", "flow", "flight"]

| Step | candidate | compared to | result |
|------|-----------|-------------|--------|
| init | "flower" | — | — |
| 1 | "flower" | "flow" | "flow" |
| 2 | "flow" | "flight" | "fl" |
| done | "fl" | — | "fl" |

No nested loops needed; trimming the prefix is O(L).

## 🐌 Brute Force
For each character position, check if all strings have the same character at that position. Stop at first mismatch or end of shortest string.
**Time:** O(S) where S = total characters · **Space:** O(1)

## ⚡ Optimal (Horizontal scanning)
Take `prefix = words[0]`, iterate over remaining words, shrink `prefix` by removing its last character while the current word doesn't start with `prefix`. Use `String.indexOf` or `startsWith`.
**Time:** O(S) · **Space:** O(1)

Alternative: sort the array lexicographically, then only compare first and last strings — they have the smallest common prefix, so comparing just those two is sufficient.
**Time:** O(n log n · L) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"I start with the first string as my prefix candidate. For each subsequent string, I keep trimming the prefix from the end until the string starts with it. This is correct because the LCP must be a prefix of every string, and shrinking preserves that invariant. Both time and space are O(S) total characters. A smarter trick: sort the strings and compare only the first and last — if they share a prefix, every string in between must too. Edge cases: empty array, single string, no common prefix at all, one string is a prefix of all others."

## 🔑 Pattern & Mnemonic
**Shrinking candidate prefix / sort and compare extremes.**
Mnemonic: "Keep shrinking until it fits — or sort and just compare ends."

## ⚠️ Pitfalls
- Empty input array → return "".
- One string is empty → return "".
- All strings identical → return the string itself.
- Don't forget `indexOf(prefix) != 0` is the trim condition.

## ✍️ Your turn
1. Handle empty array edge case.
2. Set `prefix = strs[0]`.
3. For each string from index 1 onward: while `!s.startsWith(prefix)`, trim one char from prefix end.
4. If prefix becomes empty, return "".
5. Dry-run ["dog","racecar","car"] in your notebook (expect "").
