# Defanged IP Address
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q037
> **Companies:** Microsoft
> **LeetCode:** [defanging-an-ip-address](https://leetcode.com/problems/defanging-an-ip-address/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Note: The LeetCode link points to "Validate IP Address" (LC 468), but the canonical problem by this name is LeetCode 1108 — Defang an IP Address. Given a valid IPv4 address, replace every `.` with `[.]` and return the defanged version. (Most common interview version: LC 1108.)

## 🧠 Intuition & Visualization
Replace each `.` with `[.]`. Build the result by iterating character by character.

Example: `address = "1.1.1.1"`

| Index | Char | Action | Result so far |
|-------|------|--------|--------------|
| 0 | '1' | append '1' | "1" |
| 1 | '.' | append "[.]" | "1[.]" |
| 2 | '1' | append '1' | "1[.]1" |
| 3 | '.' | append "[.]" | "1[.]1[.]" |
| 4 | '1' | append '1' | "1[.]1[.]1" |
| 5 | '.' | append "[.]" | "1[.]1[.]1[.]" |
| 6 | '1' | append '1' | "1[.]1[.]1[.]1" |

## 🐌 Brute Force
Use String's `replace(".", "[.]")` — single built-in call. This is actually the intended solution for LC 1108.
- **Time:** O(n)
- **Space:** O(n)

## ⚡ Optimal
Use a StringBuilder for efficiency (avoid creating intermediate strings in loops).
- **Time:** O(n)
- **Space:** O(n) for result

Steps:
1. Iterate over each character.
2. If char is `.`, append `"[.]"`.
3. Else, append the character as-is.
4. Return the built string.

## 🎤 How to Explain to the Interviewer
"This problem asks us to defang an IP address by replacing each `.` with `[.]`. It's a straightforward string transformation. The safest and most efficient implementation iterates once through the string using a StringBuilder, replacing `.` characters with the three-character sequence `[.]`. Time and space are both O(n). If I use string concatenation in a loop instead of StringBuilder, that degrades to O(n^2) due to immutable string copies in Java — so I'd prefer StringBuilder. This is an easy problem but tests whether you know efficient string building."

## 🔑 Pattern & Mnemonic
**Character-by-character replacement with StringBuilder**
Mnemonic: "Dot becomes bracket-dot-bracket — nothing else changes."

## ⚠️ Pitfalls
- Using `+` string concatenation in a loop → O(n^2) in Java (strings are immutable).
- Over-engineering: `replace(".", "[.]")` is perfectly valid and clean.
- If the interviewer extends to IPv6 defanging, colons `:` would need replacement with `[:]`.

## ✍️ Your turn
1. Create a `StringBuilder result`.
2. Loop through each character `c` in `address`.
3. If `c == '.'`, append `"[.]"`, else append `c`.
4. Return `result.toString()`.
5. Verify: `"255.100.50.0"` → `"255[.]100[.]50[.]0"`.
