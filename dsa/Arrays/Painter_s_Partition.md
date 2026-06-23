# Painter s Partition

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP030
> **Companies:** Unspecified
> **LeetCode:** [painter-s-partition](https://leetcode.com/problems/painter-s-partition/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given `n` boards of lengths `boards[]` and `k` painters, each painter paints contiguous boards, and takes 1 unit time per board-length unit. Assign boards to painters to minimize the maximum time any single painter takes. (This is the canonical "Book Allocation / Painter's Partition" problem — same as Allocate Minimum Pages.)

## 🧠 Intuition & Visualization

**Key insight:** The answer lies in a range `[max(boards), sum(boards)]`. Binary search on the answer (the maximum time allowed), and for each mid-value check: can we finish with at most k painters?

The check is greedy — keep assigning boards to the current painter; when the next board would exceed `mid`, give it to the next painter.

**Dry run:** boards = [10, 20, 30, 40], k = 2

| mid (time limit) | Painter 1 gets | Painter 2 gets | Painters used | Feasible? |
|-----------------|----------------|----------------|---------------|-----------|
| 50              | 10+20=30, then 30>50? No, 30+30=60>50 → stop at 20 | 30+40=70>50 → needs 3 | 3 | No |
| 60              | 10+20+30=60 ✓  | 40 ✓           | 2             | Yes ✓     |
| 55              | 10+20=30, +30=60>55 → stop | 30+40=70>55 → needs 3 | 3 | No |

Answer = 60.

## 🐌 Brute Force

Try every possible split of boards into k contiguous groups, compute the max sum per group, return the minimum of those maxima. **Time:** O(n^k) or O(n^(k-1)) with recursion · **Space:** O(k) recursion depth.

## ⚡ Optimal

**Binary Search on Answer**

- Search range: `lo = max(boards)`, `hi = sum(boards)`.
- For each `mid`, greedily count painters needed: traverse boards, accumulate; when adding next board exceeds `mid`, start new painter.
- If painters needed ≤ k → feasible → try smaller (move `hi = mid`); else move `lo = mid + 1`.
- Return `lo`.

**Time:** O(n log(sum)) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"The problem asks me to minimize the maximum workload assigned to any painter, where boards are painted in contiguous segments. The brute force tries all splits — too slow. The key insight is that the answer is monotonic: if time T is feasible, then T+1 is also feasible. So I binary search on T in the range [max board length, total length]. For each candidate T, I greedily check how many painters are needed — just scan left to right, accumulating lengths; when the next board would push past T, start a fresh painter. If painters needed is at most k, T is feasible and I try smaller. This runs in O(n log(sum)). Edge cases: k ≥ n means each painter gets at most one board, answer is max(boards)."

## 🔑 Pattern & Mnemonic

**Binary Search on Answer** — "Is it possible to finish in T time?" is a monotonic predicate. Mnemonic: **"Search the answer, check greedily."**

Same pattern as: Book Allocation, Aggressive Cows, Capacity to Ship Packages.

## ⚠️ Pitfalls

- `lo` must start at `max(boards)`, not 0 or 1 — a painter must take at least the longest board.
- Off-by-one in binary search: use `lo < hi` with `hi = mid` when feasible.
- When k ≥ n, each board goes to its own painter; answer is simply max(boards).
- Integer overflow: sum of boards can be large — use `long` if board values are big.

## ✍️ Your turn

1. Set `lo = max(boards)`, `hi = sum(boards)`.
2. Write a `isPossible(boards, k, mid)` function that greedily counts painters.
3. Binary search: while `lo < hi`, compute `mid = (lo + hi) / 2`; if possible, `hi = mid`; else `lo = mid + 1`.
4. Return `lo`.
5. Dry-run with boards = [10, 20, 30, 40], k = 2 in your notebook — trace each binary search step.
