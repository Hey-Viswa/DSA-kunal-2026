# Target Sum Subset
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP161
> **Companies:** Amazon, Google
> **LeetCode:** [target-sum](https://leetcode.com/problems/target-sum/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `nums` and an integer `target`, assign `+` or `-` to each number. Count the number of ways to build an expression that equals `target`. (This is LeetCode 494 — standard interview version.)

## 🧠 Intuition & Visualization
Let `P` = sum of positive subset, `N` = sum of negative subset.
- `P + N = sum`, `P - N = target`
- Solving: `P = (sum + target) / 2`

So the problem reduces to: **count subsets with sum = P** — classic subset-sum DP.

**Example:** `nums = [1,1,1,1,1], target = 3` → `sum=5, P=(5+3)/2=4`
Count subsets of `{1,1,1,1,1}` summing to 4.

| i\s | 0 | 1 | 2 | 3 | 4 |
|-----|---|---|---|---|---|
| 0 | 1 | 0 | 0 | 0 | 0 |
| +1 | 1 | 1 | 0 | 0 | 0 |
| +1 | 1 | 2 | 1 | 0 | 0 |
| +1 | 1 | 3 | 3 | 1 | 0 |
| +1 | 1 | 4 | 6 | 4 | 1 |
| +1 | 1 | 5 | 10| 10| 5 |

`dp[4] = 5` ways. ✓

## 🐌 Brute Force
DFS: at each position, branch into +/- choice. Count leaves that reach target.
- **Time:** O(2^n)
- **Space:** O(n) recursion

## ⚡ Optimal
**Subset Sum Count DP:**
1. If `(sum + target)` is odd or target > sum or target < -sum: return 0.
2. Let `S = (sum + target) / 2`.
3. `dp[S+1]` initialized to 0 except `dp[0] = 1`.
4. For each number `num`: iterate `j` from S down to `num`: `dp[j] += dp[j - num]`.
5. Return `dp[S]`.

- **Time:** O(n × S)
- **Space:** O(S)

## 🎤 How to Explain to the Interviewer
"I reduce this to a subset sum count problem. Splitting nums into positive and negative subsets: P - N = target and P + N = total sum. Solving gives P = (sum + target) / 2 — which must be a non-negative integer, otherwise return 0. Now I count subsets summing to P using 1D DP: dp[j] = number of subsets that sum to j. For each number, I update right-to-left to avoid reuse. Time O(n·S), space O(S). Edge case: negative target or odd (sum+target) → 0 ways."

## 🔑 Pattern & Mnemonic
**Target sum → subset sum count via math reduction.**
Mnemonic: "Split into P and N, solve for P = (sum+target)/2, count subsets."

## ⚠️ Pitfalls
- `(sum + target)` must be even and non-negative — check before proceeding.
- `|target| > sum` → impossible, return 0.
- Right-to-left iteration for 1D DP to ensure each element used at most once.
- dp[0] = 1 is crucial (empty subset sums to 0).

## ✍️ Your turn
1. Compute `total = sum(nums)`. Check edge cases.
2. Let `S = (total + target) / 2`.
3. Init `dp[S+1] = {0}`, `dp[0] = 1`.
4. For each num, reverse iterate: `dp[j] += dp[j-num]` for `j` from S to num.
5. Return `dp[S]`.
6. Dry-run `[1,1,1,1,1], target=3` in your notebook filling the 1D dp array after each number.
