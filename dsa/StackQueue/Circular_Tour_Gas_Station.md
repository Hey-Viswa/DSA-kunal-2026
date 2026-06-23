# Circular Tour Gas Station
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `StackQueue` · **ID:** AP079
> **Companies:** Amazon, GoldmanSachs, Ibm, Intuit, Microsoft
> **LeetCode:** [gas-station](https://leetcode.com/problems/gas-station/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
There are n gas stations arranged in a circle. `gas[i]` is the fuel at station i; `cost[i]` is the fuel needed to travel from station i to station i+1. Starting with an empty tank, find the index of the starting station from which you can complete the circuit. If impossible, return -1. The solution is guaranteed unique if it exists.

## 🧠 Intuition & Visualization
**Greedy key insight:** If total gas ≥ total cost, a solution always exists. Among valid solutions, the starting point is the first station after which the running surplus never goes negative.

`gas = [1,2,3,4,5]`, `cost = [3,4,5,1,2]`

| i | gas[i]-cost[i] | running surplus | action |
|---|----------------|-----------------|--------|
| 0 | -2 | -2 | surplus < 0, reset start=1, surplus=0 |
| 1 | -2 | -2 | surplus < 0, reset start=2, surplus=0 |
| 2 | -2 | -2 | surplus < 0, reset start=3, surplus=0 |
| 3 | +3 | +3 | ok |
| 4 | +3 | +6 | ok |

Total gas=15, total cost=15, so solution exists. Start = **3** ✓

## 🐌 Brute Force
Try each station as starting point; simulate the complete circuit.  
**Time:** O(n²) · **Space:** O(1)

## ⚡ Optimal
**One-pass greedy:**  
1. Compute `totalGas` and `totalCost`. If `totalGas < totalCost` → return -1.
2. Track `currGas = 0`, `startStation = 0`.
3. For each station i: `currGas += gas[i] - cost[i]`.
4. If `currGas < 0`: reset `startStation = i + 1`, `currGas = 0`.
5. Return `startStation`.  
**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"First, if total gas is less than total cost, the tour is impossible — return -1. Otherwise, a solution always exists. I find it greedily: I maintain a running fuel balance. Whenever the balance drops below 0, the current start station (and everything up to here) cannot be the valid start — because we ran out. So I reset the start to the next station and clear the balance. The station I'm left with at the end is the answer. This works because if we can complete the second portion but failed the first, starting from here gives enough 'credit' to handle the earlier deficit. O(n) time, O(1) space."

## 🔑 Pattern & Mnemonic
**Pattern:** Greedy — reset start when balance goes negative  
**Mnemonic:** "Run out of gas? The next station is your new starting hope — restart the counter there."

## ⚠️ Pitfalls
- Always check `totalGas >= totalCost` first; if not, no solution.
- Reset `currGas = 0` (not just `startStation`) when balance goes negative.
- Start index could be any valid station 0..n-1; don't assume it must be a surplus station.
- The greedy works because there's at most one valid starting point when a solution exists.

## ✍️ Your turn
1. Compute `totalGas = sum(gas)`, `totalCost = sum(cost)`. If `totalGas < totalCost` return -1.
2. `currGas = 0; startStation = 0;`
3. Loop `i` from 0 to n-1: `currGas += gas[i] - cost[i]`.
4. If `currGas < 0`: `startStation = i + 1; currGas = 0;`
5. Return `startStation`. Dry-run `gas=[2,3,4]`, `cost=[3,4,3]` in your notebook.
