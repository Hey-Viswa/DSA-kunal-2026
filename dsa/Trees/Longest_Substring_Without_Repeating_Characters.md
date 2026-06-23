# Longest Substring Without Repeating Characters
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** Q041
> **Companies:** Microsoft
> **LeetCode:** [longest-substring-without-repeating-characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a string `s`, find the length of the longest substring without repeating characters.

## 🧠 Intuition & Visualization
Sliding window: maintain a window `[left, right]` where all characters are unique. Expand right; when a duplicate appears, shrink from left until the window is valid again.

Example: `s = "abcabcbb"`

| right | char | window | action | left | max_len |
|-------|------|--------|--------|------|---------|
| 0 | 'a' | "a" | add | 0 | 1 |
| 1 | 'b' | "ab" | add | 0 | 2 |
| 2 | 'c' | "abc" | add | 0 | 3 |
| 3 | 'a' | "abc" | 'a' seen at 0 → left=1 | 1 | 3 |
| 4 | 'b' | "bca" | 'b' seen at 1 → left=2 | 2 | 3 |
| 5 | 'c' | "cab" | 'c' seen at 2 → left=3 | 3 | 3 |
| 6 | 'b' | "abc" | 'b' seen at 4 → left=5 | 5 | 3 |
| 7 | 'b' | "b" | 'b' seen at 6 → left=7 | 7 | 3 |

Answer: 3

## 🐌 Brute Force
Check all O(n^2) substrings using a set to verify uniqueness of each.
- **Time:** O(n^2) or O(n^3)
- **Space:** O(min(n, charset))

## ⚡ Optimal
Sliding window with a HashMap storing the last seen index of each character.
- **Time:** O(n)
- **Space:** O(min(n, charset)) — at most 128 entries for ASCII

Steps:
1. HashMap `lastIndex`, `left = 0`, `maxLen = 0`.
2. For each `right` from 0 to n-1:
   - If `s[right]` is in map and `lastIndex[s[right]] >= left`, set `left = lastIndex[s[right]] + 1`.
   - Update `lastIndex[s[right]] = right`.
   - Update `maxLen = max(maxLen, right - left + 1)`.
3. Return `maxLen`.

## 🎤 How to Explain to the Interviewer
"We want the longest substring with all unique characters. Brute-force checks all O(n^2) substrings — too slow. The optimal approach is a sliding window: expand the right pointer and track each character's last seen index in a HashMap. When we encounter a repeated character, we jump the left pointer to just after the previous occurrence — this skips unnecessary steps compared to shrinking one at a time. We update max length at each step. O(n) time, O(1) space if charset is fixed (26 or 128). Edge cases: empty string returns 0, all-same characters (e.g., 'aaaa') returns 1."

## 🔑 Pattern & Mnemonic
**Sliding window + last-index HashMap**
Mnemonic: "Jump left past the duplicate — don't crawl."

## ⚠️ Pitfalls
- Updating `left` with `lastIndex[c] + 1` only when `lastIndex[c] >= left` — the old index might be outside the current window.
- Using a Set instead of a Map — Set requires iterating to shrink, Map allows O(1) jump.
- Not updating `lastIndex[c]` after checking — must update every time you visit.

## ✍️ Your turn
1. Create `HashMap<Character, Integer> map`, `left = 0`, `max = 0`.
2. For `right` in 0..n-1: check if `map.containsKey(s[right]) && map.get(s[right]) >= left`. If so, `left = map.get(s[right]) + 1`.
3. `map.put(s[right], right)`.
4. `max = Math.max(max, right - left + 1)`.
5. Dry-run `"pwwkew"` → expected 3 (`"wke"`).
