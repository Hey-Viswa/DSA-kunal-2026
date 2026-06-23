# Shortest Distance to a Character
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q098
> **Companies:** GoldmanSachs
> **LeetCode:** [shortest-distance-to-a-character](https://leetcode.com/problems/shortest-distance-to-a-character/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s` and a character `c` that is guaranteed to appear in `s`, return an integer array where `ans[i]` is the shortest distance from index `i` to any occurrence of `c` in `s`.

## 🧠 Intuition & Visualization
Two-pass approach: left-to-right propagates the distance from the most recent `c` seen so far; right-to-left propagates from the next `c`. Take the min of both passes.

s = "loveleetcode", c = 'e'

| idx | 0 | 1 | 2 | 3 | 4 | 5 | 6 | 7 | 8 | 9 | 10 | 11 |
|-----|---|---|---|---|---|---|---|---|---|---|----|----|
| char | l | o | v | e | l | e | e | t | c | o | d  | e  |
| L→R | ∞ | ∞ | ∞ | 0 | 1 | 0 | 0 | 1 | 2 | 3 | 4  | 0  |
| R←L | 3 | 2 | 1 | 0 | 1 | 0 | 0 | 1 | 2 | 3 | 1  | 0  |
| min | 3 | 2 | 1 | 0 | 1 | 0 | 0 | 1 | 2 | 3 | 1  | 0  |

## 🐌 Brute Force
For each index i, scan all positions of c and take minimum distance. **Time: O(n·m)** where m = occurrences of c. **Space: O(1)** extra. Fine for small inputs but O(n²) worst case.

## ⚡ Optimal
**Two-pass linear scan:**
1. Left pass: track `prev = -INF`. For each i, if s[i]==c set prev=i; ans[i] = i - prev.
2. Right pass: track `next = +INF`. For each i right-to-left, if s[i]==c set next=i; ans[i] = min(ans[i], next - i).

**Time: O(n)** / **Space: O(n)** for output array.

## 🎤 How to Explain to the Interviewer
"For each position I need the nearest occurrence of c — either to its left or right. I do two passes: left-to-right I track the last seen position of c; right-to-left I track the next position. Each pass gives a partial answer, and I take the element-wise minimum. This is O(n) time and O(n) space for the output. The problem guarantees c exists in s so I never have an undefined state. Edge case: if c only appears at one position, the pass without a c on one side gives INF which gets overridden by the other pass."

## 🔑 Pattern & Mnemonic
**"Two-pass propagation"** — distances from nearest occurrence left and right. Mnemonic: *look left, look right, take the closer one.*

## ⚠️ Pitfalls
- Initialize the "unreached" direction with very large values, not 0.
- The first pass from left may have large values at the start (no c seen yet) — the right pass corrects them.
- `c` is a char, not a string — compare correctly.
- Result should be non-negative; `i - prev` and `next - i` are always ≥ 0.

## ✍️ Your turn
1. Create ans array of size n.
2. Left pass: prev = -n (or -INF), scan left to right.
3. Right pass: next = 2n (or +INF), scan right to left, take min.
4. Return ans.
5. Dry-run s="aaba", c='b' in your notebook — verify both passes.
