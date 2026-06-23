# Peak index in mountain array
> **Source:** Apna Sheet · **Difficulty:** `Medium` · **Topic:** `BinarySearch` · **ID:** AP027
> **Companies:** Unspecified
> **LeetCode:** [peak-index-in-a-mountain-array](https://leetcode.com/problems/peak-index-in-a-mountain-array/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given a mountain array (strictly increases then strictly decreases), find the index of the peak element. The peak is the element greater than both its neighbors.

## 🧠 Intuition & Visualization
**Binary Search on slope**: At any index mid, if `arr[mid] < arr[mid+1]`, we are on the ascending slope — peak is to the right. If `arr[mid] > arr[mid+1]`, we are on the descending slope (or at the peak) — peak is at mid or to the left.

Array: [0, 2, 4, 8, 5, 3, 1]

| Step | low | high | mid | arr[mid] vs arr[mid+1] | action |
|------|-----|------|-----|------------------------|--------|
| 1 | 0 | 6 | 3 | arr[3]=8 > arr[4]=5 | on descent: high=3 |
| 2 | 0 | 3 | 1 | arr[1]=2 < arr[2]=4 | on ascent: low=2 |
| 3 | 2 | 3 | 2 | arr[2]=4 < arr[3]=8 | on ascent: low=3 |
| 4 | 3 | 3 | — | low==high | return 3 |

Peak is at index 3 (value 8). ✓

## 🐌 Brute Force
Linear scan: find the first index where `arr[i] > arr[i+1]`. That's the peak.
- **Time:** O(n) · **Space:** O(1)

## ⚡ Optimal
**Binary Search**:
- If `arr[mid] < arr[mid+1]`: ascending, so peak is to the right → `low = mid + 1`.
- Else: descending or at peak → `high = mid`.
- Loop until `low == high`. Return `low`.
- **Time:** O(log n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We need the peak of a mountain array. Linear scan is O(n). We can do better with binary search because the array has a defined structure — strictly increasing then strictly decreasing. At any midpoint, comparing arr[mid] with arr[mid+1] tells us if we're on the ascending or descending side. If ascending, peak is to the right; if descending, peak is at mid or left. We narrow the search space at each step, reaching the peak in O(log n). The loop converges when low == high."

## 🔑 Pattern & Mnemonic
**Binary search on slope direction** — ascending→go right, descending→go left.
Mnemonic: **UP-DOWN** — if going Up (mid < mid+1), peak is further right. If going Down, peak is here or left.

## ⚠️ Pitfalls
- `high = mid` (not `mid - 1`) in the descending case, because mid could itself be the peak.
- `low = mid + 1` in the ascending case (not `mid`) to avoid infinite loops.
- The loop condition is `low < high` (not `<=`).
- Doesn't work for generic "find any peak" in non-mountain arrays — that problem (LC 162) is slightly different.

## ✍️ Your turn
1. Initialize `low = 0`, `high = n-1`.
2. While `low < high`: `mid = (low + high) / 2`.
3. If `arr[mid] < arr[mid+1]`: `low = mid + 1`. Else: `high = mid`.
4. Return `low` (equals `high`).
5. Dry-run [1, 3, 5, 4, 2] and [1, 2, 3, 4, 5, 3, 1] in your notebook to see both cases.
