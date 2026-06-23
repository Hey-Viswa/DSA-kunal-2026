# AP029 — Allocate Minimum Pages Book Allocation

> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Amazon, Google, Infosys, Microsoft
> **LeetCode:** [allocate-minimum-pages-book-allocation](https://leetcode.com/problems/allocate-minimum-pages-book-allocation/)
> **Status:** ✅ DONE · **Last solved:** 5/17/26 · **Revision 1:** PENDING

Given `n` books with page counts and `m` students, hand out **contiguous** blocks of
books so that the student carrying the **most pages** carries as **few as possible**.
Return that minimized maximum, or `-1` if `m > n` (a student would sit empty-handed).

---

## 🧠 Visualization

Books (Pages): `[12, 34, 67, 90]`, Students `m = 2`.
Search space for the *maximum page limit*: `low = 90` (fattest book), `high = 203` (sum).
We binary-search that range, greedily packing each student until they'd overflow.

| Iter | low | high | Mid (Limit) | isPossible? | Allocation                  | Action       |
|------|-----|------|-------------|-------------|-----------------------------|--------------|
| 1    | 90  | 203  | `146`       | Yes         | `[12 34 67] \| [90]`        | high = 145   |
| 2    | 90  | 145  | `117`       | Yes         | `[12 34 67] \| [90]`        | high = 116   |
| 3    | 90  | 116  | `103`       | No          | `[12 34] \| [67] \| [90]`   | low = 104    |
| 4    | 104 | 116  | `110`       | No          | `[12 34] \| [67] \| [90]`   | low = 111    |
| 5    | 111 | 116  | `113`       | Yes         | `[12 34 67] \| [90]`        | high = 112   |
| 6    | 111 | 112  | `111`       | No          | `[12 34] \| [67] \| [90]`   | low = 112    |
| 7    | 112 | 112  | `112`       | No          | `[12 34] \| [67] \| [90]`   | low = 113    |
| ✔    | —   | —    | —           | —           | `[12 34 67] \| [90]`        | **res = 113** |

**Protocol**
- **Range:** the answer lives in `[max(pages) .. sum(pages)]`.
- **Greedy check:** keep stuffing the current student until the next book would bust `maxLimit`, then start a new student.
- **Contiguous:** books are assigned strictly in given order — no reordering allowed.

---

## 🐌 Brute Force

The answer must be in `[max(pages) .. sum(pages)]`. So walk that range from the
bottom and return the **first** limit `isPossible` accepts — the first hit is, by
construction, the minimum. Correct and trivial, but re-checks `~(sum - max)` limits.

- **Time:** `O(range * n)` where `range = sum(pages) - max(pages)`
- **Space:** `O(1)`

```java
public static int findPagesBrute(int[] pages, int m) {
    int n = pages.length;
    if (m > n) return -1; // Edge Case: More students than books

    int low = 0;
    int high = 0;
    for (int p : pages) {
        low = Math.max(low, p); // smallest limit worth trying
        high += p;              // largest limit ever needed
    }

    // Walk candidates bottom-up; first feasible cap IS the minimum.
    for (int limit = low; limit <= high; limit++) {
        if (isPossible(pages, n, m, limit)) {
            return limit;
        }
    }
    return -1; // unreachable for valid input, kept for safety
}
```

---

## ⚡ Optimal

`isPossible` is **monotonic**: once a limit works, every larger limit works too.
That step-function screams binary search — hunt the smallest feasible limit inside
`[max(pages) .. sum(pages)]` with `O(log sum)` probes, each an `O(n)` greedy check.

- **Time:** `O(n * log sum)`
- **Space:** `O(1)`

```java
public static int findPages(int[] pages, int m) {
    int n = pages.length;
    if (m > n) return -1; // Edge Case: More students than books

    int low = 0;
    int high = 0;
    for (int p : pages) {
        low = Math.max(low, p); // A student must be able to carry the largest book
        high += p;              // One student could potentially carry all books
    }

    int res = -1;
    while (low <= high) {
        int mid = low + (high - low) / 2; // Testing this "Maximum Page Limit"

        if (isPossible(pages, n, m, mid)) {
            res = mid;       // Success! Store the potential answer
            high = mid - 1;  // Try to find a smaller maximum (Search Left)
        } else {
            low = mid + 1;   // Too small! Need a higher limit (Search Right)
        }
    }
    return res;
}
```

The shared greedy engine both approaches lean on:

```java
private static boolean isPossible(int[] arr, int n, int m, int maxLimit) {
    int studentCount = 1;
    int currentPageSum = 0;

    for (int i = 0; i < n; i++) {
        if (currentPageSum + arr[i] <= maxLimit) {
            currentPageSum += arr[i];
        } else {
            studentCount++;
            if (studentCount > m) return false;
            currentPageSum = arr[i];
        }
    }
    return true;
}
```

---

## 🎤 How to Explain to the Interviewer

"We need to distribute contiguous blocks of books to `m` students and minimize the maximum pages any one student reads — so we're minimizing a maximum, which is a classic binary-search-on-answer pattern.

My brute force is to scan every integer in `[max(pages)..sum(pages)]` and return the first one that passes a greedy feasibility check — that works but costs `O(range * n)` which blows up for large inputs.

The key insight is that `isPossible` is monotonic: if a page-limit of `X` works, then `X+1` also works. That gives us a sorted true/false step-function we can binary-search instead of scanning linearly.

So optimally I binary-search the limit: each probe greedily packs books into students and counts how many students we need. If the count fits within `m`, I record the answer and squeeze the upper bound; otherwise I raise the lower bound.

Time is `O(n log sum)`, space is `O(1)`.

Edge case I check first: if `m > n`, return `-1` immediately — you can't give every student at least one book."

---

## 🔑 Pattern & Mnemonic

**Pattern:** Binary Search on Answer — when `isPossible(x)` is monotonic (false → false → true → true), binary-search the *answer space*, not the array.

**Mnemonic:** "The Librarian's Puzzle — not searching a shelf, searching a *limit*."

---

## ⚠️ Pitfalls

- Set `low = max(pages)`, **not** `0`. Starting at `0` wastes probes on limits that can't even hold the largest single book.
- The `m > n` guard must come **first** — fewer books than students is impossible, so return `-1` before computing any range.
- The brute force and binary search return the **identical** value (`113` for the sample); binary search only changes *how fast* you reach it (`O(log sum)` probes vs. scanning every integer in the range).

---

## 🗒️ Notes

- Insight: the brute force and binary search return the **identical** value (`113` for the sample); binary search only changes *how fast* you reach it (`O(log sum)` probes vs. scanning every integer in the range).
