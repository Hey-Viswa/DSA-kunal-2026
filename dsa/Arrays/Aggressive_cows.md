# AP031 — Aggressive cows

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Adobe
> **LeetCode:** [aggressive-cows](https://leetcode.com/problems/aggressive-cows/)
> **Status:** ✅ DONE · **Last solved:** 5/15/26 · **Revision 1:** PENDING

Place `k` cows into sorted stalls so the **minimum distance** between any two cows
is as **large as possible**. Classic *Binary Search on the Answer*: instead of
searching the stalls, we search the distance and ask a greedy oracle "does this gap fit?".

---

## 🧠 Visualization

Stalls (sorted): `[1, 2, 4, 8, 9]` · Cows `k = 3` · Search range `low=1 .. high=8`
(`high = stalls[last] - stalls[0]`). We binary-search the largest gap that still seats 3 cows.

| Iteration | Mid (test gap) | canPlace? (cows fit) | Action      | ans (best) |
|-----------|----------------|----------------------|-------------|------------|
| 1         | `4`            | No (only 2 fit)      | `high = 3`  | `0`        |
| 2         | `2`            | Yes (3 fit)          | `low = 3`   | `2`        |
| 3         | `3`            | Yes (3 fit)          | `low = 4`   | **`3`** ✅  |

**Protocol**
- **Sort** the stalls first — neighbor gaps only make sense in order.
- Search the **answer space (distance)**, not the stalls themselves.
- Greedy oracle: seat the **first cow in the first stall**, then take the next stall
  that is `>= minDist` away. If you seated `>= k` cows, the gap is feasible.
- Monotonic shape `yes…yes…no…no` is exactly what binary search bites into.

---

## 🐌 Brute Force

Sort, then linearly try **every** candidate gap `d` from `1` up to `maxStall - minStall`.
Feed each `d` to the same greedy oracle and keep the largest `d` that still fits `k` cows.
Because feasibility is monotonic, we can `break` the moment a gap fails.

- **Time:** `O(range * n)` — `range` candidate distances × `O(n)` greedy check
- **Space:** `O(1)` extra

```java
public static int solveBrute(int[] stalls, int k) {
    Arrays.sort(stalls); // Step 1: Sort for neighbor logic

    int maxDist = stalls[stalls.length - 1] - stalls[0];
    int answer = 0;

    for (int d = 1; d <= maxDist; d++) {       // try every gap, smallest first
        if (canPlaceCows(stalls, d, k)) {
            answer = d;                        // d fits -> it's the new best
        } else {
            break;                             // monotonic: once it fails, all bigger fail
        }
    }
    return answer;
}
```

---

## ⚡ Optimal

The predicate `canPlaceCows(d)` is monotonic (true for small `d`, false once `d` is too
greedy). So binary-search the **largest feasible `d`** instead of stepping through the
whole range. On a `yes`, save it and push `low` right; on a `no`, pull `high` left.

- **Time:** `O(n log range)`
- **Space:** `O(1)` extra

```java
public static int solve(int[] stalls, int k) {
    Arrays.sort(stalls); // Step 1: Sort for neighbor logic

    int low = 1;
    int high = stalls[stalls.length - 1] - stalls[0];
    int answer = 0;

    while (low <= high) {
        int mid = low + (high - low) / 2; // The "Test" distance

        if (canPlaceCows(stalls, mid, k)) {
            answer = mid;   // Success! Save it.
            low = mid + 1;  // Can we go even further? (Search Right)
        } else {
            high = mid - 1; // Too far! Bring them closer. (Search Left)
        }
    }
    return answer;
}
```

The shared greedy oracle both approaches lean on:

```java
private static boolean canPlaceCows(int[] stalls, int minDist, int k) {
    int count = 1; // Always place 1st cow in 1st stall
    int lastPos = stalls[0];

    for (int i = 1; i < stalls.length; i++) {
        if (stalls[i] - lastPos >= minDist) {
            count++;
            lastPos = stalls[i]; // Move tracking to the new stall
        }
    }
    return count >= k; // Did we fit enough cows?
}
```

---

## 🎤 How to Explain to the Interviewer

"The problem asks me to place `k` cows in sorted stalls so the minimum distance between any two cows is as large as possible — essentially maximize the minimum gap.

The brute-force baseline is to sort the stalls and then try every possible gap value from 1 up to `max - min`, running a greedy check for each one. That's O(range × n) which can be slow when the range is large.

The key insight is that the feasibility function is monotonic: if a gap of size `d` works, every smaller gap also works; once it fails, every larger gap fails too. That yes/yes/no/no shape is exactly what binary search is built for.

So instead of searching the stalls, I binary-search the answer space — the distance itself. I set `low = 1`, `high = maxStall - minStall`, test `mid` with a greedy oracle that places the first cow in the first stall and greedily picks the next stall at least `mid` away. If `k` cows fit, I save `mid` as my best answer and push `low` right to try a larger gap; otherwise I pull `high` left.

This gives O(n log range) time and O(1) space.

Edge cases I watch: forgetting to sort before the greedy check breaks everything, and the search bounds — `low` starts at 1, not 0, because a gap of 0 is meaningless."

---

## 🔑 Pattern & Mnemonic

**Pattern:** Binary Search on the Answer — when the answer is a value in a range and feasibility is monotonic, don't iterate the range linearly; binary-search it.

**Mnemonic:** **Anti-Social Cows** — cows hate neighbors, so maximize the minimum gap. Search the *distance*, not the stalls. Greedy verify, binary decide.

---

## ⚠️ Pitfalls

- **Forgetting to sort:** the greedy "next stall `>= minDist` away" logic is meaningless on unsorted input. Sort once, up front.
- **Maximizing the wrong thing:** the answer is the *minimum* pairwise gap that we then push as *large* as possible. Don't confuse it with maximizing total spread.
- **Search bounds:** `low = 1`, `high = max - min`; and since `solve`/`solveBrute` sort in place, pass `clone()`s if the caller still needs original order.

---

## 🗒️ Notes

- Both brute and optimal converge on the same answer — the dry run table in the Java file shows both paths reaching `3` for `[1, 2, 4, 8, 9]`, `k = 3`.
- This pattern reappears in Book Allocation, Painter's Partition, and any "maximize the minimum / minimize the maximum" problem over a continuous range.
