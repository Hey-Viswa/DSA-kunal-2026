# Longest Palindromic Substring
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** Q013
> **Companies:** Amazon
> **LeetCode:** [longest-palindromic-substring](https://leetcode.com/problems/longest-palindromic-substring/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, return the **longest substring** that is a palindrome (reads the same forward and backward). If multiple exist with the same length, return any one.

## 🧠 Intuition & Visualization
**Expand Around Center:** Every palindrome has a center. For odd-length palindromes the center is a single character; for even-length it's between two characters. Expand outward from each possible center as long as characters match.

**Example:** `s = "babad"`

| Center | Type  | Expansion | Palindrome |
|--------|-------|-----------|------------|
| 0 (b)  | odd   | b         | "b" (len 1)|
| 1 (a)  | odd   | a, bab    | "bab" (len 3)|
| 1-2    | even  | b≠a, stop | "" |
| 2 (b)  | odd   | b, aba    | "aba" (len 3)|
| 3 (a)  | odd   | a         | "a" |

Best: "bab" or "aba" (both length 3).

## 🐌 Brute Force
Check every substring: for all pairs (i, j), verify if `s[i..j]` is a palindrome. Track the longest.
- **Time:** O(n³) — O(n²) substrings × O(n) palindrome check  
- **Space:** O(1)

## ⚡ Optimal
**Expand Around Center:**
1. For each index i (0 to n-1), expand for odd center (i, i) and even center (i, i+1)
2. While `left >= 0 && right < n && s[left] == s[right]`: expand `left--`, `right++`
3. Palindrome length = `right - left - 1` (since loop overshoots by 1 on each side)
4. Track max length and its start index

- **Time:** O(n²) — n centers, each expanding up to O(n)  
- **Space:** O(1)

*Note: Manacher's Algorithm achieves O(n) but is rarely asked in interviews — mention it as a follow-up.*

## 🎤 How to Explain to the Interviewer
"We need the longest palindromic substring. Brute force checks all O(n²) substrings with O(n) validation — that's O(n³). The better approach exploits the fact that every palindrome expands symmetrically from a center. I iterate over all 2n-1 possible centers (n single characters + n-1 between-character gaps), expand outward while characters match, and track the maximum. This runs in O(n²) time and O(1) space. Edge cases: single character is always a palindrome, all-same characters give the whole string, and even-length palindromes need the gap-center check. Manacher's Algorithm can solve it in O(n) but is complex — I'd implement that as a follow-up."

## 🔑 Pattern & Mnemonic
**Expand Around Center** — palindromes are symmetric, so grow from every possible axis of symmetry.

Mnemonic: *"Every palindrome has a heart — find it and stretch outward."*

## ⚠️ Pitfalls
- Forgetting even-length centers (the gap between adjacent characters)
- Off-by-one when extracting the substring: after expansion loop, palindrome is `s[left+1 .. right-1]` (indices shifted by overshooting)
- Returning the boolean "isPalindrome" instead of tracking start/end indices
- Empty string or single character input — handle before main loop

## ✍️ Your turn
1. Write a helper `expand(s, left, right)` that returns the palindrome length for a given center
2. In main loop: call `expand(i, i)` for odd, `expand(i, i+1)` for even
3. Track `maxLen` and `start` index; update when a longer palindrome is found
4. Return `s.substring(start, start + maxLen)`
5. Dry-run `"cbbd"` in your notebook — check all centers and which gives the answer "bb"
