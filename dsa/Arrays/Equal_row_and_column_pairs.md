# Equal row and column pairs
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q127
> **Companies:** Adobe
> **LeetCode:** [equal-row-and-column-pairs](https://leetcode.com/problems/equal-row-and-column-pairs/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `n x n` integer matrix `grid`, return the number of pairs `(r, c)` such that row `r` and column `c` are equal (same sequence of values from top-to-bottom in the column equals left-to-right in the row).

## 🧠 Intuition & Visualization
Convert each row to a string (or list key) and store counts in a HashMap. Then for each column, generate its key and look up how many rows match.

**Example:** `grid = [[3,2,1],[1,7,6],[2,7,7]]`

Rows as keys:
| Row | Key |
|-----|-----|
| 0 | "3,2,1" |
| 1 | "1,7,6" |
| 2 | "2,7,7" |

Columns as keys:
| Col | Key | Row matches |
|-----|-----|-------------|
| 0 | "3,1,2" | 0 |
| 1 | "2,7,7" | 1 (row 2!) |
| 2 | "1,6,7" | 0 |

Answer: **1**.

## 🐌 Brute Force
For every row, compare it with every column element by element. O(n³) total.

- **Time:** O(n³)
- **Space:** O(1)

## ⚡ Optimal
**HashMap with row keys:**
1. Build `rowCount` map: for each row, key = `Arrays.toString(row)`, increment count.
2. For each column c, build key from `grid[0][c], grid[1][c], ..., grid[n-1][c]`.
3. `ans += rowCount.getOrDefault(colKey, 0)`.
4. Return `ans`.

- **Time:** O(n²) — O(n) per row/col, n rows + n cols
- **Space:** O(n²) for keys in map

## 🎤 How to Explain to the Interviewer
"I serialize each row into a string key and store the count of identical rows in a HashMap. Then I construct the string key for each column (reading top to bottom) and look up how many rows match that key. Each matching (row, col) pair contributes to the answer. Total time is O(n²) for generating all keys and O(n) per column/row comparison built into string hashing. Space is O(n²) for the row keys."

## 🔑 Pattern & Mnemonic
**Serialize + HashMap count** — converting sequences to comparable keys.
Mnemonic: *"Rows into the map, columns come to check."*

## ⚠️ Pitfalls
- Use a delimiter in the key to avoid false matches: `[1,2]` vs `[12]` → use `"1,2"` not `"12"`.
- Java's `Arrays.toString()` includes brackets and commas — fine as long as consistent.
- For columns, manually build the string by iterating `grid[0][c]` to `grid[n-1][c]`.
- A row can match multiple columns and vice versa — multiplied counting is correct.

## ✍️ Your turn
1. Build HashMap: key=Arrays.toString(grid[r]), increment count per row.
2. For each column c, build colKey by iterating rows.
3. Add rowCount.getOrDefault(colKey, 0) to answer.
4. Return answer.
5. Dry-run the 3×3 example above in your notebook.
