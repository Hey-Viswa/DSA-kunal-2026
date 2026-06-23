# Valid Palindrome
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q030
> **Companies:** Amazon, Cisco, Deshaw, Factset, Meta, Microsoft, Morganstanley, Paytm, Zoho
> **LeetCode:** [valid-palindrome](https://leetcode.com/problems/valid-palindrome/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, return `true` if it is a palindrome considering only alphanumeric characters and ignoring cases. Non-alphanumeric characters are ignored entirely.

## 🧠 Intuition & Visualization
Use two pointers — one at the start, one at the end — and skip non-alphanumeric characters. If both pointers point to matching characters (case-insensitive), move inward. If they ever differ, it is not a palindrome.

Example: `"A man, a plan, a canal: Panama"`

| Step | left | right | s[left] | s[right] | Match? |
|------|------|-------|---------|---------|--------|
| 1 | 0 | 29 | 'A' | 'a' | Yes |
| 2 | 1 | 28 | 'm' | 'm' | Yes |
| 3 | 2 | 27 | 'a' | 'a' | Yes |
| ... | ... | ... | ... | ... | ... |
| End | cross | — | — | — | All matched → true |

Skipping ` `, `,`, `:` automatically as they are non-alphanumeric.

## 🐌 Brute Force
Filter the string: keep only alphanumeric characters, convert to lowercase, then compare with its reverse.
- **Time:** O(n) — O(n) to filter + O(n) to compare
- **Space:** O(n) — stores cleaned string

## ⚡ Optimal
Two-pointer approach directly on the original string, skipping non-alphanumerics in-place.
- **Time:** O(n)
- **Space:** O(1) — no extra string needed

Steps:
1. Initialize `left = 0`, `right = len(s) - 1`.
2. While `left < right`: skip non-alphanumeric on both sides.
3. Compare `toLower(s[left])` vs `toLower(s[right])`. If different → return false.
4. Move both pointers inward.
5. Return true.

## 🎤 How to Explain to the Interviewer
"The problem asks us to check if a string is a palindrome, ignoring non-alphanumeric characters and case. A brute-force approach would be to clean the string first and reverse-compare it — O(n) time and space. The key insight is that we can avoid extra space by using two pointers directly on the original string, one from each end. We skip over any non-letter/digit characters at each step and compare the remaining characters case-insensitively. This runs in O(n) time and O(1) space. Edge cases include empty strings (true), single character (true), and strings with only special characters (true)."

## 🔑 Pattern & Mnemonic
**Two-pointer inward shrink + skip non-alphanumeric**
Mnemonic: "Clean as you go — skip junk, compare real characters."

## ⚠️ Pitfalls
- Forgetting to skip non-alphanumeric characters before comparing.
- Not lowercasing before comparison — `'A'` vs `'a'` would falsely fail.
- Off-by-one: use `left < right`, not `left <= right` (equal means center, which is a match).
- Empty string or all-special-char strings: result should be `true`.

## ✍️ Your turn
1. Write a helper `isAlphanumeric(char c)`.
2. Set `left = 0`, `right = s.length()-1`.
3. Loop while `left < right`: advance both pointers past non-alphanumeric, then compare lowercased chars.
4. Return false on mismatch, true at end.
5. Dry-run `"race a car"` in your notebook — find where it fails and verify.
