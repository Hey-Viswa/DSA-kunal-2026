# Rod Cutting
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP176
> **Companies:** Amazon, Apple, Microsoft, Ola, Salesforce
> **LeetCode:** [rod-cutting](https://leetcode.com/problems/rod-cutting/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a rod of length `n` and an array `prices[]` where `prices[i]` is the price of a rod of length `i+1`, find the maximum revenue obtainable by cutting the rod into pieces and selling them. (Classic CLRS problem; GFG variant; similar to Unbounded Knapsack.)

## 🧠 Intuition & Visualization
This is **Unbounded Knapsack** — each length piece can be used unlimited times.

Let `dp[i]` = max revenue from a rod of length `i`.  
`dp[i] = max over j from 1 to i of (prices[j-1] + dp[i-j])`.

**Dry run: n=4, prices=[2,5,7,8]**

| Length | 1→$2 | 2→$5 | 3→$7 | 4→$8 |
|--------|------|------|------|------|
| dp[0] | 0 | | | |
| dp[1] | max(2+dp[0])=2 | | | |
| dp[2] | max(2+2, 5+0)=5 | | | |
| dp[3] | max(2+5, 5+2, 7+0)=7 | | | |
| dp[4] | max(2+7, 5+5, 7+2, 8+0)=**10** | | | |

Best: two pieces of length 2 ($5+$5=10).

## 🐌 Brute Force
Recursively try every cut position for each sub-rod. **Time: O(2^n) / Space: O(n)** stack.

## ⚡ Optimal
**1D DP (Unbounded Knapsack style).**
- Allocate `dp[0..n]`, `dp[0]=0`.
- For each `len` from 1 to n: iterate cut `j` from 1 to len; `dp[len] = max(dp[len], prices[j-1] + dp[len-j])`.
- Return `dp[n]`.

**Time: O(n²) / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"Rod cutting is a textbook Unbounded Knapsack: we have a rod of length n, and pieces of any length 1 to n can be reused unlimited times. I build a 1D dp array where dp[i] is the max revenue for a rod of length i. For each length, I try every possible first cut and take the best. The inner loop runs over all cut positions. Total time O(n²), space O(n). Edge case: if no prices array is given as circular (prices[i] for length i+1), map carefully — a cut of length j gives prices[j-1]."

## 🔑 Pattern & Mnemonic
**Rod Cutting = Unbounded Knapsack on lengths.** Mnemonic: "Try every first cut, let DP handle the rest."

## ⚠️ Pitfalls
- 0-indexed vs 1-indexed: `prices[j-1]` is the price for a piece of length `j`.
- Forgetting `dp[0]=0` (no rod = no revenue).
- Confusing with 0/1 Knapsack — here each piece length can be reused.
- Negative prices aren't typical but if prices can be 0 for some lengths, don't assume any cut is profitable.

## ✍️ Your turn
1. Initialize `dp[0..n]` = 0.
2. Outer loop `len` from 1 to n.
3. Inner loop `j` from 1 to len: `dp[len] = max(dp[len], prices[j-1] + dp[len-j])`.
4. Return `dp[n]`.
5. Dry-run n=5, prices=[2,5,7,8,10] in your notebook; compute dp[1] through dp[5].
