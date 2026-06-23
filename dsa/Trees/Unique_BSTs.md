# Unique BSTs
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `Trees` · **ID:** AP170
> **Companies:** Amazon, Google, Microsoft, Oracle, Towerresearchcapital
> **LeetCode:** [unique-binary-search-trees](https://leetcode.com/problems/unique-binary-search-trees/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer n, return the number of structurally unique BSTs that store values 1 to n. This is equivalent to counting all valid BST shapes for n nodes. (LeetCode 96 — Unique Binary Search Trees.)

## 🧠 Intuition & Visualization
The key insight: if you pick root `i` (1 ≤ i ≤ n), then the left subtree uses values 1..i-1 (i-1 nodes) and the right subtree uses i+1..n (n-i nodes). The number of unique BSTs with root `i` = `G(i-1) * G(n-i)`. Sum over all roots gives `G(n)` — this is the **Catalan number** formula.

**Dry run for n = 3:**

| Root picked | Left nodes | Right nodes | Count |
|-------------|-----------|------------|-------|
| 1 | 0 | 2 | G(0)*G(2) = 1*2 = 2 |
| 2 | 1 | 1 | G(1)*G(1) = 1*1 = 1 |
| 3 | 2 | 0 | G(2)*G(0) = 2*1 = 2 |
| **Total** | | | **5** |

DP table: G(0)=1, G(1)=1, G(2)=2, G(3)=5.

## 🐌 Brute Force
Recursive function `count(n)` summing `count(i-1) * count(n-i)` for each root i. Recomputes subproblems exponentially. **Time: O(3^n) / Space: O(n)** call stack.

## ⚡ Optimal
**DP (bottom-up) — Catalan number.**
- Allocate `dp[0..n]` with `dp[0]=1, dp[1]=1`.
- For each length `len` from 2 to n: `dp[len] = sum over i from 1 to len of dp[i-1]*dp[len-i]`.
- Return `dp[n]`.

**Time: O(n²) / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"The problem asks how many structurally distinct BSTs can hold values 1 through n. The brute force recurse on every possible root, but that recomputes the same subproblems. The insight is: if I fix root i, the left subtree has i-1 nodes and the right has n-i nodes, and those sub-counts are independent. So G(n) = sum of G(i-1)*G(n-i) for i from 1 to n — exactly the Catalan number recurrence. I build this bottom-up in O(n²) time and O(n) space, filling dp[0]=1 and dp[1]=1 first. Edge case: n=0 returns 1 by convention."

## 🔑 Pattern & Mnemonic
**Catalan number via DP.** Mnemonic: "Pick a root, split left/right, multiply shapes, sum all roots."

## ⚠️ Pitfalls
- Base case `G(0) = 1` (empty tree counts as one shape) — forgetting this breaks the recurrence.
- Confusing this with counting values vs. shapes (BST structure is what's counted).
- Off-by-one in the inner loop bounds.
- For large n, consider overflow (use long if n > ~19).

## ✍️ Your turn
1. Initialize dp array of size n+1 with dp[0]=dp[1]=1.
2. Outer loop: `len` from 2 to n.
3. Inner loop: root `i` from 1 to len; add `dp[i-1] * dp[len-i]` to `dp[len]`.
4. Return `dp[n]`.
5. Dry-run n=4 in your notebook: compute dp[2], dp[3], dp[4] step by step.
