# Egg Dropping
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** AP177
> **Companies:** Amazon, Deshaw, GoldmanSachs, Google, Hike, Makemytrip, Microsoft, Myntra, Oracle, Samsung, Vmware
> **LeetCode:** [super-egg-drop](https://leetcode.com/problems/super-egg-drop/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You have `k` eggs and `n` floors. Find the minimum number of trials (in the worst case) needed to determine the critical floor `f` (the highest floor from which an egg won't break). (LeetCode 887.)

## 🧠 Intuition & Visualization
**Key insight:** Instead of asking "what's the minimum trials for n floors?", flip it: "How many floors can I check with t trials and k eggs?"

With t trials and k eggs, I can check `f(t,k) = f(t-1,k-1) + f(t-1,k) + 1` floors:
- If egg breaks: I can check `f(t-1, k-1)` floors below.
- If egg doesn't break: I can check `f(t-1, k)` floors above.
- Plus the current floor itself.

**Dry run: k=2 eggs, n=10 floors:**

| t (trials) | k=1 eggs | k=2 eggs |
|------------|----------|----------|
| 1 | 1 | 1 |
| 2 | 2 | 3 |
| 3 | 3 | 6 |
| 4 | 4 | **10** |

Answer = 4 (first t where f(t,2) ≥ 10).

## 🐌 Brute Force
`dp[i][j]` = min trials for i floors and j eggs. For each floor x tried: `dp[i][j] = 1 + min over x of max(dp[x-1][j-1], dp[i-x][j])`. **Time: O(n²k) / Space: O(nk).**

## ⚡ Optimal
**Reverse DP — count reachable floors with t trials and k eggs.**
- `dp[t][e]` = max floors checkable with t trials and e eggs.
- Recurrence: `dp[t][e] = dp[t-1][e-1] + dp[t-1][e] + 1`.
- Increase t from 1 until `dp[t][k] >= n`; return t.

**Time: O(k * log n) since t grows logarithmically / Space: O(k)**

## 🎤 How to Explain to the Interviewer
"The naive DP tries every floor for each subproblem — O(n²k). The insight is to flip the question: instead of 'min trials for n floors', ask 'max floors I can definitely check with t trials and k eggs'. With each trial, if the egg breaks I have t-1 trials, k-1 eggs (check below); if it survives I have t-1 trials, k eggs (check above) — so total reachable floors doubles roughly with each trial. I increment t from 1 until dp[t][k] >= n. This runs in O(k * log n) time. Edge cases: k=1 requires n trials (linear scan); k>=log2(n) reduces to binary search."

## 🔑 Pattern & Mnemonic
**Flip DP: "how many floors with t trials?" not "how many trials for n floors?"** Mnemonic: "Eggs + trials = floors I can reach. Add until you cover all n."

## ⚠️ Pitfalls
- Not seeing the flipped formulation — the naive O(n²k) DP is correct but slow.
- Base cases: `dp[t][1] = t` (one egg = linear scan), `dp[1][e] = 1` (one trial = one floor).
- Forgetting the +1 in the recurrence (the current floor you're testing).
- k eggs ≥ log2(n) → binary search works, answer is ceil(log2(n+1)).

## ✍️ Your turn
1. Initialize `dp[1..maxT][1..k]`, `dp[t][1]=t` and `dp[1][e]=1`.
2. Increase `t` from 1; compute `dp[t][e] = dp[t-1][e-1] + dp[t-1][e] + 1` for each e.
3. Stop when `dp[t][k] >= n`; return `t`.
4. Only need a 1D array of size k+1 (rolling over trials).
5. Dry-run k=3, n=14 in your notebook: find minimum t.
