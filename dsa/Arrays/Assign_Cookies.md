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

## 🧠 Visualization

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

## 🐌 Brute Force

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

## ⚡ Optimal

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

## 🎤 How to Explain to the Interviewer

"We want to maximize satisfied children — each child needs a cookie at least as big as their greed factor, and one cookie can only go to one child.

My first instinct is brute force: sort both arrays, then for each child scan the cookie list and grab the smallest one that fits — O(n*m) because of the nested scan.

The key insight is: if I sort both arrays, the smallest cookie that can satisfy the least greedy child is the best choice for them — giving them a bigger cookie wastes it on someone who didn't need it.

So the optimal approach is a two-pointer sweep: pointer `i` tracks children, pointer `j` tracks cookies. If `s[j] >= g[i]`, the child is satisfied and I advance both pointers. Otherwise the cookie is too small for this child — and since the array is sorted, it's too small for every remaining child too — so I discard it and advance only `j`.

Time is O(n log n + m log m) for the sorts, O(1) space since I only use two integer pointers.

Edge cases: all cookies too small for any child returns 0; more cookies than children — the extra cookies are simply unused and the answer is the total number of children."

---

## 🔑 Pattern & Mnemonic

**Pattern:** Greedy Two-Pointer Matchmaking — sort both sides, match the smallest available resource to the smallest requirement that it can satisfy.

**Mnemonic:** "Least greedy child, smallest fitting cookie — sort both, sweep together."

---

## ⚠️ Pitfalls

- Always advance `j` (the cookie pointer), even on a mismatch — a cookie too small for the current child is too small for everyone still waiting, so it must be discarded.
- The answer is the **child** pointer `i`, not `j` — `j` counts cookies consumed including the ones thrown away.

---

## 🗒️ Notes

- **Greedy proof intuition:** wasting the smallest fitting cookie on the least greedy child never costs you a future match — a bigger child could only have used a bigger cookie.
