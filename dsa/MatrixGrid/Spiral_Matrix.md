# Spiral Matrix
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** Q106
> **Companies:** GoldmanSachs
> **LeetCode:** [spiral-matrix](https://leetcode.com/problems/spiral-matrix/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an m×n matrix, return all elements in spiral order (clockwise from top-left: traverse top row → right column → bottom row → left column → shrink boundaries, repeat).

## 🧠 Intuition & Visualization
Maintain four shrinking boundaries: top, bottom, left, right.

Matrix:
```
1  2  3
4  5  6
7  8  9
```

| Pass | Traversal        | Output so far    |
|------|-----------------|------------------|
| →    | top row (L→R)   | 1,2,3            |
| ↓    | right col (T→B) | 1,2,3,6,9        |
| ←    | bottom row (R→L)| 1,2,3,6,9,8,7    |
| ↑    | left col (B→T)  | 1,2,3,6,9,8,7,4  |
| →    | new top row     | 1,2,3,6,9,8,7,4,5|

After each pass, shrink the corresponding boundary (top++, right--, bottom--, left++).

## 🐌 Brute Force
Use a visited matrix to mark cells; recurse/iterate in spiral direction. **Time: O(m·n)** / **Space: O(m·n)** for visited. Suboptimal space.

## ⚡ Optimal
**Four-pointer boundary shrink:**
1. top=0, bottom=m-1, left=0, right=n-1.
2. While top ≤ bottom and left ≤ right: traverse top row, right col, bottom row (if top < bottom), left col (if left < right); shrink boundaries.
3. Return result list.

**Time: O(m·n)** / **Space: O(1)** extra (output doesn't count).

## 🎤 How to Explain to the Interviewer
"I maintain four boundary pointers: top, bottom, left, right. In each iteration I traverse the top row left-to-right, right column top-to-bottom, bottom row right-to-left (only if top < bottom), and left column bottom-to-top (only if left < right), then shrink each boundary. The guards on bottom row and left column handle cases where the matrix reduces to a single row or column mid-process. O(m·n) time since every element is visited once, O(1) extra space. Edge cases: single row — only the top row traversal runs; single column — only the right column runs."

## 🔑 Pattern & Mnemonic
**"Four-boundary peel"** — peel the outermost ring each pass. Mnemonic: *peel an onion: top-right-bottom-left, then tighten.*

## ⚠️ Pitfalls
- When top == bottom (single row left), skip the bottom row traversal to avoid double counting.
- When left == right (single col left), skip the left column traversal.
- Shrink all four boundaries after each full ring, not just some.
- For a 1×1 matrix: only top == bottom == left == right, traversal runs once.

## ✍️ Your turn
1. Init top=0, bottom=m-1, left=0, right=n-1, result=[].
2. Loop while top<=bottom and left<=right: 4 directional traversals with guards, then shrink.
3. Return result.
5. Dry-run the 3×3 matrix above in your notebook — trace boundaries after each ring.
