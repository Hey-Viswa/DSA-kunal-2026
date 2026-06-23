# Generate Parentheses
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** Q033
> **Companies:** Microsoft
> **LeetCode:** [generate-parentheses](https://leetcode.com/problems/generate-parentheses/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given `n` pairs of parentheses, generate all combinations of well-formed (valid) parentheses strings. Return them as a list.

## 🧠 Intuition & Visualization
Use backtracking: build the string character by character. At each step, you can add `(` if you have open brackets remaining, and `)` if the number of close brackets remaining is greater than open brackets remaining (i.e., there's an unmatched open bracket to close).

Decision tree for `n = 2`:

| Current string | open left | close left | Choices |
|---------------|-----------|------------|---------|
| "" | 2 | 2 | add `(` |
| "(" | 1 | 2 | add `(` or `)` |
| "((" | 0 | 2 | add `)` only |
| "(()" | 0 | 1 | add `)` only |
| "(())" | 0 | 0 | done → add to result |
| "()" | 1 | 1 | add `(` or `)` |
| "()()" | 0 | 0 | done → add to result |

Result: `["(())", "()()"]`

## 🐌 Brute Force
Generate all 2^(2n) sequences of `(` and `)`, then filter only valid ones.
- **Time:** O(2^(2n) × n)
- **Space:** O(2^(2n) × n)

## ⚡ Optimal
Backtracking with pruning: only build valid strings from the start using open/close counts.
- **Time:** O(4^n / sqrt(n)) — Catalan number count of valid strings
- **Space:** O(n) recursion depth

Steps:
1. Recursive function with `(current_string, open_count, close_count)`.
2. Base case: `len(current) == 2*n` → add to result.
3. If `open_count < n` → recurse adding `(`.
4. If `close_count < open_count` → recurse adding `)`.

## 🎤 How to Explain to the Interviewer
"We need all valid combinations of n pairs of parentheses. Brute-force generates all 2^(2n) strings and validates each — expensive. The insight with backtracking is we can build only valid strings from the start: we track how many open and close brackets we've placed. We can place `(` as long as we've used fewer than n opens, and `)` as long as we've placed fewer closes than opens — this prevents ever creating an invalid string. Time complexity is O(4^n / sqrt(n)), which matches the Catalan number count of valid sequences. Edge case: n=0 returns an empty list or `[""]` depending on the spec."

## 🔑 Pattern & Mnemonic
**Backtracking with validity constraints on open/close count**
Mnemonic: "Open when you have budget; close when you owe one."

## ⚠️ Pitfalls
- Allowing more closing brackets than opening at any point — creates invalid strings.
- Not resetting (backtracking) properly — use string building that naturally backtracks (passing new string vs mutating).
- n=0 edge case — check the expected output.
- Confusing "remaining" count vs "used" count — pick one model and stick to it.

## ✍️ Your turn
1. Write `generate(current, open, close, n, result)`.
2. Base case: `current.length == 2*n` → append to result.
3. If `open < n` → recurse with `current + "("`, `open+1`, `close`.
4. If `close < open` → recurse with `current + ")"`, `open`, `close+1`.
5. Dry-run `n=3` partial tree on paper — enumerate the first 3 valid strings.
