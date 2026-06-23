# Greatest Common Divisor of Strings
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q057
> **Companies:** Google
> **LeetCode:** [greatest-common-divisor-of-strings](https://leetcode.com/problems/greatest-common-divisor-of-strings/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
For two strings `str1` and `str2`, we say `t` divides `s` if `s = t + t + ... + t` (t repeated). Find the largest string `t` that divides both `str1` and `str2`. Return `""` if no such string exists.

## 🧠 Intuition & Visualization
Analogy to GCD of integers: the "divisor" string length must divide both `len(str1)` and `len(str2)`, so its length is `gcd(len1, len2)`. But before that, we must verify a divisor exists at all — only if `str1 + str2 == str2 + str1`.

| str1 | str2 | str1+str2 | str2+str1 | GCD len | Answer |
|------|------|-----------|-----------|---------|--------|
| "ABCABC" | "ABC" | "ABCABCABC" | "ABCABCABC" | gcd(6,3)=3 | "ABC" |
| "AAAA" | "AA" | "AAAAAA" | "AAAAAA" | gcd(4,2)=2 | "AA" |
| "LEET" | "CODE" | "LEETCODE" | "CODELEET" | different → | "" |

## 🐌 Brute Force
Try all prefixes of the shorter string (from longest to shortest). For each prefix, check if it divides both strings.
**Time:** O(min(L1,L2) · (L1+L2)) · **Space:** O(1)

## ⚡ Optimal
1. Check if `str1 + str2 == str2 + str1`. If not, return `""`.
2. Return `str1.substring(0, gcd(str1.length(), str2.length()))`.

**Time:** O(L1 + L2) for the concatenation check · **Space:** O(L1 + L2) for the concatenated strings

## 🎤 How to Explain to the Interviewer
"The key insight mirrors integer GCD: if a string t divides both str1 and str2, then str1+str2 must equal str2+str1 — because both equal t repeated (L1/|t| + L2/|t|) times. If that equality fails, no divisor exists. Otherwise, the divisor's length must be gcd(len1, len2) by the same logic as integer GCD, so I return the prefix of that length. Time is O(L1+L2) for the concatenation comparison. Edge cases: one string is empty, str1 equals str2."

## 🔑 Pattern & Mnemonic
**String GCD = prefix of length gcd(len1, len2), but verify str1+str2==str2+str1 first.**
Mnemonic: "String GCD works like integer GCD — check existence first, then use gcd of lengths."

## ⚠️ Pitfalls
- Must verify `str1 + str2 == str2 + str1` before computing — don't skip this check.
- Concatenation creates new strings; mind the space cost.
- `gcd` needs to be implemented (Euclidean: `gcd(a,b) = gcd(b, a%b)`).

## ✍️ Your turn
1. Concatenate and compare: `str1 + str2` vs `str2 + str1`.
2. If not equal, return `""`.
3. Compute `g = gcd(str1.length(), str2.length())`.
4. Return `str1.substring(0, g)`.
5. Dry-run "ABAB" and "AB" in your notebook.
