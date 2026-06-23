# Palindrome Number
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q029
> **Companies:** Microsoft
> **LeetCode:** [palindrome-number](https://leetcode.com/problems/palindrome-number/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer `x`, return `true` if x is a **palindrome** (reads the same forward and backward), and `false` otherwise. Follow-up: solve it without converting the number to a string.

## 🧠 Intuition & Visualization
**String approach:** Convert to string, check if it equals its reverse.

**Math approach (no string):** Reverse the second half of the number and compare with the first half. Stop when the reversed half >= remaining half.

**Example:** `x = 1221`

| Step | x    | reversed | Action |
|------|------|----------|--------|
| init | 1221 | 0        | start  |
| 1    | 122  | 1        | reversed=0*10+1=1, x=122 |
| 2    | 12   | 12       | reversed=1*10+2=12, x=12 |
| now x (12) == reversed (12) → stop |

`x == reversed` → palindrome = true.

**Example with odd digits:** `x = 12321`  
When `x <= reversed`: `x=12, reversed=123` — odd case: check `x == reversed/10` → `12 == 12` → true.

## 🐌 Brute Force
Convert to string: `String.valueOf(x)` then compare with reversed string.
- **Time:** O(log x) — number of digits  
- **Space:** O(log x) — string storage

## ⚡ Optimal
**Reverse second half mathematically:**
1. Negative numbers are never palindromes
2. Numbers ending in 0 (except 0 itself) are never palindromes
3. Loop: while `x > reversed`: `reversed = reversed * 10 + x % 10; x /= 10`
4. Return `x == reversed` (even length) OR `x == reversed / 10` (odd length — middle digit in reversed)

- **Time:** O(log x)  
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"Negative numbers are never palindromes. Numbers ending in 0 (except 0) can't be palindromes since no positive number starts with 0. For the math approach, I reverse only the second half of the number by repeatedly taking x's last digit. I stop when reversed >= x. Then for even-length numbers, check x == reversed; for odd-length numbers, the middle digit is in reversed, so check x == reversed/10. This runs in O(log x) time and O(1) space with no string conversion. Edge cases: x=0 returns true, single-digit positives return true, x=11 returns true, x=10 returns false."

## 🔑 Pattern & Mnemonic
**Reverse half to check palindrome** — only need to reverse the second half to check symmetry, no string needed.

Mnemonic: *"Negative? No. Ends in 0? No. Reverse half. Compare."*

## ⚠️ Pitfalls
- Negative numbers: x < 0 is never palindrome (negative sign breaks symmetry)
- x % 10 == 0 and x != 0: "10", "100" etc. can't be palindromes (leading zeros invalid)
- Loop termination: `while x > reversed` — when reversed catches up to or passes x, stop
- Odd number of digits: reversed has one extra digit (the middle), use `reversed/10`

## ✍️ Your turn
1. If `x < 0 || (x % 10 == 0 && x != 0)` return false
2. `int reversed = 0`; while `x > reversed`: `reversed = reversed*10 + x%10; x /= 10`
3. Return `x == reversed || x == reversed/10`
4. Dry-run `x=12321` in your notebook — trace x and reversed values at each loop iteration
