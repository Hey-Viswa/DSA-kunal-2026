# Longest substring without repeating
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP015
> **Companies:** Amazon, Morganstanley
> **LeetCode:** [longest-substring-without-repeating-characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string s, find the length of the longest substring without repeating characters.

## 🧠 Intuition & Visualization
**Sliding Window + HashMap**: Maintain a window [l, r]. Expand r; when a duplicate is found, shrink from l until the duplicate is removed. A HashMap stores the last seen index of each character, allowing us to jump l directly past the duplicate.

s = "abcabcbb"

| r | char | map | l | window | len |
|---|------|-----|----|--------|-----|
| 0 | a | {a:0} | 0 | "a" | 1 |
| 1 | b | {a:0,b:1} | 0 | "ab" | 2 |
| 2 | c | {a:0,b:1,c:2} | 0 | "abc" | 3 |
| 3 | a | a seen at 0 ≥ l | 1 | "bca" | 3 |
| 4 | b | b seen at 1 ≥ l | 2 | "cab" | 3 |
| 5 | c | c seen at 2 ≥ l | 3 | "abc" | 3 |
| 6 | b | b seen at 4 ≥ l | 5 | "cb" | 2 |
| 7 | b | b seen at 6 ≥ l | 7 | "b" | 1 |

Answer: 3

## 🐌 Brute Force
Try every substring starting at each index. For each, use a set to check uniqueness. Return the longest valid one.
- **Time:** O(n²) or O(n³) · **Space:** O(min(n, alphabet))

## ⚡ Optimal
**Sliding Window with last-index map**:
- Map stores: `character → last seen index`.
- When `s[r]` is already in the map and its index >= l: jump `l = map[s[r]] + 1`.
- Always update `map[s[r]] = r` and `max_len = max(max_len, r - l + 1)`.
- **Time:** O(n) · **Space:** O(min(n, alphabet size))

## 🎤 How to Explain to the Interviewer
"We need the longest substring with all unique characters. Brute force tries all substrings in O(n²). The optimal approach uses a sliding window: left and right pointers define the current window. I store the last seen index of each character in a map. As I advance right, if the character was seen before and its last position is inside the current window, I jump left to one past that position — effectively removing the duplicate in O(1). I always update the max length. Time is O(n), space is O(alphabet size)."

## 🔑 Pattern & Mnemonic
**Sliding Window + Last-index HashMap** — expand right, jump left on collision.
Mnemonic: **JUMP** — store last index, Jump l past the duplicate.

## ⚠️ Pitfalls
- Only jump l forward, never backward: `l = max(l, map[s[r]] + 1)` — the map may hold stale indices from before the current window.
- Update the map AFTER checking — or update every time; both work but be consistent.
- Empty string edge case: return 0.
- Characters vs Unicode: for full Unicode, use a HashMap; for ASCII, a 128-size int array works.

## ✍️ Your turn
1. Initialize `map = {}`, `l = 0`, `max_len = 0`.
2. Loop r from 0 to n-1: if `s[r]` in map and `map[s[r]] >= l`: `l = map[s[r]] + 1`.
3. `map[s[r]] = r`. `max_len = max(max_len, r - l + 1)`.
4. Return `max_len`.
5. Dry-run "pwwkew" in your notebook, tracking map state and l at each step.
