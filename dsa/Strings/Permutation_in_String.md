# Permutation in String

> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Strings` · **ID:** AP038
> **Companies:** Adobe, GoldmanSachs, Uber
> **LeetCode:** [permutation-in-string](https://leetcode.com/problems/permutation-in-string/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given strings `s1` and `s2`, return `true` if any permutation of `s1` is a substring of `s2`. Equivalently, check if `s2` contains a window of length `|s1|` whose character frequencies match those of `s1`.

## 🧠 Intuition & Visualization

**Key insight:** A permutation has the same character frequencies. Slide a fixed-size window of length `|s1|` across `s2` and compare frequency arrays. Instead of recomputing each window from scratch, maintain a running count of "matches" (how many of the 26 characters have equal frequency in window and s1).

**Example:** s1 = "ab", s2 = "eidbaooo"

| Window | Freq match with "ab"? |
|--------|-----------------------|
| "ei"   | No                    |
| "id"   | No                    |
| "db"   | No                    |
| "ba"   | Yes ✓                 |

## 🐌 Brute Force

For every starting index in s2 where a window of size |s1| fits, sort the window and compare with sorted s1. **Time:** O(n · |s1| log|s1|) · **Space:** O(|s1|)

## ⚡ Optimal

**Fixed-size Sliding Window + Frequency Matching**

- Build `freq1[26]` for `s1` and `freq2[26]` for the first window of `s2`.
- Count `matches` = number of chars where `freq1[c] == freq2[c]`.
- Slide window: remove leftmost char (update freq2 and matches), add rightmost char (update freq2 and matches).
- If `matches == 26` at any point → return true.

**Time:** O(n) where n = |s2| · **Space:** O(1) (fixed 26-element arrays)

## 🎤 How to Explain to the Interviewer

"A permutation of s1 is just a rearrangement, so any window of length |s1| in s2 that has matching character frequencies is a hit. I use a fixed-size sliding window. I build frequency arrays for s1 and the first window of s2, track how many of the 26 characters already match between the two arrays, and slide the window one character at a time — updating the count when a character's frequency goes from unequal to equal or vice versa. If all 26 characters match, I found a permutation. This is O(n) time. Edge cases: s1 longer than s2 → false immediately; s1 has repeated characters."

## 🔑 Pattern & Mnemonic

**Fixed-size Sliding Window with frequency map** — match count trick avoids re-scanning all 26 each step. Mnemonic: **"Slide the window, maintain a match counter."**

## ⚠️ Pitfalls

- If `|s1| > |s2|`, return false immediately.
- When updating `matches`: check the frequency before and after each change to know whether the match count increases or decreases.
- Use `matches == 26` not array equality comparison inside the loop (O(1) vs O(26)).
- Repeated characters in s1 must all be accounted for in the window.

## ✍️ Your turn

1. Early return false if `s1.length() > s2.length()`.
2. Build freq1 and freq2 for the first window; count initial matches.
3. Slide window from index `|s1|` to `|s2|-1`: remove s2[i-|s1|], add s2[i], update matches.
4. Check if `matches == 26` after each slide.
5. Dry-run with s1 = "aab", s2 = "eidbaaooo" in your notebook — trace matches value as window slides.
