# Car Pooling
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q007
> **Companies:** Amazon, Google, Meta, Microsoft, Uber
> **LeetCode:** [car-pooling](https://leetcode.com/problems/car-pooling/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
A car with `capacity` seats takes trips. `trips[i] = [numPassengers, from, to]` — at location `from`, `numPassengers` board; at `to`, they alight. Return true if all trips can be done without exceeding capacity. (LeetCode 1094.)

## 🧠 Intuition & Visualization
**Difference array / sweep line on locations.** At each pickup point, add passengers; at each drop-off, subtract. Sweep through locations and check if current count exceeds capacity at any point.

**Dry run: capacity=4, trips=[[2,1,5],[3,3,7]]**

| Location | Event | Change | Running total |
|----------|-------|--------|---------------|
| 1 | Pick up 2 | +2 | 2 |
| 3 | Pick up 3 | +3 | 5 > 4 → **false** |

Answer = false.

**capacity=5, trips=[[2,1,5],[3,3,7]]:**

| Location | Event | Change | Running total |
|----------|-------|--------|---------------|
| 1 | +2 | | 2 |
| 3 | +3 | | 5 |
| 5 | -2 | | 3 |
| 7 | -3 | | 0 |

Max = 5 = capacity → **true**.

## 🐌 Brute Force
At each location from 0 to max_to, compute total passengers. **Time: O(max_location * n) / Space: O(1).**

## ⚡ Optimal
**Difference array (or min-heap / events sort).**

Method 1 — Difference array:
- Create `diff[1001]` (locations up to 1000).
- For each trip: `diff[from] += numPassengers; diff[to] -= numPassengers`.
- Sweep from 0 to 1000, running sum; if ever > capacity, return false.

**Time: O(n + L) where L=max location / Space: O(L)**

Method 2 — Sort events:
- Create events: (location, +passengers) for pickup, (location, -passengers) for drop-off.
- Sort by location (drop-offs before pickups at same location).
- Sweep and check.

**Time: O(n log n) / Space: O(n)**

## 🎤 How to Explain to the Interviewer
"This is a sweep line problem. I use a difference array indexed by location: add passengers at the pickup point, subtract at the drop-off. Then sweep the array computing prefix sums — the running total is the current passenger count. If it ever exceeds capacity, return false. The difference array approach is O(n + L) time where L is max location (1000 here). An alternative is to sort events by location and scan, which is O(n log n). Key subtlety: passengers alight at `to` before new passengers board at `to` — this matters if we sort events."

## 🔑 Pattern & Mnemonic
**Difference array: +at pickup, −at drop-off, prefix sum to check.** Mnemonic: "Passengers get on and off — track the net flow."

## ⚠️ Pitfalls
- Passengers exit at `to` (exclusive end), not at `to-1` — the car is now empty at location `to`.
- If using event sorting, drop-offs at same location should be processed before pickups (or they'd incorrectly spike).
- Max location is 1000 per constraints — difference array size must accommodate this.
- Capacity must not be exceeded even momentarily between stops.

## ✍️ Your turn
1. Create `diff[1001]` initialized to 0.
2. For each trip `[num, from, to]`: `diff[from] += num; diff[to] -= num`.
3. Sweep: running sum; if > capacity anywhere, return false.
4. Return true.
5. Dry-run trips=[[3,2,7],[3,7,9],[8,3,9]], capacity=11 in your notebook.
