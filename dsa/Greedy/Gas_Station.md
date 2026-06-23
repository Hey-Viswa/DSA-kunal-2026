# Gas Station

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Greedy` · **ID:** Q090
> **Companies:** GoldmanSachs
> **LeetCode:** [gas-station](https://leetcode.com/problems/gas-station/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

There are `n` gas stations on a circular route. `gas[i]` is gas available at station `i`; `cost[i]` is gas needed to travel to station `i+1`. Starting with an empty tank, find the starting station index from which you can complete the circuit. If no solution exists, return -1. (Guaranteed unique answer if it exists.)

## 🧠 Intuition & Visualization

Key insight 1: If total gas >= total cost, a solution always exists.
Key insight 2: Greedy — scan left to right tracking running sum (`tank`). When tank goes negative, we can't start from any station up to and including the current one; reset start to next station and reset tank to 0.

Example: `gas=[1,2,3,4,5]`, `cost=[3,4,5,1,2]`

| i | net[i]=gas-cost | tank | start |
|---|-----------------|------|-------|
| 0 | -2 | -2 < 0 → reset | 1, tank=0 |
| 1 | -2 | -2 < 0 → reset | 2, tank=0 |
| 2 | -2 | -2 < 0 → reset | 3, tank=0 |
| 3 | 3 | 3 | 3 |
| 4 | 3 | 6 | 3 |

Total gas = 15, total cost = 15 → solution exists → return start = **3**.

## 🐌 Brute Force

- Try each station as start, simulate the full circuit.
- **Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal

**Technique:** Greedy one-pass.

1. Compute `totalGas = sum(gas)`, `totalCost = sum(cost)`. If `totalGas < totalCost`, return -1.
2. `tank = 0`, `start = 0`.
3. For each `i` from 0 to n-1:
   - `tank += gas[i] - cost[i]`.
   - If `tank < 0`: set `start = i+1`, reset `tank = 0`.
4. Return `start`.

**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"If total gas is less than total cost, no solution exists — return -1 immediately. Otherwise, a unique solution is guaranteed. I use a greedy one-pass: track the running fuel balance. When the balance goes negative, the current candidate starting station doesn't work, and neither does any station before it — because they all failed to sustain the journey to here. So I reset the candidate to the next station and clear the balance. At the end, this candidate is the answer. One pass, O(n) time, O(1) space."

## 🔑 Pattern & Mnemonic

**Greedy reset on negative balance**: "When tank hits negative, skip all stations up to here — none can be the start. Try next."

## ⚠️ Pitfalls

- Must check total feasibility first (totalGas vs totalCost) before trusting the greedy.
- The reset logic: `start = i + 1`, not `i` (we discard station i as well).
- There's always exactly one answer if feasible (guaranteed by problem) — no need to verify.
- Don't simulate the full wrap-around; the one-pass greedy handles it.

## ✍️ Your turn

1. Compute total gas and cost sums; return -1 if gas < cost.
2. Init `tank=0, start=0`.
3. Loop: `tank += gas[i]-cost[i]`; if `tank < 0` → `start = i+1, tank = 0`.
4. Return `start`.
5. Dry-run `gas=[2,3,4]`, `cost=[3,4,3]` in your notebook — trace each step.
