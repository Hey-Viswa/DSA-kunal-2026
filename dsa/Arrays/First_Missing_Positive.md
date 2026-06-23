# First Missing Positive
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `Arrays` · **ID:** Q135
> **Companies:** Adobe
> **LeetCode:** [first-missing-positive](https://leetcode.com/problems/first-missing-positive/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an unsorted integer array `nums`, return the smallest missing positive integer. Must run in O(n) time and use O(1) extra space.

## 🧠 Intuition & Visualization
The answer must lie in the range `[1, n+1]`. Use the array itself as a hash map: for each value `v` in `[1, n]`, place it at index `v-1`. Then scan to find the first index where `nums[i] != i+1` — that index+1 is the answer.

**Cyclic sort idea:** for each position `i`, while `nums[i]` is in `[1, n]` and `nums[i] != nums[nums[i]-1]`, swap `nums[i]` with `nums[nums[i]-1]`.

**Example:** `nums = [3, 4, -1, 1]`

| Step | i | nums | Action |
|------|---|------|--------|
| 0 | 0 | [3,4,-1,1] | nums[0]=3, should be at idx 2 → swap(0,2) |
| 1 | 0 | [-1,4,3,1] | nums[0]=-1, out of range → move on |
| 2 | 1 | [-1,4,3,1] | nums[1]=4, should be at idx 3 → swap(1,3) |
| 3 | 1 | [-1,1,3,4] | nums[1]=1, should be at idx 0 → swap(1,0) |
| 4 | 1 | [1,-1,3,4] | nums[1]=-1, out of range → move on |

Final: `[1,-1,3,4]`
Scan: idx 0→1=1 ✓; idx 1→-1≠2 → answer = **2**.

## 🐌 Brute Force
Use a HashSet, insert all positive numbers, then search 1,2,3,... until missing.
- **Time:** O(n)
- **Space:** O(n)

## ⚡ Optimal
**Cyclic Sort (index as hash):**
1. For i from 0 to n-1: while `1 <= nums[i] <= n` and `nums[nums[i]-1] != nums[i]`: swap `nums[i]` with `nums[nums[i]-1]`.
2. Scan: for i from 0 to n-1: if `nums[i] != i+1`, return `i+1`.
3. Return `n+1` (all 1..n are present).

- **Time:** O(n) — each element swapped at most once
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"The key insight is that the answer lies in [1, n+1]. So I use the array itself as a hashmap: the value v should be at index v-1. I use cyclic sort to place each value in its correct position. The while loop for swapping ensures each element is moved at most once overall — so the total time is O(n). After placing everything, I scan for the first index where nums[i] != i+1 and return i+1. If all positions are correct, return n+1. O(n) time, O(1) space."

## 🔑 Pattern & Mnemonic
**Cyclic sort / index-as-hash** — for missing/duplicate problems on [1,n] range.
Mnemonic: *"Put every value v at index v-1, then find the gap."*

## ⚠️ Pitfalls
- Check `nums[nums[i]-1] != nums[i]` before swapping to avoid infinite loop on duplicates (e.g., `[1,1]`).
- Values <= 0 or > n are ignored — they can't be the answer.
- After cyclic sort, do a separate scan — don't try to find the answer during sorting.
- Return `n+1` if the full scan completes without finding a gap (e.g., `[1,2,3]` → 4).

## ✍️ Your turn
1. Cyclic sort: while loop at each i, swap until nums[i] is in correct position or out of range.
2. Scan i from 0 to n-1: if nums[i] != i+1, return i+1.
3. Return n+1.
4. Dry-run `[3,4,-1,1]` in your notebook with the swap table above.
5. Also try `[1,2,0]` → expect 3, and `[7,8,9,11,12]` → expect 1.
