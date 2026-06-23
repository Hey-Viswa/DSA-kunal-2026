# Nth Catalan
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP173
> **Companies:** Adobe, Apple, Oracle, Phonepe
> **LeetCode:** [nth-catalan](https://leetcode.com/problems/nth-catalan/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Compute the Nth Catalan number. C(n) = (1/(n+1)) * C(2n, n). Catalan numbers count many combinatorial structures: valid parenthesizations, unique BSTs with n nodes, mountain ranges, etc.

## 🧠 Intuition & Visualization
**Recurrence:** C(0)=1, C(1)=1, and C(n) = sum of C(i)*C(n-1-i) for i from 0 to n-1.

**DP table for n = 5:**

| n | 0 | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|---|
| C(n) | 1 | 1 | 2 | 5 | 14 | **42** |

C(2) = C(0)*C(1) + C(1)*C(0) = 2  
C(3) = C(0)*C(2) + C(1)*C(1) + C(2)*C(0) = 2+1+2 = 5  
C(4) = 1*5 + 1*2 + 2*1 + 5*1 = 14

## 🐌 Brute Force
Pure recursion: `catalan(n) = sum catalan(i)*catalan(n-1-i)`. Exponential overlap. **Time: O(3^n) / Space: O(n)** stack.

## ⚡ Optimal
**DP bottom-up.**
- Build array `cat[0..n]`, set `cat[0]=cat[1]=1`.
- For each `i` from 2 to n: `cat[i] = sum cat[j]*cat[i-1-j]` for j from 0 to i-1.
- Return `cat[n]`.

Alternatively, use the closed form: `C(n) = C(2n,n) / (n+1)` with BigInteger for large n.

**Time: O(n²) / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"The Nth Catalan number satisfies the recurrence C(n) = sum of C(i)*C(n-1-i) — this is the same sum as counting unique BSTs. The naive recursion recomputes overlapping sub-cases exponentially. I use bottom-up DP to compute C(0) through C(n) sequentially, each using previously stored values. Total time O(n²), space O(n). For very large n, the closed form C(2n,n)/(n+1) with BigInteger is efficient. Edge cases: C(0)=1, C(1)=1."

## 🔑 Pattern & Mnemonic
**Catalan = BST count = valid parentheses count.** Mnemonic: "Catalan splits: pick a pivot, multiply left × right shapes, sum all pivots."

## ⚠️ Pitfalls
- Not initializing both `cat[0]` and `cat[1]` to 1.
- Confusing Catalan(n) with Fibonacci(n) — totally different recurrence.
- Integer overflow for large n — use long or BigInteger.
- Inner loop must go from 0 to i-1 (not 0 to i).

## ✍️ Your turn
1. Allocate `cat[n+1]`; set `cat[0]=cat[1]=1`.
2. Outer loop i from 2 to n; inner loop j from 0 to i-1.
3. `cat[i] += cat[j] * cat[i-1-j]`.
4. Return `cat[n]`.
5. Dry-run n=4 in your notebook: verify cat[4] = 14.
