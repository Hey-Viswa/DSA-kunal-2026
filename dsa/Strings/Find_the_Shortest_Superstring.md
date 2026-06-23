# Find the Shortest Superstring
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `Strings` · **ID:** Q055
> **Companies:** Google
> **LeetCode:** [find-the-shortest-superstring](https://leetcode.com/problems/find-the-shortest-superstring/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of strings `words`, find the shortest string that contains each string in `words` as a substring (words can overlap). Return any valid shortest superstring. `words` has at most 12 elements.

## 🧠 Intuition & Visualization
This is the **Hamiltonian Path** / **Traveling Salesman** variant with bitmask DP. The state is `dp[mask][i]` = minimum extra length to cover the subset represented by `mask`, ending at word `i`.

Pre-compute `overlap[i][j]` = maximum overlap when word j is appended after word i.

Example: words = ["alex", "loves", "leetcode"]
- overlap("alex", "loves") = 0
- overlap("loves", "leetcode") = 0
- But overlap("leetcode", "leet") = 4 (if "leet" were present)

| mask | last word | cost |
|------|-----------|------|
| 001 | 0 "alex" | 4 |
| 010 | 1 "loves" | 5 |
| 011 | 1 | 9 (alex→loves, no overlap) |
| ... | ... | ... |

**Time:** O(n² · 2ⁿ) · **Space:** O(n · 2ⁿ)

## 🐌 Brute Force
Try all permutations of words (n!), compute superstring length for each, pick minimum.
**Time:** O(n! · n) · **Space:** O(n)

## ⚡ Optimal
Bitmask DP (TSP-style):
1. Pre-compute `overlap[i][j]` for all pairs in O(n² · L).
2. `dp[mask][i]` = min total length of superstring covering `mask`, ending at word `i`.
3. Transitions: `dp[mask | (1<<j)][j] = min(dp[mask][i] + len(words[j]) - overlap[i][j])`.
4. Reconstruct path by storing `parent[mask][i]`.

**Time:** O(n² · 2ⁿ) · **Space:** O(n · 2ⁿ)

## 🎤 How to Explain to the Interviewer
"This is essentially the Traveling Salesman Problem on strings, where 'distance' between two strings is the non-overlapping suffix of the second when appended to the first. Since n ≤ 12, bitmask DP is feasible: dp[mask][i] stores the shortest superstring covering exactly the words in mask, ending at word i. I first precompute all pairwise overlaps, then fill dp bottom-up, and finally reconstruct the path. Time is O(n² · 2ⁿ), space O(n · 2ⁿ). Edge cases: a word that's a substring of another (overlap = full length of smaller), single word."

## 🔑 Pattern & Mnemonic
**Bitmask DP / TSP on strings with overlap precomputation.**
Mnemonic: "n≤12 + 'shortest combination' = bitmask DP over subsets."

## ⚠️ Pitfalls
- A word may already be a substring of another; its effective contribution is 0 extra characters.
- Reconstruction needs a `parent` table in addition to `dp`.
- Overlap computation: use suffix-of-i matching prefix-of-j (KMP or simple double loop for small n).
- Final answer: concatenate words in the order given by the reconstructed path.

## ✍️ Your turn
1. Precompute `overlap[i][j]` for all i≠j pairs.
2. Initialize `dp[(1<<i)][i] = len(words[i])` for each i.
3. For each mask from 1 to (1<<n)-1, for each last word i in mask, try all j not in mask.
4. Track `parent[mask][i]` for reconstruction.
5. Dry-run with 3 words ["a","b","c"] with no overlaps in your notebook.
