# Last Substring in Lexicographical Order
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `Trees` · **ID:** Q108
> **Companies:** GoldmanSachs
> **LeetCode:** [last-substring-in-lexicographical-order](https://leetcode.com/problems/last-substring-in-lexicographical-order/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, return the last substring of `s` in lexicographical order among all its substrings. A "substring" here means a suffix (since any non-suffix substring is dominated by the suffix starting at the same position extended further).

## 🧠 Intuition & Visualization
The lexicographically largest substring is always a **suffix** (adding more characters to the right never makes it smaller). So the problem reduces to: find the lexicographically largest suffix.

Two-pointer approach on suffixes starting at i and j:

s = "abab":

| i | j | compare s[i..] vs s[j..] | winner |
|---|---|--------------------------|--------|
| 0 | 1 | "abab" vs "bab" → b > a  | j wins |
| 0 | 2 | j=2 now; "bab" vs "ab" → b > a | j wins |
| 0 | 3 | j=3; "bab" vs "b" then "ab" vs "" | tie at 0: "bab" wins |

Result: suffix at j=1 → "bab".

## 🐌 Brute Force
Collect all suffixes, sort them, return last. **Time: O(n² log n)** / **Space: O(n²)**. TLE for large strings.

## ⚡ Optimal
**Two-pointer suffix comparison (O(n)):**
1. i=0, j=1, k=0 (match length so far).
2. While j+k < n: if s[i+k] == s[j+k]: k++; elif s[i+k] < s[j+k]: i = i+k+1, k=0; else: j = j+k+1, k=0.
3. Ensure i != j after loop (if i >= j, advance j).
4. Answer: s.substring(min(i,j)).

**Time: O(n)** / **Space: O(1)**.

## 🎤 How to Explain to the Interviewer
"The largest substring lexicographically is always a suffix — you can't do better by stopping early. So I need the largest suffix. The naive approach sorts all suffixes in O(n² log n). The optimal approach uses two pointers i and j comparing suffix(i) vs suffix(j). When characters match I advance a comparison cursor k; when one is smaller I jump that pointer past the matched length (since a suffix starting there can't win). This is essentially O(n) — similar in spirit to suffix array construction. Time O(n), space O(1). Edge case: all identical characters — the longest suffix (from index 0) wins."

## 🔑 Pattern & Mnemonic
**"Two-pointer suffix tournament"** — eliminate losers by jumping past their matched prefix. Mnemonic: *if you lose a character comparison, skip past everything you matched — those positions can't start the winner.*

## ⚠️ Pitfalls
- After loop, i may equal j if they meet — take the correct one (usually i).
- When s[i+k] < s[j+k], i jumps to i+k+1 (not just i+1) — this is the key optimization.
- The answer index must be ≤ the other pointer (use min(i,j) or validate i < j).
- All-same-character string: answer is s[0..] (full string).

## ✍️ Your turn
1. i=0, j=1, k=0.
2. While j+k < n: compare s[i+k] vs s[j+k]; advance k or jump i/j accordingly.
3. If i >= j: i = 0 (or handle the meeting case).
4. Return s[i:] (the winning suffix).
5. Dry-run "cacacb" in your notebook — trace i, j, k at each step.
