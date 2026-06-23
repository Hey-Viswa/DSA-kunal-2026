# Remove All Occurrences of String

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** AP037
> **Companies:** Unspecified
> **LeetCode:** [remove-all-occurrences-of-a-substring](https://leetcode.com/problems/remove-all-occurrences-of-a-substring/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given two strings `s` and `part`, repeatedly remove the leftmost occurrence of `part` from `s` until `part` no longer exists in `s`. Return the final string.

## 🧠 Intuition & Visualization

**Key insight:** Use a StringBuilder (stack-like structure). Append characters of `s` one by one; after each append, check if the end of the builder equals `part`. If so, remove those last `part.length()` characters.

**Example:** s = "daabcbaabcbc", part = "abc"

| Char appended | Builder state     | Ends with "abc"? | Action           |
|---------------|-------------------|------------------|------------------|
| d             | "d"               | No               | —                |
| a             | "da"              | No               | —                |
| a             | "daa"             | No               | —                |
| b             | "daab"            | No               | —                |
| c             | "daabc"           | Yes              | Remove → "da"    |
| b             | "dab"             | No               | —                |
| a             | "daba"            | No               | —                |
| a             | "dabaa"           | No               | —                |
| b             | "dabaab"          | No               | —                |
| c             | "dabaabc"         | Yes              | Remove → "daba"  |
| b             | "dabab"           | No               | —                |
| c             | "dababc"          | Yes              | Remove → "dab"   |

Result: "dab"

## 🐌 Brute Force

Repeatedly call `s.indexOf(part)` and remove the substring using string concatenation until `part` is not found. **Time:** O(n² / |part|) worst case · **Space:** O(n)

## ⚡ Optimal

**Stack / StringBuilder approach**

- Build result character by character using a StringBuilder.
- After each character, check if the last `part.length()` characters equal `part` using `endsWith` or manual comparison.
- If match, delete those characters from the end of the builder.
- **Time:** O(n · |part|) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer

"The brute force repeatedly scans for and removes `part`, which can be O(n²). The smarter approach uses a StringBuilder as a stack: I push characters one at a time and after each push, check if the tail equals `part`. If it does, I pop those characters off. This ensures every removal is triggered exactly once and costs O(|part|) per character in the worst case, giving O(n·|part|) overall. Edge cases: `part` longer than `s`, `part` appears non-overlapping multiple times, empty strings."

## 🔑 Pattern & Mnemonic

**Stack / StringBuilder incremental construction** — "build and backtrack." Mnemonic: **"Push char, check tail, pop if match."**

## ⚠️ Pitfalls

- After each removal, the new tail could immediately match `part` again — the StringBuilder approach handles this naturally (loop continues checking on the next character).
- When `part` is longer than `s`, just return `s` as-is.
- Use `StringBuilder.delete(len - part.length(), len)` for efficient tail removal.
- Plain string concatenation in a loop is O(n²) — use StringBuilder.

## ✍️ Your turn

1. Initialize an empty StringBuilder.
2. Loop through each character of `s`, appending it.
3. After each append, if `sb.length() >= part.length()` and the last `part.length()` chars match `part`, delete them.
4. Return `sb.toString()`.
5. Dry-run with s = "aababab", part = "aba" in your notebook — trace the builder state at every step.
