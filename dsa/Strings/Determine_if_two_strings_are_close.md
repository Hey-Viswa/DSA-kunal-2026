# Determine if two strings are close
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Strings` · **ID:** Q116
> **Companies:** Adobe
> **LeetCode:** [determine-if-two-strings-are-close](https://leetcode.com/problems/determine-if-two-strings-are-close/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Two strings are "close" if you can obtain one from the other using these operations any number of times: (1) swap any two existing characters, or (2) transform every occurrence of one character into another existing character and vice versa. Return `true` if `word1` and `word2` are close.

## 🧠 Intuition & Visualization
Operation 1 (swap) means character order doesn't matter — only the **set of characters and their frequencies** matter. Operation 2 (swap two character types) means the **multiset of frequencies** must match, but not which character has which frequency.

So two strings are close iff:
1. Same length.
2. Same set of distinct characters (same keys in frequency map).
3. Same multiset of frequency values (sorted freq arrays are equal).

**Example:** `word1 = "cabbba"`, `word2 = "abbccc"`

| | a | b | c |
|-|---|---|---|
| word1 freq | 1 | 3 | 2 |
| word2 freq | 1 | 2 | 3 |

Same keys {a,b,c}. Sorted freqs: word1→[1,2,3], word2→[1,2,3]. Match! → `true`.

## 🐌 Brute Force
Enumerate all permutations of word1 and check if any matches word2 via the allowed operations — exponential, impractical. Even simulating operations is complex.

- **Time:** O(n!) effectively
- **Space:** O(n)

## ⚡ Optimal
**Frequency map comparison:**
1. Check lengths equal.
2. Build freq maps for both strings.
3. Check both have the same key set (same distinct characters).
4. Sort the freq value arrays from both maps; check they're equal.

- **Time:** O(n + 26 log 26) = O(n)
- **Space:** O(26) = O(1)

## 🎤 How to Explain to the Interviewer
"The two operations reduce to: swap means order doesn't matter so only frequencies count; type-swap means you can reassign which character gets which frequency count. So the strings are close iff they have the same set of characters AND the same multiset of frequencies. I build frequency arrays of size 26 for both, check the character sets match (no zero vs nonzero mismatch), then sort both frequency arrays and compare element by element. This is O(n) time and O(1) space since the alphabet is fixed at 26."

## 🔑 Pattern & Mnemonic
**Canonical form comparison** — reduce both strings to their frequency fingerprint.
Mnemonic: *"Same characters, same frequency bag → close."*

## ⚠️ Pitfalls
- Strings must have the same **set** of characters — `"abc"` and `"aab"` differ because one lacks c.
- Lengths must match — check early.
- Don't just sort and compare frequencies without checking character sets; `"aa"` (freq [2]) and `"bb"` (freq [2]) should return `false`.
- Off-by-one: frequency arrays are size 26 (indices 0–25).

## ✍️ Your turn
1. Return false immediately if lengths differ.
2. Build int[26] freq arrays for both strings.
3. Check: for every i, ensure (freq1[i]==0) == (freq2[i]==0) (same char set).
4. Sort both freq arrays; compare element by element.
5. Dry-run `"cabbba"` vs `"abbccc"` in your notebook verifying steps 2-4.
