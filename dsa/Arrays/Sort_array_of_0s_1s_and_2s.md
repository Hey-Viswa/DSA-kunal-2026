# Sort array of 0s 1s and 2s
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP009
> **Companies:** Amazon, Makemytrip, Microsoft
> **LeetCode:** [sort-colors](https://leetcode.com/problems/sort-colors/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array containing only 0s, 1s, and 2s, sort it in-place in a single pass without using any sorting function. (Dutch National Flag problem.)

## 🧠 Intuition & Visualization
**Dutch National Flag (DNF) Algorithm** by Dijkstra: maintain three regions using three pointers — `low`, `mid`, `high`. Everything before `low` is 0, between `low` and `mid` is 1, after `high` is 2.

| Pointer | Meaning |
|---------|---------|
| low | next position for 0 |
| mid | current element being examined |
| high | next position for 2 |

Dry-run [2, 0, 1, 2, 0, 1]:

| Step | arr | low | mid | high | action |
|------|-----|-----|-----|------|--------|
| start | [2,0,1,2,0,1] | 0 | 0 | 5 | arr[mid]=2: swap(mid,high), high-- |
| 1 | [1,0,1,2,0,2] | 0 | 0 | 4 | arr[mid]=1: mid++ |
| 2 | [1,0,1,2,0,2] | 0 | 1 | 4 | arr[mid]=0: swap(low,mid), low++, mid++ |
| 3 | [0,1,1,2,0,2] | 1 | 2 | 4 | arr[mid]=1: mid++ |
| 4 | [0,1,1,2,0,2] | 1 | 3 | 4 | arr[mid]=2: swap(mid,high), high-- |
| 5 | [0,1,1,0,2,2] | 1 | 3 | 3 | arr[mid]=0: swap(low,mid), low++, mid++ |
| done | [0,0,1,1,2,2] | 2 | 4 | 3 | mid > high, stop |

## 🐌 Brute Force
Count 0s, 1s, 2s. Then fill the array: first count(0) zeros, then ones, then twos.
- **Time:** O(n) · **Space:** O(1) — but requires two passes.

## ⚡ Optimal
**Dutch National Flag** — single pass with three pointers.
- **Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"This is the Dutch National Flag problem. Counting approach takes two passes — count each value, then fill. For one pass, I use three pointers: low, mid, high. low tracks where the next 0 goes, high tracks where the next 2 goes, mid scans. If arr[mid] is 0, swap with low and advance both low and mid. If it's 1, just advance mid. If it's 2, swap with high and decrement high but don't advance mid yet — the swapped element hasn't been examined. Stop when mid exceeds high. Time O(n), space O(1)."

## 🔑 Pattern & Mnemonic
**DNF (Dutch National Flag)**: 3 colors → 3 pointers → single pass.
Mnemonic: **LMH** — Low for 0s, Mid scans, High for 2s.

## ⚠️ Pitfalls
- When swapping arr[mid] with arr[high] for a 2, do NOT increment mid — the element that came from high hasn't been checked.
- When swapping arr[mid] with arr[low] for a 0, it's safe to increment both low and mid — arr[low] was previously examined (it's a 1).
- Loop condition is `mid <= high`, not `mid < high`.

## ✍️ Your turn
1. Initialize `low = 0`, `mid = 0`, `high = n-1`.
2. While `mid <= high`:
   - if `arr[mid] == 0`: swap arr[low] and arr[mid], `low++`, `mid++`.
   - if `arr[mid] == 1`: `mid++`.
   - if `arr[mid] == 2`: swap arr[mid] and arr[high], `high--`.
3. No return value needed (in-place).
4. Dry-run [0, 1, 2, 0, 1, 2] in your notebook step by step with pointer states.
