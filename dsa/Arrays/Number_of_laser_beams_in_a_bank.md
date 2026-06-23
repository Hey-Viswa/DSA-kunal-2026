# Number of laser beams in a bank
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q128
> **Companies:** Adobe
> **LeetCode:** [number-of-laser-beams-in-a-bank](https://leetcode.com/problems/number-of-laser-beams-in-a-bank/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
A bank has a security system represented as a grid of strings. Each `'1'` is a security device. A laser beam can form between any device in row `i` and any device in row `j` if no other row between them contains any device. Return the total number of laser beams.

## 🧠 Intuition & Visualization
Count the number of `'1'`s in each row. Skip rows with 0 devices. Any two consecutive (non-empty) rows contribute `count_i × count_j` beams.

**Example:**
```
"011"    → 2 devices
"000"    → 0 (skip)
"010"    → 1 device
"101"    → 2 devices
```

| Pair of non-empty rows | count_i | count_j | beams |
|------------------------|---------|---------|-------|
| row 0 & row 2 (skip row 1) | 2 | 1 | 2×1=2 |
| row 2 & row 3 | 1 | 2 | 1×2=2 |

Total: **4**.

## 🐌 Brute Force
For every pair of rows (i, j) where j > i, check if any row between them has a device. If not, add `count_i × count_j`. O(n² × n × m) worst case.

- **Time:** O(n² × m)
- **Space:** O(1)

## ⚡ Optimal
**Linear scan tracking previous non-zero count:**
1. `prev = 0`, `ans = 0`.
2. For each row, count `curr` = number of `'1'`s.
3. If `curr > 0`: `ans += prev * curr`; `prev = curr`.
4. Return `ans`.

- **Time:** O(n × m)
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The key insight is that beams only form between consecutive non-empty rows — any row with zero devices acts as a blocker meaning it's irrelevant. So I scan each row, count its devices, and if it's non-zero, multiply by the previous non-empty row's count and add to the answer. I then update 'previous' to the current count. This is O(n×m) for counting each cell once, with O(1) space."

## 🔑 Pattern & Mnemonic
**Consecutive non-empty row product** — skip empty layers.
Mnemonic: *"Skip zeros, multiply adjacent non-zero counts."*

## ⚠️ Pitfalls
- Skip rows with 0 devices — don't reset `prev` to 0 on empty rows.
- Count chars equal to `'1'`, not `1` (they're strings, each char is checked).
- The first non-empty row starts with `prev = 0`, so no beams from it yet (correct).
- Large inputs: ans can exceed int range — use `long`.

## ✍️ Your turn
1. Initialize prev=0, ans=0L.
2. For each row string: count '1' chars as curr.
3. If curr > 0: ans += (long)prev * curr; prev = curr.
4. Return ans.
5. Dry-run the example above in your notebook step by step.
