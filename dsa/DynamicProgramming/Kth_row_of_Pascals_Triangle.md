# Kth row of Pascals Triangle
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `DynamicProgramming` · **ID:** Q044
> **Companies:** Google
> **LeetCode:** [pascals-triangle-ii](https://leetcode.com/problems/pascals-triangle-ii/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer `rowIndex` (0-indexed), return the `rowIndex`-th row of Pascal's triangle. The row has `rowIndex + 1` elements. Optimize for O(rowIndex) space.

## 🧠 Intuition & Visualization
Each element in a row is the sum of the two elements above it. Row 0: `[1]`, Row 1: `[1,1]`, Row 2: `[1,2,1]`, etc.

Key insight for in-place update: update from right to left so the current element uses the previous row's values.

| Row | Values |
|-----|--------|
| 0 | [1] |
| 1 | [1, 1] |
| 2 | [1, 2, 1] |
| 3 | [1, 3, 3, 1] |
| 4 | [1, 4, 6, 4, 1] |

In-place update for row 3 from row 2 `[1,2,1,0]` (updating right to left):
- index 3: row[3] = row[2]+row[3] = 1+0 = 1
- index 2: row[2] = row[1]+row[2] = 2+1 = 3
- index 1: row[1] = row[0]+row[1] = 1+2 = 3
- index 0: stays 1

Result: `[1,3,3,1]`

## 🐌 Brute Force
Build all rows from 0 to `rowIndex`, return the last row.
- **Time:** O(rowIndex^2)
- **Space:** O(rowIndex^2) for all rows

## ⚡ Optimal
Use a single array of size `rowIndex+1`, update in-place from right to left.
- **Time:** O(rowIndex^2)
- **Space:** O(rowIndex) — only one row stored

Steps:
1. Initialize `row = [1, 0, 0, ..., 0]` of size `rowIndex+1`.
2. For each row `i` from 1 to rowIndex: update `row[j] = row[j] + row[j-1]` for j from i down to 1.
3. Return `row`.

Alternative: use the combinatorial formula `C(n, k) = C(n, k-1) * (n-k+1) / k` to compute each element in O(1).

## 🎤 How to Explain to the Interviewer
"Pascal's triangle row k has elements that are binomial coefficients C(k, 0) to C(k, k). The brute-force builds all rows using the recurrence `row[j] = prev[j] + prev[j-1]` — O(k^2) time and space. For O(k) space, I use a single array and update from right to left — each position depends on its current value and the one to its left, so updating right-to-left prevents overwriting values we still need. Time remains O(k^2) but space is now O(k). An even cleaner O(k) time solution computes each element using the multiplicative formula for binomial coefficients. Edge case: row 0 returns [1]."

## 🔑 Pattern & Mnemonic
**In-place Pascal update: right-to-left to avoid using updated values**
Mnemonic: "Update backwards — don't look at what you just changed."

## ⚠️ Pitfalls
- Updating left-to-right would overwrite values needed for computing right elements.
- `rowIndex` is 0-indexed — row 0 is `[1]`, not row 1.
- Integer overflow for large rowIndex when using the combinatorial formula — use `long`.

## ✍️ Your turn
1. Create `int[] row = new int[rowIndex+1]`, set `row[0] = 1`.
2. For `i` from 1 to rowIndex: for `j` from i down to 1: `row[j] += row[j-1]`.
3. Return `row`.
4. Dry-run rowIndex=4 in your notebook showing array state after each iteration i=1,2,3,4.
5. Bonus: compute row using binomial coefficient formula and verify result matches.
