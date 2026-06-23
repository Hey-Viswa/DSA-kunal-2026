# Word Search
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Backtracking` · **ID:** Q048
> **Companies:** GoldmanSachs, Google, Ola
> **LeetCode:** [word-search](https://leetcode.com/problems/word-search/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `m x n` grid of characters and a string `word`, return `true` if the word exists in the grid. The word must be constructed from letters of sequentially adjacent cells (horizontally or vertically), and the same cell cannot be used more than once.

## 🧠 Intuition & Visualization
DFS + backtracking: for each cell matching `word[0]`, start a DFS. At each step, check if the current cell matches the current character, then explore all 4 neighbors for the next character. Mark cells as visited to avoid reuse.

Example: board with "ABCCED", word = "ABCCED"

```
A B C E
S F C S
A D E E
```

| Step | Position | Char matched | Path |
|------|----------|-------------|------|
| 1 | (0,0) | 'A' | [(0,0)] |
| 2 | (0,1) | 'B' | [(0,0),(0,1)] |
| 3 | (0,2) | 'C' | [(0,0),(0,1),(0,2)] |
| 4 | (1,2) | 'C' | [(0,0),(0,1),(0,2),(1,2)] |
| 5 | (2,2) | 'E' | [(0,0),(0,1),(0,2),(1,2),(2,2)] |
| 6 | (2,1) | 'D' | [(0,0),...,(2,2),(2,1)] → found! |

## 🐌 Brute Force
For each starting cell, try all paths of length `word.length()` — without pruning. Massively exponential.

## ⚡ Optimal
DFS + backtracking with in-place visited marking.
- **Time:** O(m × n × 4^L) where L = word length
- **Space:** O(L) recursion depth (+ O(1) if marking in-place)

Steps:
1. For each cell `(r, c)`: if `board[r][c] == word[0]`, call DFS.
2. DFS `(r, c, index)`: if `index == word.length()` → return true.
3. If out of bounds, visited, or `board[r][c] != word[index]` → return false.
4. Mark `board[r][c] = '#'` (visited), explore 4 directions.
5. Restore `board[r][c]` (backtrack). Return result.

## 🎤 How to Explain to the Interviewer
"We need to find if a word exists in a grid using adjacent cells without reuse. I start a DFS from every cell that matches the first character of the word. In the DFS, if the current cell doesn't match the current character or is out of bounds or already visited, I return false. If I've matched all characters, I return true. To mark visited, I temporarily change the cell to a sentinel character like '#' and restore it when backtracking. Time is O(m*n*4^L). Key edge cases: word longer than total cells, word not present, duplicate characters in grid."

## 🔑 Pattern & Mnemonic
**DFS on grid + in-place visited marking with backtrack restore**
Mnemonic: "Enter, mark '#', explore 4 ways, unmark on backtrack."

## ⚠️ Pitfalls
- Not restoring the cell after backtracking — corrupts the board for subsequent searches.
- Checking bounds and visited before checking character match — all checks must happen together.
- Starting DFS only from cells matching first character (optimization, not optional for correctness).
- Empty string word: handle as a special case (return true or false based on spec).

## ✍️ Your turn
1. Write `dfs(board, word, r, c, index)` with base cases for bounds, visited, char mismatch, and success.
2. Mark `board[r][c] = '#'`, recurse in 4 directions, restore cell.
3. Call DFS from every cell matching `word.charAt(0)`.
4. Dry-run on a 3×4 board searching for "SEE" in the example above.
5. Test with a word that appears twice — ensure one path being marked doesn't block the other.
