# Robot bounded in a circle
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `MathBit` · **ID:** Q105
> **Companies:** GoldmanSachs
> **LeetCode:** [robot-bounded-in-circle](https://leetcode.com/problems/robot-bounded-in-circle/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
A robot starts at the origin facing North. Given instructions (G=go forward, L=turn left 90°, R=turn right 90°), determine if the robot is bounded in a circle — i.e., will it return to origin indefinitely.

## 🧠 Intuition & Visualization
Simulate one pass of instructions. The robot is bounded iff after one pass either: (1) it's back at origin, or (2) it's not facing North (it will cycle back in 2 or 4 repetitions).

| After 1 pass | Facing North? | At Origin? | Bounded? |
|--------------|---------------|------------|----------|
| yes          | yes           | yes        | yes      |
| yes          | no            | yes        | yes      |
| no           | no            | no         | yes (cycles in ≤4) |
| no           | yes           | no         | NO (drifts forever) |

Key insight: if not facing North, in 4 repetitions the robot returns to start (symmetry). If facing North but displaced, it goes farther each cycle.

## 🐌 Brute Force
Simulate 4 full passes; if back at origin after 4 iterations → bounded. Works but O(4n). Same asymptotic but messier.

## ⚡ Optimal
**Single simulation pass:**
1. Track position (x, y) and direction (N/E/S/W encoded as 0/1/2/3 or dx/dy pairs).
2. Execute instructions once.
3. Return `(x==0 && y==0) || direction != North`.

**Time: O(n)** / **Space: O(1)**.

## 🎤 How to Explain to the Interviewer
"The key mathematical insight: if after one cycle the robot ends up at origin — trivially bounded. If not at origin but facing North — it will keep going in the same direction forever, not bounded. If not facing North, the robot will loop back within 2 or 4 repetitions by symmetry. So I simulate exactly one pass, tracking x/y and current direction using a direction array. At the end, I return true if at origin or not facing North. O(n) time, O(1) space. Edge: all G's facing North → not bounded. All L's or R's → stays at origin → bounded."

## 🔑 Pattern & Mnemonic
**"Simulate once, check position + direction"**. Mnemonic: *if you're not heading North after one round, gravity of the turn brings you back.*

## ⚠️ Pitfalls
- Direction encoding: use dx/dy arrays for North/East/South/West — easier than string checks.
- L turns counterclockwise; R turns clockwise — don't swap them.
- Turning changes direction index, not position.
- "Not at origin AND facing North" is the only false case.

## ✍️ Your turn
1. dirs = [(0,1),(1,0),(0,-1),(-1,0)] for N,E,S,W. Start at (0,0), dir=0 (North).
2. For each char: G → x+=dirs[dir][0], y+=dirs[dir][1]; L → dir=(dir+3)%4; R → dir=(dir+1)%4.
3. Return x==0 and y==0 or dir != 0.
5. Dry-run "GLGLGGLGL" in your notebook — trace position and direction after each step.
