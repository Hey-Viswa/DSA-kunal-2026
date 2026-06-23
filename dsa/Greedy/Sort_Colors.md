# Sort Colors
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Greedy` · **ID:** Q120
> **Companies:** Adobe
> **LeetCode:** [sort-colors](https://leetcode.com/problems/sort-colors/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `nums` with values 0, 1, or 2 (representing red, white, blue), sort it in-place so that all 0s come first, then 1s, then 2s. Must solve in one pass using constant extra space (Dutch National Flag problem).

## 🧠 Intuition & Visualization
Use three pointers: `lo` (boundary of 0s), `mid` (current element), `hi` (boundary of 2s). The invariant: `nums[0..lo-1]` are 0s, `nums[lo..mid-1]` are 1s, `nums[mid..hi]` are unknown, `nums[hi+1..n-1]` are 2s.

**Example:** `[2, 0, 2, 1, 1, 0]`

| lo | mid | hi | nums | Action |
|----|-----|----|------|--------|
| 0 | 0 | 5 | [2,0,2,1,1,0] | nums[0]=2 → swap(0,5), hi-- |
| 0 | 0 | 4 | [0,0,2,1,1,2] | nums[0]=0 → swap(0,0), lo++, mid++ |
| 1 | 1 | 4 | [0,0,2,1,1,2] | nums[1]=0 → swap(1,1), lo++, mid++ |
| 2 | 2 | 4 | [0,0,2,1,1,2] | nums[2]=2 → swap(2,4), hi-- |
| 2 | 2 | 3 | [0,0,1,1,2,2] | nums[2]=1 → mid++ |
| 2 | 3 | 3 | [0,0,1,1,2,2] | nums[3]=1 → mid++ |
| 2 | 4 | 3 | Done (mid>hi) | |

Result: `[0,0,1,1,2,2]`

## 🐌 Brute Force
Count 0s, 1s, 2s, then overwrite array.
- **Time:** O(n) — but two passes
- **Space:** O(1)

## ⚡ Optimal
**Dutch National Flag (3-pointer, one pass):**
1. `lo = 0`, `mid = 0`, `hi = n-1`.
2. While `mid <= hi`:
   - `nums[mid] == 0`: swap(lo, mid), lo++, mid++.
   - `nums[mid] == 1`: mid++.
   - `nums[mid] == 2`: swap(mid, hi), hi-- (don't move mid).

- **Time:** O(n)
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"This is the Dutch National Flag problem by Dijkstra. I maintain three regions using three pointers — `lo` marks the end of the 0-region, `hi` marks the start of the 2-region, and `mid` is the current element being examined. When I see a 0, I swap it to the left zone and advance both lo and mid. When I see a 1, I just advance mid. When I see a 2, I swap it to the right zone and only decrement hi — I don't advance mid because the swapped-in element hasn't been examined yet. This achieves O(n) in a single pass with O(1) space."

## 🔑 Pattern & Mnemonic
**Dutch National Flag / 3-way partition** — used in QuickSort's 3-way partitioning too.
Mnemonic: *"lo=0s, mid=unknown, hi=2s. 0→left, 2→right, 1→skip."*

## ⚠️ Pitfalls
- When swapping nums[mid]=2 with nums[hi], do NOT increment mid — the incoming element from hi is unknown.
- Loop condition is `mid <= hi`, not `mid < hi`.
- When swapping nums[mid]=0 with nums[lo], it's safe to do mid++ because nums[lo] was already examined (it was 1 or 0, never 2 — 2s are always pushed right first).
- Don't confuse lo with mid — they diverge when 1s are encountered.

## ✍️ Your turn
1. Initialize lo=0, mid=0, hi=n-1.
2. While mid <= hi: check nums[mid] and apply the three cases.
3. Swap helper: swap nums[a] and nums[b] using temp.
4. Dry-run `[2,0,2,1,1,0]` step by step in your notebook.
5. Verify invariant holds at each step: left of lo is all 0s, right of hi is all 2s.
