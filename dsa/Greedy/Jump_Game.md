# Jump Game
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Greedy` · **ID:** Q026
> **Companies:** Amazon
> **LeetCode:** [jump-game](https://leetcode.com/problems/jump-game/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array `nums` where `nums[i]` represents the maximum jump length from position i, determine if you can reach the **last index** starting from index 0. You can jump any number of steps from 1 to `nums[i]`.

## 🧠 Intuition & Visualization
Track the **farthest index reachable** from any position seen so far. If at any point your current index exceeds the farthest reachable, you're stuck.

**Example:** `nums = [2, 3, 1, 1, 4]`

| Index | Value | MaxReach so far | Stuck? |
|-------|-------|----------------|--------|
| 0     | 2     | max(0, 0+2)=2  | No     |
| 1     | 3     | max(2, 1+3)=4  | No     |
| 2     | 1     | max(4, 2+1)=4  | No     |
| 3     | 1     | max(4, 3+1)=4  | No     |
| 4     | 4     | reached last!  | —      |

Return true.

**Failing example:** `[3,2,1,0,4]` — at index 3, maxReach = 3, index 4 > 3 → stuck → false.

## 🐌 Brute Force
BFS/DFS: from each reachable position, mark all positions reachable from it. Check if last index is reachable.
- **Time:** O(n²)  
- **Space:** O(n)

## ⚡ Optimal
**Greedy — track max reach:**
1. `maxReach = 0`
2. For i = 0 to n-1:
   - If `i > maxReach`: return false (can't reach this position)
   - Update `maxReach = max(maxReach, i + nums[i])`
   - If `maxReach >= n-1`: return true
3. Return true (loop completes without getting stuck)

- **Time:** O(n)  
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"I use a greedy approach: maintain the farthest index reachable from any position I've visited. At each step, if my current index exceeds the max reachable, I'm stuck and return false. Otherwise, I update max reach. If max reach ever covers the last index, I return true. This is O(n) time and O(1) space. Edge cases: single element array returns true immediately (already at last index); array of all zeros except index 0 being non-zero; nums[0]=0 → can't move at all (return true only if n=1, else false)."

## 🔑 Pattern & Mnemonic
**Greedy max-reach tracking** — never look ahead more than the farthest you can currently reach.

Mnemonic: *"Keep stretching your reach. If index outruns your reach, you're done."*

## ⚠️ Pitfalls
- `nums[i] = 0` means stuck at that position, but you might have already passed it with a longer jump
- Checking `maxReach >= n-1` inside the loop allows early exit (optimization)
- Don't need to iterate beyond maxReach — but the `i > maxReach` check handles it
- Jump Game II (minimum jumps) is different — this problem just asks reachability

## ✍️ Your turn
1. `int maxReach = 0, n = nums.length`
2. For i = 0 to n-1: if `i > maxReach` return false; `maxReach = Math.max(maxReach, i + nums[i])`
3. Return true (got through entire loop)
4. Dry-run `[3,2,1,0,4]` in your notebook — find exactly where it returns false
