# Number of Substrings with 1s
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** Q038
> **Companies:** Microsoft
> **LeetCode:** [number-of-substrings-with-only-1s](https://leetcode.com/problems/number-of-substrings-with-only-1s/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a binary string `s` (consisting only of `'0'` and `'1'`), return the number of substrings that contain only `'1'`s. Since the answer may be large, return it modulo 10^9 + 7.

## 🧠 Intuition & Visualization
Count consecutive `1`s. For a run of `k` consecutive 1s, the number of substrings is `k*(k+1)/2` — because the run of length k contributes `1 + 2 + ... + k` substrings.

Example: `s = "0110111"`

| Segment | Consecutive 1s (k) | Substrings = k*(k+1)/2 |
|---------|-------------------|----------------------|
| "0" | 0 | 0 |
| "11" | 2 | 3 (1,1,11) |
| "0" | 0 | 0 |
| "111" | 3 | 6 (1,1,1,11,11,111) |

Total = 0 + 3 + 0 + 6 = **9**

Alternatively: maintain a running count of current 1s. When you see a `1`, increment count. Add count to answer (this captures all substrings ending at current position). When you see `0`, reset count to 0.

## 🐌 Brute Force
Check all O(n^2) substrings and verify if each contains only 1s.
- **Time:** O(n^2)
- **Space:** O(1)

## ⚡ Optimal
Running count trick: each new `1` extends all previous substrings of 1s plus forms a new one of length 1.
- **Time:** O(n)
- **Space:** O(1)

Steps:
1. `count = 0`, `result = 0`, `MOD = 1e9+7`.
2. For each character in `s`: if `'1'`, increment `count`, add `count` to `result`. If `'0'`, reset `count = 0`.
3. Return `result % MOD`.

## 🎤 How to Explain to the Interviewer
"We need to count all substrings containing only 1s. The brute-force checks all O(n^2) substrings. The optimal insight: when we see a `1` at position `i`, it extends all substrings of 1s ending at `i-1` by one, plus forms a new single-character substring. So if there are `k` consecutive 1s ending at the current position, there are `k` new valid substrings ending here. We maintain a running count and add it to the result at each step — O(n) time, O(1) space. Don't forget modulo 10^9+7 since the count can overflow."

## 🔑 Pattern & Mnemonic
**Running count of consecutive 1s — add count each step**
Mnemonic: "Each new 1 adds as many new substrings as the current run length."

## ⚠️ Pitfalls
- Forgetting to apply modulo — the answer can be very large.
- Resetting count on `'0'` but forgetting to NOT add to result in that branch.
- Not initializing count to 0 before the first character.
- Off by one when computing `k*(k+1)/2` if doing it segment-by-segment.

## ✍️ Your turn
1. Initialize `count = 0`, `ans = 0`, `MOD = 1_000_000_007`.
2. Iterate each char: if `'1'` → `count++`, `ans = (ans + count) % MOD`. If `'0'` → `count = 0`.
3. Return `ans`.
4. Dry-run `"111"` → expected 6 (substrings: "1","1","1","11","11","111").
5. Dry-run `"0"` → expected 0.
