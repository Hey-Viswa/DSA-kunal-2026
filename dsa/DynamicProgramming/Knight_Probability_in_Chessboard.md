# Knight Probability in Chessboard
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** Q094
> **Companies:** GoldmanSachs
> **LeetCode:** [knight-probability-in-chessboard](https://leetcode.com/problems/knight-probability-in-chessboard/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an N×N chessboard, a knight starts at cell (r, c) and makes exactly k moves. Return the probability that after k moves the knight is still on the board. At each step, the knight picks uniformly at random from its (up to 8) legal moves.

## 🧠 Intuition & Visualization
Think in reverse (or forward): after each move, the probability of being on a cell distributes uniformly to its 8 neighbors. Use a 2-D DP table `dp[i][j]` = probability of being at (i, j) at the current step.

Dry run for N=3, k=2, start=(1,1):

| Step | Cell (1,1) prob | Board stays valid |
|------|-----------------|-------------------|
| 0    | 1.0             | knight at center  |
| 1    | sum from (1,1) spread to ≤8 neighbors, each gets 1/8 | some fall off |
| 2    | accumulate neighbors' contributions | sum all on-board probs |

At each step multiply by 1/8 per move; sum all on-board cells at end.

## 🐌 Brute Force
Recursive simulation: at each step branch into 8 moves, multiply probability by 1/8, prune off-board paths. Recursion tree of depth k, branching 8 → **Time: O(8^k)** / **Space: O(k)** (call stack). Absurd for large k.

## ⚡ Optimal
**2-D DP (iterative, single-layer rolling):**
- `dp[i][j]` = probability of being at (i,j) after t steps.
- Init: `dp[r][c] = 1.0`.
- For each of k steps, create `next[N][N] = 0`; for each cell (i,j), spread `dp[i][j]/8` to each of 8 knight-move destinations if in-bounds.
- Answer = sum of all `dp[i][j]` after k iterations.

**Time: O(k · N²)** / **Space: O(N²)** — two N×N arrays (current + next).

## 🎤 How to Explain to the Interviewer
"We have a knight starting at (r,c) on an N×N board making k random moves. I need the probability it stays on the board. Brute force recurses into 8 branches per step — exponential. The key insight is that probability distributes: instead of tracking paths, I track how much probability mass sits on each cell. I start with 1.0 at (r,c), then each step I spread each cell's mass equally to its ≤8 knight-move neighbors that are on-board. After k steps I sum the remaining mass. This is O(k·N²) time and O(N²) space — two rolling arrays. Edge case: if (r,c) is off the board, return 0."

## 🔑 Pattern & Mnemonic
**"Probability diffusion DP"** — spread mass across grid, discard off-board. Mnemonic: *each move dilutes by 1/8, keep what stays inside.*

## ⚠️ Pitfalls
- Off-by-one: ensure 0-indexed board bounds check `0 <= nr < N`.
- Don't accumulate into the same array you're reading — always use a separate `next` table.
- k=0 case: answer is 1.0 if (r,c) is on-board.
- Integer overflow not an issue (floats), but float precision: return as-is, don't round prematurely.

## ✍️ Your turn
1. Define 8 knight-move deltas as constant arrays.
2. Initialize `dp[r][c] = 1.0`, rest 0.
3. Loop k times: create `next[N][N]`, spread `dp[i][j]/8.0` to each valid neighbor.
4. Swap `dp = next`.
5. Sum all `dp[i][j]` and return.
- Dry-run: N=3, k=2, start=(1,1) in your notebook — trace step-by-step probability spread.
