# Maximum number of occurrences of a substring
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** Q072
> **Companies:** Atlassian
> **LeetCode:** [maximum-number-of-occurrences-of-a-substring](https://leetcode.com/problems/maximum-number-of-occurrences-of-a-substring/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s` and integers `maxLetters`, `minSize`, `maxSize`, find the maximum number of times any substring of `s` can occur, where the substring has at most `maxLetters` distinct characters and length between `minSize` and `maxSize` (inclusive).

## 🧠 Intuition & Visualization
Key insight: **if a substring of length L appears k times, then its prefix of length minSize also appears at least k times.** So we only need to check substrings of length `minSize` — longer substrings can never beat the count of their shorter prefixes.

s = "aababcaab", maxLetters=2, minSize=3, maxSize=4

Only check length-3 substrings:
| substring | distinct chars | count |
|-----------|---------------|-------|
| "aab" | 2 ≤ 2 | 2 |
| "aba" | 2 ≤ 2 | 1 |
| "bab" | 2 ≤ 2 | 1 |
| "abc" | 3 > 2 | skip |
| "bca" | 3 > 2 | skip |
| "caa" | 2 ≤ 2 | 1 |
| "aab" | 2 ≤ 2 | counted |

Max = **2** (for "aab")

## 🐌 Brute Force
Check all substrings of length `minSize` to `maxSize`, count occurrences of each.
**Time:** O(n² · maxSize) · **Space:** O(n · maxSize)

## ⚡ Optimal (Only check minSize + Sliding Window)
Only enumerate substrings of length `minSize` using a sliding window. Use a HashMap to count. Filter by distinct character count.
**Time:** O(n · minSize) · **Space:** O(n · minSize)

## 🎤 How to Explain to the Interviewer
"The key observation is: any valid substring of length > minSize that appears k times must have a prefix of length minSize that also appears at least k times, since every occurrence of the longer string contains an occurrence of the shorter prefix. So checking only length-minSize substrings is sufficient. I use a sliding window of size minSize, count occurrences in a HashMap, and skip windows with more than maxLetters distinct characters. The answer is the maximum count. Time O(n · minSize), space O(n · minSize) for the map. Edge cases: minSize > length of s, all characters same, maxLetters = 1."

## 🔑 Pattern & Mnemonic
**Only check minSize-length substrings — shorter prefixes dominate counts.**
Mnemonic: "Shorter = more occurrences. Only check the minimum length."

## ⚠️ Pitfalls
- The pigeonhole argument: if longer substring appears k times, its prefix also appears k times — so we never need maxSize.
- Distinct character count: use a frequency array or HashMap inside the window check.
- Don't forget to check `distinctChars <= maxLetters` before counting.
- Sliding window update: add new character, remove old character, update distinct count.

## ✍️ Your turn
1. Initialize `HashMap<String, Integer> count`.
2. Sliding window of size `minSize`: iterate i from 0 to n-minSize.
3. Extract `sub = s.substring(i, i+minSize)`.
4. Count distinct chars in sub; if <= maxLetters, increment `count[sub]`.
5. Return `Collections.max(count.values())` or 0 if empty. Dry-run the example above.
