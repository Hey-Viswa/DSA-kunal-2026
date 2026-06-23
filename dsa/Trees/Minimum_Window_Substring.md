# Minimum Window Substring

> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `SlidingWindow` · **ID:** Q091
> **Companies:** Amazon, Atlassian, Flipkart, GoldmanSachs, Google, Makemytrip, Microsoft, Streamoidtechnologies
> **LeetCode:** [minimum-window-substring](https://leetcode.com/problems/minimum-window-substring/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given strings `s` and `t`, return the minimum window substring of `s` that contains all characters of `t` (including duplicates). If no such window exists, return an empty string.

## 🧠 Intuition & Visualization

Sliding window: expand the right pointer to include needed characters; once all are covered, shrink from the left to minimize the window.

Track `need`: freq map for `t`. Track `have` (characters satisfied) vs `required` (distinct chars in t).

Example: `s = "ADOBECODEBANC"`, `t = "ABC"`

| window | have | required | valid? | action |
|--------|------|----------|--------|--------|
| "A" | 1 | 3 | no | expand |
| "ADOBEC" | 3 | 3 | yes | shrink → "DOBEC" |
| "DOBECODEBA" | 3 | 3 | yes | shrink → "BANC" |
| "BANC" | 3 | 3 | yes | min so far |

Answer: `"BANC"` (length 4).

## 🐌 Brute Force

- Check all O(n²) substrings of `s`, verify if they contain all chars of `t`.
- **Time:** O(n² * m) · **Space:** O(m)

## ⚡ Optimal

**Technique:** Sliding window + two frequency maps.

1. Build `need[char] = freq in t`. Count `required = distinct chars in t`.
2. `left=0, have=0, minLen=INF, result=""`.
3. For right from 0 to n-1:
   - Add `s[right]` to window map. If window[s[right]] == need[s[right]]`, increment `have`.
   - While `have == required`: update result if window is smaller; remove `s[left]`, if its count drops below need → decrement have; `left++`.
4. Return result.

**Time:** O(|s| + |t|) · **Space:** O(|s| + |t|)

## 🎤 How to Explain to the Interviewer

"I use a sliding window with two pointers. I need to cover all characters in t (with their frequencies). I expand the right pointer, adding characters to the window. When the window satisfies all required characters, I try to shrink from the left to find the minimum valid window. I track 'have' (number of characters whose window count meets their required count) vs 'required' (distinct chars in t). When have equals required, the window is valid — I record it and shrink. Total time is O(|s|+|t|)."

## 🔑 Pattern & Mnemonic

**Sliding window for minimum covering window**: "Expand right until valid, shrink left while valid, record minimum. 'have vs required' is the validity check."

## ⚠️ Pitfalls

- `have` tracks distinct character satisfaction, not total character count — increment only when window count EXACTLY reaches need (not beyond).
- Characters not in `t` still enter the window map but don't affect `have`.
- When shrinking, decrement `have` only if the character's count drops BELOW its need.
- If no valid window found, return `""` not `"-1"` or `null`.
- Handle case where `t` is longer than `s` — return `""` immediately.

## ✍️ Your turn

1. Build `need` map from `t`; compute `required = need.size()`.
2. Use `windowCount` map, `have=0`, `left=0`, `minLen=INF`, track `(minL, minR)`.
3. Expand right: update windowCount, check if have increases.
4. Shrink left while valid: update answer, update windowCount, check if have decreases.
5. Dry-run `s="ADOBECODEBANC"`, `t="ABC"` step by step in your notebook.
