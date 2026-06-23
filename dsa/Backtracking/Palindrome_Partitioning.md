# Palindrome Partitioning
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** Q047
> **Companies:** Adobe, Amazon, Google, Infosys, Meta, Microsoft, Walmartlabs
> **LeetCode:** [palindrome-partitioning](https://leetcode.com/problems/palindrome-partitioning/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, partition it such that every substring of the partition is a palindrome. Return all possible palindrome partitioning.

## 🧠 Intuition & Visualization
Backtracking: at each position, try all possible substrings starting from current position. If the substring is a palindrome, add it to the current partition and recurse on the rest.

Example: `s = "aab"`

| Exploration | Partition so far | Remaining | Is palindrome? |
|-------------|-----------------|-----------|---------------|
| try "a" | ["a"] | "ab" | yes |
| → try "a" | ["a","a"] | "b" | yes |
| → → try "b" | ["a","a","b"] | "" | yes → add to result |
| → try "ab" | ["a","ab"] | "" | "ab" not palindrome → skip |
| try "aa" | ["aa"] | "b" | yes |
| → try "b" | ["aa","b"] | "" | yes → add to result |
| try "aab" | ["aab"] | "" | "aab" not palindrome → skip |

Result: `[["a","a","b"], ["aa","b"]]`

## 🐌 Brute Force
Generate all 2^(n-1) partitions using backtracking without palindrome pruning, then filter. Same time complexity as optimal for this problem.

## ⚡ Optimal
Backtracking with palindrome check. Optionally pre-compute palindrome table with DP for O(1) palindrome checks.
- **Time:** O(n × 2^n) — up to 2^(n-1) partitions, each up to n length
- **Space:** O(n) recursion depth + O(2^n × n) for output

Steps:
1. Recursive `backtrack(start, current_partition)`.
2. Base case: `start == n` → add copy of current partition to result.
3. For each `end` from `start+1` to `n`: if `s[start..end]` is palindrome, add it, recurse with `end`, then remove (backtrack).
4. Palindrome check: two-pointer from start/end of substring.

## 🎤 How to Explain to the Interviewer
"We need all ways to partition the string where every part is a palindrome. I use backtracking: at position `start`, I try every prefix ending at `end` — if `s[start..end]` is a palindrome, I add it to the current partition and recurse from `end`. When `start == n`, I've partitioned the whole string and add it to results. After recursing, I backtrack by removing the last added substring. Time is O(n × 2^n) for worst case. To speed up palindrome checks, I can precompute a 2D boolean `isPalin[i][j]` table in O(n^2) using expand-around-center or DP. Edge case: single character strings are always palindromes."

## 🔑 Pattern & Mnemonic
**Backtracking: try each prefix, recurse if palindrome, backtrack**
Mnemonic: "Cut where it's clean (palindrome), recurse, undo."

## ⚠️ Pitfalls
- Forgetting to make a copy of `current` when adding to results — list is mutable.
- Palindrome check: must consider both even and odd length palindromes.
- `s[start..end]` in Java is `s.substring(start, end)` — end is exclusive.
- Not backtracking (removing the last element) after the recursive call.

## ✍️ Your turn
1. Write `isPalindrome(s, l, r)` with two pointers.
2. Write `backtrack(start, currentList, result)`.
3. Base: `start == s.length()` → `result.add(new ArrayList<>(currentList))`.
4. For `end` from `start+1` to `s.length()`: if palindrome → add `s.substring(start,end)`, recurse, remove last.
5. Dry-run `s = "aba"` → expected `[["a","b","a"], ["aba"]]`.
