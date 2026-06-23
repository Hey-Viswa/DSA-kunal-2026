# Minimum Area Rectangle

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `MatrixGrid` · **ID:** Q089
> **Companies:** GoldmanSachs
> **LeetCode:** [minimum-area-rectangle](https://leetcode.com/problems/minimum-area-rectangle/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given a set of points in the XY plane, find the minimum area of a rectangle formed by any four points. The sides of the rectangle must be parallel to the X and Y axes. Return 0 if no rectangle can be formed.

## 🧠 Intuition & Visualization

An axis-aligned rectangle is defined by two diagonal corners `(x1,y1)` and `(x2,y2)` where `x1 ≠ x2` and `y1 ≠ y2`. The other two corners are `(x1,y2)` and `(x2,y1)`. Use a HashSet to check existence of these corners.

Example: points = `[(1,1),(1,3),(3,1),(3,3),(2,2)]`

Try diagonal (1,1)-(3,3): need (1,3) ✓ and (3,1) ✓ → area = |3-1| * |3-1| = 4.

| diagonal (x1,y1)-(x2,y2) | need (x1,y2) | need (x2,y1) | area |
|---------------------------|--------------|--------------|------|
| (1,1)-(3,3) | (1,3) ✓ | (3,1) ✓ | 4 |
| (1,1)-(3,1) | same y — not a rectangle | — | skip |

Min area = 4.

## 🐌 Brute Force

- Check all C(n,4) quadruples of points, verify they form an axis-aligned rectangle.
- **Time:** O(n^4) · **Space:** O(1)

## ⚡ Optimal

**Technique:** HashSet for point lookup + enumerate pairs as diagonals.

1. Store all points in a `HashSet<String>` (or `Set<Long>` using `x * 40001 + y`).
2. Iterate all pairs of points `(p1, p2)` as potential diagonal corners.
3. Skip if `p1.x == p2.x` or `p1.y == p2.y` (not a valid diagonal).
4. Check if `(p1.x, p2.y)` and `(p2.x, p1.y)` exist in the set.
5. Compute area and track minimum.

**Time:** O(n²) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer

"Two points define a rectangle's diagonal if they differ in both x and y. The other two corners are determined by mixing their coordinates. I store all points in a hash set for O(1) lookup. Then I enumerate all n² pairs as candidate diagonals, skip degenerate ones, check the other two corners in the set, and track the minimum area. Time is O(n²), space O(n)."

## 🔑 Pattern & Mnemonic

**Axis-aligned rectangle = two diagonal points + two lookup points**: "Pick diagonal, mix coordinates to get corners, hash-check existence."

## ⚠️ Pitfalls

- Skip pairs where `x1==x2` or `y1==y2` — they don't form a valid diagonal.
- Hash key collision: use a reliable encoding like `x * 40001L + y` (coordinates ≤ 40000 per constraints).
- Return 0 if no rectangle found (initialize min to Integer.MAX_VALUE; check at end).
- Area = `|x2-x1| * |y2-y1|` — both differences must be positive (ensured by skipping degenerate pairs).

## ✍️ Your turn

1. Add all points to a `Set<Long>` encoded as `(long)x * 40001 + y`.
2. Nested loop over all pairs (i, j): skip if same x or same y.
3. Check if `encode(x1, y2)` and `encode(x2, y1)` are in set.
4. Compute `area = abs(x2-x1) * abs(y2-y1)`; update min.
5. Dry-run `[(1,1),(1,3),(3,1),(3,3)]` in your notebook — trace pair (1,1)-(3,3).
