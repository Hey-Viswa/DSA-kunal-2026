# AP180 — Assign Cookies

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Amazon, Google, Microsoft, Morganstanley, Oracle, Paytm, Samsung, Synopsys, Visa
> **LeetCode:** [assign-cookies](https://leetcode.com/problems/assign-cookies/)
> **Status:** ✅ DONE · **Last solved:** 18/05/2026 · **Revision 1:** PENDING

Each child `i` has a greed factor `g[i]` (the smallest cookie size that makes them
happy) and each cookie `j` has a size `s[j]`. A child is **content** if given a cookie
with `s[j] >= g[i]`, and each cookie goes to at most one child. Maximize the number of
content children.

---

## 🧠 The Visualization — "Greedy Matchmaking" (`g = [1,2,3]`, `s = [1,1]`)

Sort both, then walk the two pointers forward. Satisfy the **least greedy** child with
the **smallest cookie that still fits**. A cookie too small for the current child is too
small for everyone pickier still waiting → spend it and move on.

| Step | Child `g[i]` | Cookie `s[j]` | `s[j] >= g[i]`? | Action                   | Satisfied |
|------|--------------|---------------|-----------------|--------------------------|-----------|
| 1    | `1`          | `1`           | ✅ YES          | `i++`, `j++` (child fed) | **1**     |
| 2    | `2`          | `1`           | ❌ NO           | `j++` (cookie too small) | 1         |
| —    | `2`          | _none left_   | —               | `j` out of bounds → stop | **1**     |

**Result:** `1` content child.

**Protocol**
- Sort `g` and `s` ascending.
- If `s[j] >= g[i]` → child happy, advance **both** `i` and `j`.
- Else → cookie wasted on the current (smallest) child, advance **only** `j`.
- Answer = `i` (number of children we managed to satisfy).

---

## 🐌 Approach 1 — Brute Force (sort + `boolean[] used`)

Sort both arrays, then for each child linearly hunt for the **smallest still-unused**
cookie that satisfies them, claim it, and count. Same answer as optimal, just rescans
the cookies for every child.

- **Time:** `O(n*m)` (per child, scan up to all cookies)
- **Space:** `O(m)` (the `used` flags)

```java
public static int findContentChildrenBrute(int[] g, int[] s) {
    Arrays.sort(g);
    Arrays.sort(s);
    boolean[] used = new boolean[s.length];
    int count = 0;
    for (int child = 0; child < g.length; child++) {
        // find the smallest UNUSED cookie that can satisfy this child
        for (int cookie = 0; cookie < s.length; cookie++) {
            if (!used[cookie] && s[cookie] >= g[child]) {
                used[cookie] = true; // claim this cookie
                count++;
                break;               // child is happy, on to the next one
            }
        }
    }
    return count;
}
```

---

## ⚡ Approach 2 — Optimal (sort + two pointers)

After sorting, sweep children `i` and cookies `j` forward together. A cookie that fits
the current (smallest remaining) child satisfies them (`i++`); either way the cookie is
spent (`j++`). Discarding a too-small cookie is always safe — nobody pickier can use it.
`i` ends as the satisfied count.

- **Time:** `O(n log n + m log m)` (dominated by the two sorts)
- **Space:** `O(1)` (in-place, just two pointers)

```java
public static int findContentChildren(int[] g, int[] s) {
    Arrays.sort(g);
    Arrays.sort(s);
    int i = 0;
    int j = 0;
    while (i < g.length && j < s.length) {
        if (s[j] >= g[i]) {   // cookie satisfies child -> move to next child
            i++;
        }
        j++;                  // current cookie is now spent either way
    }
    return i;                 // i counts the content children
}
```

---

## 🗒️ Notes
- Mnemonic: **Greedy Two-Pointer Matchmaking** — sort both, smallest cookie feeds the
  least greedy child that it can.
- **Greedy proof intuition:** wasting the smallest fitting cookie on the least greedy
  child never costs you a future match — a bigger child could only have used a bigger cookie.
- **Pitfall:** always advance `j` (the cookie), even on a mismatch; a cookie too small for
  the current child is too small for everyone still waiting, so it must be discarded.
- **Pitfall:** the answer is the **child** pointer `i`, not `j` — `j` counts cookies consumed,
  including the ones thrown away.
