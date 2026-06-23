# Valid Anagram

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** AP035
> **Companies:** Adobe, Directi, Flipkart, Google, Nagarro
> **LeetCode:** [valid-anagram](https://leetcode.com/problems/valid-anagram/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s` (contains the exact same characters with the same frequencies), and `false` otherwise.

## 🧠 Intuition & Visualization

**Key insight:** Two strings are anagrams iff their character frequency maps are identical. Use a single count array — increment for s, decrement for t — then verify all counts are 0.

**Example:** s = "anagram", t = "nagaram"

| Char | Count after s | Count after t | Final |
|------|--------------|---------------|-------|
| a    | +3           | -3            | 0 ✓   |
| n    | +1           | -1            | 0 ✓   |
| g    | +1           | -1            | 0 ✓   |
| r    | +1           | -1            | 0 ✓   |
| m    | +1           | -1            | 0 ✓   |

All zeros → true.

## 🐌 Brute Force

Sort both strings; compare them character by character. **Time:** O(n log n) · **Space:** O(1) or O(n) depending on sort

## ⚡ Optimal

**Frequency Count Array**

- If lengths differ → false immediately.
- Create `int[26] count`.
- For each index i: `count[s[i]-'a']++`, `count[t[i]-'a']--`.
- If any count ≠ 0 → false; else true.

**Time:** O(n) · **Space:** O(1) (fixed 26-element array)

## 🎤 How to Explain to the Interviewer

"Two strings are anagrams if they have the same character multiset. The brute-force approach sorts both strings in O(n log n). The optimal approach uses a frequency array of size 26: I scan both strings simultaneously, incrementing for s and decrementing for t. At the end, if any frequency is non-zero, the strings differ — return false. This is O(n) time and O(1) space since the alphabet is fixed. Edge cases: empty strings (both empty → true), different lengths (immediately false), Unicode characters would need a HashMap instead of a fixed array."

## 🔑 Pattern & Mnemonic

**Frequency Counting** — cancel out characters. Mnemonic: **"Add for s, subtract for t, all must zero out."**

## ⚠️ Pitfalls

- Check lengths first — different lengths can never be anagrams.
- For Unicode input, use a `HashMap<Character, Integer>` instead of `int[26]`.
- Spaces and case sensitivity: clarify with interviewer (LeetCode assumes lowercase letters only).
- Don't forget to check all 26 entries at the end, not just the ones you touched.

## ✍️ Your turn

1. Early-exit if `s.length() != t.length()`.
2. Initialize `int[26] freq`.
3. Loop over both strings in a single pass: freq[s[i]]++, freq[t[i]]--.
4. Loop over freq array: if any non-zero, return false.
5. Dry-run with s="rat", t="car" in your notebook — which entries become non-zero?
