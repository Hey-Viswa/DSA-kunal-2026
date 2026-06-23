# Reaching Points
> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `MathBit` · **ID:** Q096
> **Companies:** GoldmanSachs
> **LeetCode:** [reaching-points](https://leetcode.com/problems/reaching-points/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Starting from point (sx, sy), you can transform to either (x, x+y) or (x+y, y). Given target (tx, ty), determine if (tx, ty) is reachable from (sx, sy).

## 🧠 Intuition & Visualization
Forward search explodes. Work **backwards**: from (tx, ty), the only predecessor is either (tx-ty, ty) if tx > ty, or (tx, ty-tx) if ty > tx. Keep reducing. This is essentially modular subtraction — use mod to skip multiple steps.

| Step | (tx, ty) | observation |
|------|----------|-------------|
| start | (tx, ty) | large values |
| tx > ty | (tx mod ty, ty) | jump many subtractions |
| ty > tx | (tx, ty mod tx) | jump many subtractions |
| check sx, sy | stop when tx==sx or ty==sy | validate mod remainder |

When tx == sx: check if (ty - sy) is divisible by sx (remaining steps all add sx to ty).
When ty == sy: check if (tx - sx) is divisible by sy.

## 🐌 Brute Force
BFS/DFS from (sx, sy) trying both moves. Tree grows exponentially with target values. **Time: O(tx·ty)** / **Space: O(tx·ty)**. TLE for large inputs.

## ⚡ Optimal
**Work backwards with modular arithmetic:**
1. While tx > sx and ty > sy: if tx > ty, tx %= ty; else ty %= tx.
2. If tx == sx: return (ty - sy) >= 0 and (ty - sy) % sx == 0.
3. If ty == sy: return (tx - sx) >= 0 and (tx - sx) % sy == 0.
4. Otherwise false.

**Time: O(log(max(tx,ty)))** — like Euclidean GCD / **Space: O(1)**.

## 🎤 How to Explain to the Interviewer
"Forward BFS would time out — targets can be 10^9. The key insight: every state has exactly one predecessor (since one coordinate always increases). So I work backwards from (tx, ty). If tx > ty, the previous state was (tx - ty, ty); but doing this one step at a time is slow — I use modulo to jump many subtractions at once, just like Euclidean GCD. I stop when one coordinate matches sx or sy, then check the remaining arithmetic. This runs in O(log(max(tx,ty))) time. Edge cases: tx < sx or ty < sy means impossible; also handle tx==ty == sx==sy directly."

## 🔑 Pattern & Mnemonic
**"Work backwards + modular GCD-style reduction"**. Mnemonic: *if the path is reversible and monotone, run it in reverse with mod.*

## ⚠️ Pitfalls
- Don't use ty %= tx when tx == 0 — division by zero.
- When tx == sx but tx == 0 (sx == 0): special case.
- (sx, sy) == (tx, ty) should return true immediately.
- After mod, one coordinate may go below sx/sy — the final check handles this.

## ✍️ Your turn
1. Handle base case sx==tx and sy==ty.
2. Loop while tx > sx and ty > sy: apply mod reduction.
3. After loop, check the "one-axis match" condition with divisibility.
4. Return the result.
5. Dry-run (sx=1,sy=1,tx=3,ty=5) in your notebook — trace backward steps.
