# String To Integer atoi
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Strings` · **ID:** Q052
> **Companies:** Google
> **LeetCode:** [string-to-integer-atoi](https://leetcode.com/problems/string-to-integer-atoi/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Implement `atoi(string s)` which converts a string to a 32-bit signed integer. Skip leading whitespace, read an optional sign, then read digits — stop at the first non-digit. Clamp the result to `[INT_MIN, INT_MAX]` if overflow occurs.

## 🧠 Intuition & Visualization
The key insight is a strict left-to-right state machine: whitespace → optional sign → digits → stop. The tricky part is overflow detection **before** you multiply by 10 (not after, which would already have overflowed).

| Step | Input char | State | result so far | Notes |
|------|------------|-------|---------------|-------|
| 0 | `' '` | SKIP_WS | 0 | whitespace, skip |
| 1 | `'-'` | SIGN | 0 | sign = -1 |
| 2 | `'4'` | DIGITS | 4 | result = 4 |
| 3 | `'2'` | DIGITS | 42 | result = 42 |
| 4 | `'a'` | STOP | 42 | non-digit → break |
| — | — | — | -42 | apply sign |

Overflow check before `result = result * 10 + digit`: if `result > (INT_MAX - digit) / 10` → clamp.

## 🐌 Brute Force
Parse character by character with explicit state tracking but check overflow after multiplying — this can silently wrap on primitive types.
**Time:** O(n) · **Space:** O(1)

## ⚡ Optimal
Same O(n) scan but check overflow **before** the multiply step using `result > (INT_MAX - digit) / 10`. Return INT_MAX or INT_MIN immediately on overflow.
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The problem asks me to mimic C's atoi: skip leading spaces, read an optional sign, then consume digits until a non-digit, and clamp to 32-bit int range. A brute force just reads digits and checks at the end, but that risks overflow before checking. My optimal approach checks before each multiply: if result is already bigger than (INT_MAX minus the incoming digit) divided by 10, we'd overflow, so I return the clamped value immediately. Time is O(n), space O(1). Edge cases are strings of all spaces, 'words', just a sign character like '-', and strings that exceed INT_MAX."

## 🔑 Pattern & Mnemonic
**State machine + pre-multiplication overflow guard.**
Mnemonic: "WSD — Whitespace, Sign, Digits — guard BEFORE multiply."

## ⚠️ Pitfalls
- Checking overflow **after** multiply (already overflowed).
- Forgetting to apply `sign` to the result.
- Stopping on leading zeros — zeros are valid digits, don't stop early.
- Empty string or string with only spaces returns 0.

## ✍️ Your turn
1. Use index `i`, skip while `s[i] == ' '`.
2. Read sign if `s[i]` is `+` or `-`, advance `i`.
3. Loop while `s[i]` is a digit: overflow-check, then `result = result * 10 + (s[i] - '0')`.
4. Return `sign * result`.
5. Dry-run `"  -42abc"` step by step in your notebook.
