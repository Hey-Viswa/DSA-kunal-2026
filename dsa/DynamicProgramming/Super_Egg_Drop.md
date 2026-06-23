# Super Egg Drop
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `DynamicProgramming` · **ID:** Q109
> **Companies:** GoldmanSachs
> **LeetCode:** [super-egg-drop](https://leetcode.com/problems/super-egg-drop/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
You have `k` eggs and a building of `n` floors. You want to determine the critical floor `f` (0 ≤ f ≤ n) such that any egg dropped from floor > f breaks, and from floor ≤ f doesn't. Find the minimum number of moves in the worst case to determine f.

## 🧠 Intuition & Visualization
Classic DP but standard `dp[eggs][floors]` is O(kn²) — TLE. The key insight for O(k·n·log n) or O(kn): **invert the problem**. Let `dp[m][k]` = maximum number of floors we can check with `m` moves and `k` eggs.

When we drop from a floor:
- If egg breaks: we can check `dp[m-1][k-1]` floors below.
- If egg survives: we can check `dp[m-1][k]` floors above.
- Total floors checkable: `dp[m][k] = dp[m-1][k-1] + dp[m-1][k] + 1`.

| m \ k | 1 | 2 | 3 |
|-------|---|---|---|
| 0     | 0 | 0 | 0 |
| 1     | 1 | 1 | 1 |
| 2     | 2 | 3 | 3 |
| 3     | 3 | 6 | 7 |
| 4     | 4 | 10| 14|

Find minimum m such that dp[m][k] >= n.

## 🐌 Brute Force
`dp[e][f]` = min moves to check f floors with e eggs. For each floor x tried: worst case = 1 + max(dp[e-1][x-1], dp[e][f-x]). Binary search on x. **Time: O(kn log n)** / **Space: O(kn)**. Acceptable but the inverted DP is cleaner.

## ⚡ Optimal
**Inverted DP:**
- `dp[m][k]` = max floors checkable in m moves with k eggs.
- Recurrence: `dp[m][k] = dp[m-1][k-1] + dp[m-1][k] + 1`.
- Find smallest m where `dp[m][k] >= n`.

**Time: O(k·log n)** — m goes up to log n, k given / **Space: O(k)** (only need previous row).

## 🎤 How to Explain to the Interviewer
"The standard DP is O(kn²) — TLE. The key insight is to flip the question: instead of 'min moves for n floors with k eggs,' ask 'max floors I can check in m moves with k eggs.' If I drop an egg: if it breaks, I gain dp[m-1][k-1] floors below; if it survives, dp[m-1][k] floors above — plus the current floor. So dp[m][k] = dp[m-1][k-1] + dp[m-1][k] + 1. I increment m until dp[m][k] ≥ n. This is O(k log n) time. Edge: k=1 needs n moves (check each floor linearly); k≥log₂n can do binary search."

## 🔑 Pattern & Mnemonic
**"Invert DP — ask max floors for m moves, not min moves for n floors"**. Mnemonic: *flip the variable you optimize over when direct DP is too slow.*

## ⚠️ Pitfalls
- The standard dp[e][f] with O(kn log n) binary search approach is also accepted — know both.
- dp[m][k] grows quickly — if k >= log₂n, answer is ceil(log₂n).
- Base cases: dp[0][*]=0, dp[*][0]=0, dp[1][k]=1 for k≥1, dp[m][1]=m.
- Don't confuse k eggs with k moves.

## ✍️ Your turn
1. Initialize dp[0..n][0..k] = 0 (or use 1-D array).
2. For m from 1 to n: dp[m][j] = dp[m-1][j-1] + dp[m-1][j] + 1 for each egg count j.
3. If dp[m][k] >= n: return m.
4. Return m (should always find within n moves).
5. Dry-run k=2, n=6 in your notebook — build the inverted DP table.
