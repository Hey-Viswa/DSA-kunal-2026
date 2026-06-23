# Length of last word
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q126
> **Companies:** Adobe
> **LeetCode:** [length-of-last-word](https://leetcode.com/problems/length-of-last-word/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s` consisting of words and spaces, return the length of the last word. A word is a maximal substring of non-space characters.

## 🧠 Intuition & Visualization
Scan from the right: skip trailing spaces, then count characters until you hit another space or the beginning of the string.

**Example:** `s = "   fly me   to   the moon  "`

| Step | i | s[i] | phase | count |
|------|---|------|-------|-------|
| Skip trailing | 26 | ' ' | skip | 0 |
| Skip trailing | 25 | ' ' | skip | 0 |
| Count 'n' | 24 | 'n' | count | 1 |
| Count 'o' | 23 | 'o' | count | 2 |
| Count 'o' | 22 | 'o' | count | 3 |
| Count 'm' | 21 | 'm' | count | 4 |
| Hit space | 20 | ' ' | stop | — |

Return **4** ("moon").

## 🐌 Brute Force
Split by spaces, filter empty strings, return length of last element. Simple but uses O(n) extra space.

- **Time:** O(n)
- **Space:** O(n) — split creates array

## ⚡ Optimal
**Right-to-left scan:**
1. `i = s.length() - 1`, `count = 0`.
2. Skip trailing spaces: while `i >= 0 && s[i] == ' '`, i--.
3. Count word chars: while `i >= 0 && s[i] != ' '`, count++, i--.
4. Return `count`.

- **Time:** O(n)
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"I scan from the right end of the string. First, I skip any trailing spaces. Then I count characters until I hit another space or reach the beginning of the string. This avoids splitting the entire string and uses O(1) space. The time is O(n) in the worst case but O(length of last word + trailing spaces) in practice."

## 🔑 Pattern & Mnemonic
**Right-to-left scan with skip-then-count** — common for last-element problems.
Mnemonic: *"Skip spaces from right, then count the word."*

## ⚠️ Pitfalls
- Trailing spaces must be skipped before counting — `"hello world  "` should return 5 (world), not 0.
- String might have a single word with no spaces at all — still works fine.
- String guaranteed to have at least one word (per constraints) but watch for leading spaces.
- The `split(" ")` approach may create empty strings in Java — use `split("\\s+")` or `trim().split(" ")`.

## ✍️ Your turn
1. Set i = s.length()-1.
2. While i>=0 and s.charAt(i)==' ': i--.
3. While i>=0 and s.charAt(i)!=' ': count++, i--.
4. Return count.
5. Dry-run `"   fly me   to   the moon  "` in your notebook.
