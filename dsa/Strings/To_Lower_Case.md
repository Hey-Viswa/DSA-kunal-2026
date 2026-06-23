# To Lower Case
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q110
> **Companies:** GoldmanSachs
> **LeetCode:** [to-lower-case](https://leetcode.com/problems/to-lower-case/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, return the string with all uppercase letters converted to lowercase.

## 🧠 Intuition & Visualization
Each uppercase letter 'A'-'Z' (ASCII 65-90) differs from its lowercase by 32 (adding 32 converts upper to lower). OR the character with 32 (or add 32 if it's uppercase).

| char | ASCII | +32 → | result |
|------|-------|-------|--------|
| 'A'  | 65    | 97    | 'a'    |
| 'Z'  | 90    | 122   | 'z'    |
| 'a'  | 97    | —     | 'a' (no change) |
| '3'  | 51    | —     | '3' (no change) |

## 🐌 Brute Force
Same as optimal — just use the built-in `.toLowerCase()` method. In interview, they may ask you to implement it without library.

## ⚡ Optimal
**Bitwise OR trick (without library):**
For each character c: if 'A' ≤ c ≤ 'Z', c = c | 32 (or c + 32). Otherwise keep c.

Alternatively: `c | ' '` (space is ASCII 32) converts uppercase to lowercase, leaves lowercase and non-letters unchanged (for letters only).

**Time: O(n)** / **Space: O(n)** for new string (strings are immutable in most languages).

## 🎤 How to Explain to the Interviewer
"The trivial solution uses the built-in toLowerCase. If asked to implement it manually: uppercase letters A-Z are ASCII 65-90, lowercase a-z are 97-122 — difference is exactly 32. So to convert, I add 32 to uppercase characters, or equivalently OR with 32 (the bit pattern of space). I check if each character is in 'A'-'Z' range, apply the conversion if so, and leave everything else unchanged. O(n) time and O(n) space for the output. No edge cases if we handle non-letter characters correctly — they pass through unchanged."

## 🔑 Pattern & Mnemonic
**"OR with 32 (space) converts upper to lower"** for ASCII. Mnemonic: *'A' | ' ' = 'a' — the 32-bit is the upper/lower toggle.*

## ⚠️ Pitfalls
- The OR-with-32 trick also affects digits and symbols differently — guard with 'A' ≤ c ≤ 'Z' check if being precise.
- Non-letter characters: digits, symbols, spaces — must remain unchanged.
- Some languages have immutable strings — build a char array and convert.
- Don't use `toLowerCase()` if the interviewer wants manual implementation.

## ✍️ Your turn
1. Build a char array or StringBuilder from s.
2. For each char c: if c >= 'A' && c <= 'Z': c = (char)(c + 32) or c | 32.
3. Return new string from array.
5. Dry-run "Hello World" in your notebook — verify each character's transformation.
