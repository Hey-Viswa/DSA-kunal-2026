# Maximum Area of a Piece of Cake
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** Q131
> **Companies:** Adobe
> **LeetCode:** [maximum-area-of-a-piece-of-cake-after-horizontal-and-vertical-cuts](https://leetcode.com/problems/maximum-area-of-a-piece-of-cake-after-horizontal-and-vertical-cuts/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an `h × w` cake and two arrays `horizontalCuts` and `verticalCuts` representing cut positions, find the maximum area of any piece of cake after all cuts are made. Return the answer modulo `10^9 + 7`.

## 🧠 Intuition & Visualization
Each set of horizontal cuts creates gaps (row heights) and vertical cuts create gaps (column widths). The maximum piece area = max horizontal gap × max vertical gap.

**Example:** `h=5, w=4, horizontalCuts=[1,2,4], verticalCuts=[1,3]`

Horizontal gaps (add 0 and h as boundaries): `[0,1,2,4,5]` → gaps: `[1,1,2,1]` → max = **2**
Vertical gaps (add 0 and w as boundaries): `[0,1,3,4]` → gaps: `[1,2,1]` → max = **2**

| Cut sequence | Gaps | Max gap |
|---|---|---|
| Horizontal: 0,1,2,4,5 | 1,1,2,1 | 2 |
| Vertical: 0,1,3,4 | 1,2,1 | 2 |

Max area = 2 × 2 = **4**.

## 🐌 Brute Force
Enumerate all pairs of (horizontal gap, vertical gap) and take max product — but we still need to compute all gaps first. Essentially the same as optimal once gaps are computed.

- **Time:** O(m log m + n log n) for sorting
- **Space:** O(1)

## ⚡ Optimal
**Sort + max gap:**
1. Sort `horizontalCuts` and `verticalCuts`.
2. Find `maxH` = maximum gap between consecutive cuts (including edges 0 and h).
3. Find `maxW` = maximum gap between consecutive cuts (including edges 0 and w).
4. Return `(maxH % MOD) * (maxW % MOD) % MOD`.

- **Time:** O(m log m + n log n)
- **Space:** O(1) (in-place sort)

## 🎤 How to Explain to the Interviewer
"After making all cuts, the pieces are rectangles. The maximum area is determined by the largest horizontal gap times the largest vertical gap. I add 0 and h as boundary sentinels for horizontal cuts, sort them, find the maximum gap between consecutive positions. Similarly for vertical. Then multiply the two maxima modulo 10^9+7. The tricky part is that the product of two large long values must be taken mod before multiplying to avoid overflow. Time O(m log m + n log n)."

## 🔑 Pattern & Mnemonic
**Sort + max consecutive gap** — find the widest interval.
Mnemonic: *"Max piece = fattest horizontal slice × widest vertical slice."*

## ⚠️ Pitfalls
- Don't forget the boundaries: add 0 and h for horizontal; 0 and w for vertical.
- Use `long` arithmetic before taking mod to avoid overflow: `((long)maxH % MOD) * ((long)maxW % MOD) % MOD`.
- Sort first before computing gaps.
- Gaps are differences between consecutive sorted values.

## ✍️ Your turn
1. Sort horizontalCuts and verticalCuts.
2. Compute maxH: scan sorted horizontal cuts with boundaries 0 and h; find max(cuts[i]-cuts[i-1]).
3. Compute maxW similarly with boundaries 0 and w.
4. Return (maxH % MOD) * (maxW % MOD) % MOD.
5. Dry-run h=5,w=4, hCuts=[1,2,4], vCuts=[1,3] in your notebook.
