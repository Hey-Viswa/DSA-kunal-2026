# Word Break Problem
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** AP129
> **Companies:** Google
> **LeetCode:** [word-break](https://leetcode.com/problems/word-break/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s` and a dictionary of strings `wordDict`, return true if `s` can be segmented into a space-separated sequence of one or more dictionary words. Words in the dictionary may be reused.

## 🧠 Intuition & Visualization
DP where `dp[i]` = "can the first i characters of s be segmented using wordDict?" For each position i, check all substrings ending at i — if `dp[j]` is true and `s[j..i]` is in the dictionary, then `dp[i]` is true.

Think of it as placing valid word "bridges" from position 0 to position n. You can reach position i if you can reach some position j before it AND the gap s[j..i] is a valid word.

**Dry run: s = "leetcode", wordDict = ["leet", "code"]**

| i | dp[i] | Check j=0..i | s[j..i] in dict? |
|---|-------|--------------|-----------------|
| 0 | true (base) | — | — |
| 1 | false | s[0..1]="l" | no |
| 2 | false | s[0..2]="le" | no |
| 3 | false | s[0..3]="lee" | no |
| 4 | true | dp[0]=T, s[0..4]="leet" | yes → dp[4]=true |
| 5-7 | false | no match | — |
| 8 | true | dp[4]=T, s[4..8]="code" | yes → dp[8]=true |

Answer: `dp[8] = true`

## 🐌 Brute Force
Recursive backtracking — try all possible prefixes at each position, recurse on the remainder. **Time: O(2^n) / Space: O(n)** call stack.

## ⚡ Optimal
**1D DP with a HashSet for O(1) word lookup.**
- `dp[0] = true` (empty string is segmentable).
- For i from 1 to n: for j from 0 to i: if `dp[j]` and `s[j..i]` in set → `dp[i] = true`, break.
- Return `dp[n]`.

**Time: O(n² · m) where m = avg word length for substring check / Space: O(n + dict size)**

## 🎤 How to Explain to the Interviewer
"This is a classic reachability DP. I define dp[i] as whether the first i characters can be segmented. Base case dp[0] is true. For each index i, I check all j from 0 to i: if dp[j] is true and s[j:i] is in the dictionary, I set dp[i] true and move on. The dictionary is stored in a HashSet for O(1) lookup. Final answer is dp[n]. Time complexity is O(n²) iterations times O(m) for string comparison — O(n²·m). Space is O(n) for the dp array."

## 🔑 Pattern & Mnemonic
**Pattern:** Reachability DP — "can I reach position i from some earlier reachable position j using a valid step?"
**Mnemonic:** "Bridge DP — you can step on stone i if there's a valid word bridge from any earlier stone j."

## ⚠️ Pitfalls
- `dp[0] = true` is essential — the empty string before the first word is always valid.
- Substring in Java: `s.substring(j, i)` is `s[j..i-1]` (exclusive end) — be careful with bounds.
- Don't forget to store the dictionary in a HashSet, not a list, for O(1) lookup.
- The problem allows reusing words — no need to track which words were used.

## ✍️ Your turn
1. Create `dp` boolean array of size `n+1`, set `dp[0] = true`.
2. Build a HashSet from wordDict.
3. Loop `i` from 1 to n, nested loop `j` from 0 to i: check `dp[j] && set.contains(s.substring(j,i))`.
4. Return `dp[n]`.
5. Dry-run on `"applepenapple"` with dict `["apple","pen"]` in your notebook.
