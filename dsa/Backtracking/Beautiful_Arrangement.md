# Beautiful Arrangement
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** Q102
> **Companies:** GoldmanSachs
> **LeetCode:** [beautiful-arrangement](https://leetcode.com/problems/beautiful-arrangement/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Suppose you have `n` integers from 1 to n. A **beautiful arrangement** is a permutation where for every position i (1-indexed), either `perm[i]` is divisible by i, or i is divisible by `perm[i]`. Count how many such arrangements exist.

## 🧠 Intuition & Visualization
Place numbers 1..n into positions 1..n left-to-right using backtracking. At each position, try all unused numbers that satisfy the divisibility condition.

For n=2, position 1 can take 1 (1%1=0 ✓) or 2 (1%2≠0 but 2%1=0 ✓). Position 2 gets the remaining:

| pos 1 | pos 2 | valid? |
|-------|-------|--------|
| 1     | 2     | 2%2=0 ✓ → valid |
| 2     | 1     | 1%2≠0, 2%1=0 ✓ → valid |

Count = 2.

## 🐌 Brute Force
Generate all n! permutations, check each. **Time: O(n! · n)** / **Space: O(n)**. Fine only for very small n.

## ⚡ Optimal
**Backtracking with visited array:**
1. `backtrack(pos, visited, count)`: try placing each unvisited number `num` at position `pos`.
2. If `num % pos == 0 || pos % num == 0`: mark visited, recurse to pos+1, unmark.
3. Base case: pos > n → count++.

The pruning (divisibility check) makes this much faster than generating all permutations.

**Time: O(k)** where k << n! due to pruning / **Space: O(n)** for visited array + recursion stack.

## 🎤 How to Explain to the Interviewer
"I need to count permutations where each perm[i] satisfies divisibility with i. Backtracking fits naturally: I fill positions left-to-right, and at each position I only try numbers that satisfy the condition — this prunes the tree heavily. When I've placed all n numbers (base case), I increment the count. I use a visited boolean array to track used numbers. The divisibility check acts as a strong filter: for large i, only a few divisors qualify. Time is effectively much less than n! due to pruning, space is O(n). Edge case: n=1 always gives 1 arrangement."

## 🔑 Pattern & Mnemonic
**"Permutation backtracking with constraint pruning"**. Mnemonic: *at each slot, only valid numbers pass the gate — prune early, count completions.*

## ⚠️ Pitfalls
- Positions are 1-indexed in the problem but your array may be 0-indexed — be consistent.
- The divisibility check is symmetric but write both conditions: `num%pos==0 || pos%num==0`.
- Don't forget to unmark visited (backtrack step).
- n can be up to 15 — n! ≈ 1.3 trillion but pruning keeps it fast; don't skip backtracking.

## ✍️ Your turn
1. Initialize `visited[1..n] = false`, count = 0.
2. Call `backtrack(pos=1)`.
3. In backtrack: if pos > n, count++, return. For num 1..n: if not visited and divisibility holds, visit, recurse(pos+1), unvisit.
4. Return count.
5. Dry-run n=3 in your notebook — draw the recursion tree showing valid paths.
