# Reverse String II
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q112
> **Companies:** Adobe
> **LeetCode:** [reverse-string-ii](https://leetcode.com/problems/reverse-string-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s` and integer `k`, reverse the first `k` characters for every `2k` characters in the string. If fewer than `k` characters remain from the current position, reverse all of them. If between `k` and `2k` characters remain, reverse only the first `k`.

## 🧠 Intuition & Visualization
Process the string in chunks of 2k. For each chunk starting at index i (i = 0, 2k, 4k, ...): reverse chars from i to min(i+k-1, end).

s = "abcdefg", k=2:

| chunk start | reverse range | result so far |
|-------------|--------------|---------------|
| i=0         | [0,1] "ab"→"ba" | "ba" + "cd" + ... |
| i=4         | [4,5] "ef"→"fe" | "bacd" + "fe" + "g" |

Final: "bacdfeg".

## 🐌 Brute Force
Same as optimal — there's one natural approach. Process every 2k block.

## ⚡ Optimal
**Chunked processing:**
1. Convert string to char array.
2. For i from 0 to n, step 2k: reverse chars from i to min(i+k-1, n-1) (inclusive).
3. Return string from char array.

**Time: O(n)** / **Space: O(n)** for char array.

## 🎤 How to Explain to the Interviewer
"I process the string in windows of size 2k. At each window starting at i, I reverse only the first k characters (from i to i+k-1), leaving the next k characters as-is. If the remaining characters are fewer than k, I reverse all remaining. The boundary condition uses min(i+k, n) as the exclusive end of the reverse. This is O(n) time since each character is visited at most once, O(n) space for the char array (strings are immutable in most languages). The logic fits in a simple loop with a two-pointer reverse subroutine."

## 🔑 Pattern & Mnemonic
**"Every 2k block: reverse first k"**. Mnemonic: *jump by 2k, flip first half — skip second half.*

## ⚠️ Pitfalls
- The end of the reverse is `min(i+k, n)` exclusive (or `min(i+k-1, n-1)` inclusive) — be consistent.
- The second k characters in each block are NOT reversed — they stay put.
- When fewer than k remain, reverse all remaining (not just k).
- Between k and 2k remaining: reverse exactly the first k, leave the rest.

## ✍️ Your turn
1. Convert s to char array.
2. For i = 0; i < n; i += 2k: reverse arr[i .. min(i+k, n)-1].
3. Return new String(arr).
5. Dry-run "abcdefg", k=2 in your notebook — trace each 2k window and what gets reversed.
