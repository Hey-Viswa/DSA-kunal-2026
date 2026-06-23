# Valid Parenthesis
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `StackQueue` · **ID:** AP071
> **Companies:** Amazon, Google, Ibm, Intuit, Jpmorgan, Linkedin, Meta, Tcs, Visa
> **LeetCode:** [valid-parenthesis-string](https://leetcode.com/problems/valid-parenthesis-string/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Note: this card covers LeetCode 678 — Valid Parenthesis String. Given a string containing `(`, `)`, and `*` (where `*` can be `(`, `)`, or empty string), determine if the string is valid.

## 🧠 Intuition & Visualization
Track the range of possible open parenthesis counts: `[lo, hi]` where `lo` is the minimum and `hi` is the maximum number of unmatched `(` we could have.

| char | lo | hi | Rule |
|------|----|----|------|
| `(` | lo+1 | hi+1 | must add one open |
| `)` | max(lo-1,0) | hi-1 | close one open |
| `*` | max(lo-1,0) | hi+1 | wildcard |

If `hi < 0` at any point → impossible (too many `)`) → return false.  
At end, `lo == 0` → valid (minimum possible unmatched opens is 0).

Walk through `"(*)"`:

| i | c | lo | hi |
|---|---|----|----|
| 0 | ( | 1 | 1 |
| 1 | * | 0 | 2 |
| 2 | ) | 0 | 1 |

`lo==0` at end → valid ✓

## 🐌 Brute Force
Try all 3^k substitutions for each `*` and check if any yields a valid string.  
**Time:** O(3^k × n) · **Space:** O(n) recursion

## ⚡ Optimal
**Greedy range [lo, hi]**  
- Maintain `lo` (min possible open count) and `hi` (max possible open count).
- Iterate through each character and update lo/hi per the rules above.
- If `hi < 0` at any point → return false.
- After full traversal: return `lo == 0`.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The `*` wildcard makes this tricky. I use a greedy approach tracking the range of possible unmatched open-parens counts as `[lo, hi]`. For `(`, both bounds increase. For `)`, both decrease. For `*`, lo decreases and hi increases since `*` can be anything. `lo` is always clamped to 0 — we can't have negative open count. If `hi` drops below 0, we have too many unmatched closing parens and return false. At the end, a valid string needs `lo == 0`. O(n) time, O(1) space."

## 🔑 Pattern & Mnemonic
**Pattern:** Greedy range tracking for wildcard matching  
**Mnemonic:** "Track [min, max] open count — if max goes negative, impossible; if min is 0 at end, valid."

## ⚠️ Pitfalls
- `lo` must be clamped at 0: `lo = max(lo-1, 0)` — negative open count is impossible.
- Check `hi < 0` early exit, not just at the end.
- Final condition is `lo == 0`, not `lo == hi` or `hi == 0`.
- Don't confuse with LeetCode 20 (Valid Parentheses without wildcards) which is simpler stack-only.

## ✍️ Your turn
1. Initialize `lo = 0`, `hi = 0`.
2. For each char in string: update lo and hi per the three cases above.
3. After each update, if `hi < 0` return false.
4. Clamp `lo = Math.max(lo, 0)`.
5. Return `lo == 0`. Dry-run `"(*)("` and `"(**)"` in your notebook.
