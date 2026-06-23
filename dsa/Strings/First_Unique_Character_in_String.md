# First Unique Character in a String

> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q086
> **Companies:** GoldmanSachs
> **LeetCode:** [first-unique-character-in-a-string](https://leetcode.com/problems/first-unique-character-in-a-string/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given a string `s`, find the index of the first non-repeating character. If it does not exist, return -1.

## 🧠 Intuition & Visualization

Two-pass approach: first count frequency of every character, then scan left-to-right to find the first with count = 1.

Example: `s = "leetcode"`

| char | l | e | t | c | o | d |
|------|---|---|---|---|---|---|
| freq | 1 | 2 | 1 | 1 | 1 | 1 |

First scan left to right: index 0 = 'l' (freq=1) → return 0.

`s = "loveleetcode"` → 'l' appears twice, 'o' appears twice... first unique is 'v' at index 2.

## 🐌 Brute Force

- For each character, check if it appears anywhere else in the string.
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal

**Technique:** Frequency array (26 chars) + two-pass scan.

1. Build `int[26] count`. For each char `c` in `s`, `count[c-'a']++`.
2. Scan `s` from index 0: if `count[s.charAt(i)-'a'] == 1`, return `i`.
3. Return -1.

**Time:** O(n) · **Space:** O(1) — the frequency array is fixed size 26

## 🎤 How to Explain to the Interviewer

"I do two passes over the string. First pass builds a frequency count of all 26 lowercase letters — O(n) time, O(1) space since alphabet is fixed size. Second pass scans left to right and returns the index of the first character with frequency 1. If none found, return -1. Total time O(n), space O(1). This is better than brute force O(n²) because we precompute frequencies."

## 🔑 Pattern & Mnemonic

**Two-pass with frequency array**: "Count all → scan for first singleton."

## ⚠️ Pitfalls

- Don't return during the first pass — you need the full frequency table first.
- All characters repeat → return -1, not 0.
- Problem specifies lowercase English letters only — int[26] suffices.
- `s` could be length 1 → the single character is always unique → return 0.

## ✍️ Your turn

1. Create `int[] freq = new int[26]`.
2. First loop: count each char.
3. Second loop: return index `i` where `freq[s.charAt(i)-'a'] == 1`.
4. Return -1 if no unique found.
5. Dry-run `"aabb"` in your notebook — verify it returns -1.
