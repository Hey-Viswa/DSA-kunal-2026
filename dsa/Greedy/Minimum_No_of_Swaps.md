# Minimum No of Swaps
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Greedy` · **ID:** Q011
> **Companies:** Amazon
> **LeetCode:** [minimum-swaps-to-sort](https://www.geeksforgeeks.org/problems/minimum-swaps/) (GFG — no canonical LeetCode equivalent)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
*Canonical version: Minimum number of swaps to sort an array.* Given an array of n distinct integers, find the minimum number of swaps required to sort the array. A swap exchanges any two elements.

## 🧠 Intuition & Visualization
Think of the sorted array as the "destination positions" for each element. The unsorted array forms **cycles** in the permutation — if an element is not in its correct position, it belongs to a cycle of misplaced elements. A cycle of length `L` requires exactly `L - 1` swaps to fix.

**Example:** `arr = [4, 3, 2, 1]`

First, find where each element should go after sorting `[1, 2, 3, 4]`:

| Index | Value | Should be at index |
|-------|-------|--------------------|
| 0     | 4     | 3                  |
| 1     | 3     | 2                  |
| 2     | 2     | 1                  |
| 3     | 1     | 0                  |

Cycles: 0→3→0 (length 2, needs 1 swap), 1→2→1 (length 2, needs 1 swap). Total = 2 swaps.

## 🐌 Brute Force
Try all possible swaps using selection sort: find the minimum element, swap it to its correct position. Count swaps.
- **Time:** O(n²)  
- **Space:** O(1)

## ⚡ Optimal
**Cycle detection on permutation:**
1. Create a list of `(value, original_index)` pairs and sort by value to get target positions
2. Use a visited array, iterate through indices
3. For each unvisited index, follow the cycle (jump from index to its "correct" position), count cycle length L
4. Add `L - 1` to answer

- **Time:** O(n log n) — dominated by sorting  
- **Space:** O(n) — for the sorted pairs and visited array

## 🎤 How to Explain to the Interviewer
"We want the minimum swaps to sort an array. Selection sort does it naively in O(n²) swaps. The insight is: the sorted array defines a permutation, and every permutation decomposes into cycles. A cycle of length L needs exactly L-1 swaps to resolve. So I sort a copy of the array to find target positions, then trace cycles in the permutation graph. Total swaps = sum over all cycles of (cycle_length - 1) = n - number_of_cycles. Total time is O(n log n) for the sort, O(n) space. Edge cases: already-sorted array needs 0 swaps, array with all same elements (but problem usually says distinct)."

## 🔑 Pattern & Mnemonic
**Permutation cycle decomposition** — minimum swaps = n - (number of cycles in the permutation).

Mnemonic: *"Count cycles, not swaps. Each cycle costs (length - 1)."*

## ⚠️ Pitfalls
- Works only for arrays with **distinct** elements; duplicates need special handling
- Off-by-one: a cycle of length 1 (element already in place) costs 0 swaps
- Confusing index mapping: sort by value, the new index of element is its correct position
- Not marking visited nodes leads to counting cycles multiple times

## ✍️ Your turn
1. Create array of `(arr[i], i)` pairs; sort by value
2. Create `visited[]` of size n, initialized false
3. `swaps = 0`
4. For each index i: if not visited, trace the cycle → count length L, mark all as visited, add `L-1` to swaps
5. Dry-run `[4, 3, 2, 1]` in your notebook: draw the permutation arrows and identify cycles
