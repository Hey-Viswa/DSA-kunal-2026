# Robot Return to Origin

> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `MathBit` · **ID:** Q088
> **Companies:** GoldmanSachs
> **LeetCode:** [robot-return-to-origin](https://leetcode.com/problems/robot-return-to-origin/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

A robot starts at `(0,0)` on a 2D plane. Given a string of moves (`U`, `D`, `L`, `R`), determine if the robot returns to the origin after completing all moves.

## 🧠 Intuition & Visualization

Track net displacement in x and y. U/D affect y; L/R affect x. Return to origin iff both are zero.

Example: `moves = "UD"` → y: +1 then -1 = 0; x stays 0 → **true**

Example: `moves = "LL"` → x: -1 then -1 = -2; y stays 0 → **false**

| move | x | y |
|------|---|---|
| start | 0 | 0 |
| U | 0 | 1 |
| L | -1 | 1 |
| D | -1 | 0 |
| R | 0 | 0 |
→ `"ULDR"` returns **true**

## 🐌 Brute Force

- Same as optimal; no simpler or harder approach exists.
- **Time:** O(n) · **Space:** O(1)

## ⚡ Optimal

**Technique:** Count U vs D and L vs R.

1. Count `U`, `D`, `L`, `R` occurrences.
2. Return `countU == countD && countL == countR`.

Or just maintain `x, y` coordinates and check both are zero at the end.

**Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer

"To return to origin, vertical moves must cancel (equal U and D counts) and horizontal moves must cancel (equal L and R counts). I scan the string once, counting each direction. If U==D and L==R, return true. This is O(n) time and O(1) space — nothing fancy needed here, just net displacement tracking."

## 🔑 Pattern & Mnemonic

**Net displacement = 0**: "Opposites must balance. Count each direction; check pairs cancel."

## ⚠️ Pitfalls

- Don't track positions — just counts; avoids any overflow concerns.
- The move string can be empty → robot stays at origin → return true.
- Only U/D/L/R chars guaranteed (per constraints), but verify before contest.
- Case sensitivity: typically uppercase only per LeetCode constraints.

## ✍️ Your turn

1. Init `x=0, y=0`.
2. For each char: U→y++, D→y--, L→x--, R→x++.
3. Return `x == 0 && y == 0`.
4. Dry-run `"LLRR"` in your notebook — verify true.
5. Dry-run `"LRUD"` — verify true.
