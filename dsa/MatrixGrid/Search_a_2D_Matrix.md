# Search a 2D Matrix
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** Q121
> **Companies:** Adobe, Unspecified
> **LeetCode:** [search-a-2d-matrix](https://leetcode.com/problems/search-a-2d-matrix/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `m x n` matrix where each row is sorted left to right and the first element of each row is greater than the last element of the previous row, determine if a target integer exists in the matrix. Must run in O(log(m×n)) time.

## 🧠 Intuition & Visualization
The matrix is essentially a sorted 1D array laid row by row. Map virtual 1D index `mid` to row = `mid / n`, col = `mid % n`. Then do standard binary search.

**Example:** Matrix 3×4, target = 3:
```
 1  3  5  7
10 11 16 20
23 30 34 60
```

Binary search: lo=0, hi=11

| Step | lo | hi | mid | matrix[mid/4][mid%4] | vs 3 |
|------|----|----|-----|----------------------|------|
| 1 | 0 | 11 | 5 | matrix[1][1]=11 | >3 → hi=4 |
| 2 | 0 | 4 | 2 | matrix[0][2]=5 | >3 → hi=1 |
| 3 | 0 | 1 | 0 | matrix[0][0]=1 | <3 → lo=1 |
| 4 | 1 | 1 | 1 | matrix[0][1]=3 | ==3 → true |

## 🐌 Brute Force
Linear scan every element.
- **Time:** O(m×n)
- **Space:** O(1)

## ⚡ Optimal
**Binary search treating matrix as flat sorted array:**
1. lo=0, hi = m×n - 1.
2. While lo <= hi: mid = (lo+hi)/2; get `val = matrix[mid/n][mid%n]`.
3. If val == target return true; if val < target lo = mid+1; else hi = mid-1.
4. Return false.

- **Time:** O(log(m×n))
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The key property — each row is sorted and the last element of row i is less than the first element of row i+1 — means the entire matrix is one sorted sequence. I can treat it as a 1D sorted array of m×n elements and run standard binary search. I map the virtual index `mid` to row `mid/n` and column `mid%n`. This gives O(log(m×n)) time and O(1) space. Note: LeetCode 74 has this strictly sorted property; LeetCode 240 is a different variant where rows/columns are separately sorted."

## 🔑 Pattern & Mnemonic
**Flatten matrix → binary search** — the strict row-ordering is the key enabling condition.
Mnemonic: *"Matrix as tape → binary search on virtual index."*

## ⚠️ Pitfalls
- This only works for LC74's strict property (not LC240 where rows are sorted but the last element isn't < next row's first).
- Integer overflow: use `lo + (hi - lo) / 2` for mid.
- `n` is the number of columns, not rows — be careful with m vs n.
- Matrix might be 1×1 — handle gracefully (binary search still works).

## ✍️ Your turn
1. Set lo=0, hi=m*n-1.
2. Binary search loop: compute mid, get matrix[mid/n][mid%n].
3. Three-way compare: equal/less/greater.
4. Return false after loop.
5. Dry-run target=3 in the example above in your notebook.
