# Q002 — Merge Sorted Array

> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Amazon
> **LeetCode:** [merge-sorted-array](https://leetcode.com/problems/merge-sorted-array/)
> **Status:** ✅ DONE · **Last solved:** 20/05/2026 · **Revision 1:** PENDING

Merge two sorted arrays `nums2` (length `n`) into `nums1` (length `m + n`, where the
last `n` slots are zero-padded buffer space). The result must be sorted and stored
**in place** inside `nums1`.

---

## 🧠 Visualization

Walk three pointers from the **back**: `i = m-1` (nums1 reader), `j = n-1` (nums2
reader), `x = m+n-1` (write head). Drop the larger tail into `nums1[x]` each step.

```
nums1 = [1, 2, 3, 0, 0, 0], m = 3
nums2 = [2, 5, 6],          n = 3
```

| Step | i | j | x | Comparison                | nums1 Result          |
|------|---|---|---|---------------------------|-----------------------|
| Init | 2 | 2 | 5 | –                         | `[1, 2, 3, 0, 0, 0]`  |
| 1    | 2 | 2 | 5 | `nums1[2]=3 < nums2[2]=6` | `[1, 2, 3, 0, 0, 6]`  |
| 2    | 2 | 1 | 4 | `nums1[2]=3 < nums2[1]=5` | `[1, 2, 3, 0, 5, 6]`  |
| 3    | 2 | 0 | 3 | `nums1[2]=3 > nums2[0]=2` | `[1, 2, 3, 3, 5, 6]`  |
| 4    | 1 | 0 | 2 | `nums1[1]=2 = nums2[0]=2` | `[1, 2, 2, 3, 5, 6]`  |
| 5    | 0 | 0 | 1 | `nums1[0]=1 < nums2[0]=2` | `[1, 2, 2, 3, 5, 6]`  |

End: `j` becomes `-1`, loop terminates. **Final:** `[1, 2, 2, 3, 5, 6]`.

**Protocol**
- Start `i = m-1`, `j = n-1`, `x = m+n-1`.
- While `i >= 0 && j >= 0`: write the **larger** of `nums1[i]` / `nums2[j]` into `nums1[x]`, decrement that reader and `x`.
- Flush any leftover `nums2` (`while j >= 0`); leftover `nums1` is already in place.

---

## 🐌 Brute Force

`nums1` already has `n` empty slots at the end. Pour all of `nums2` into those slots,
then call `Arrays.sort()` over the full `m + n` window and let the library untangle it.
Dead simple — but it throws away the fact that both inputs were already sorted.

- **Time:** `O((m + n) log(m + n))` (the sort dominates)
- **Space:** `O(1)` extra in user terms (sort may use `O(log n)` stack)

```java
public static void mergeBrute(int[] nums1, int m, int[] nums2, int n) {
    // Copy the n elements of nums2 into the empty tail of nums1.
    for (int k = 0; k < n; k++) {
        nums1[m + k] = nums2[k];
    }
    // Let the library sort do the heavy lifting over the full m + n window.
    Arrays.sort(nums1);
}
```

---

## ⚡ Optimal

Walk from the **back** so every write lands in an already-consumed or empty slot,
never clobbering an unread value. Compare the two tails, drop the larger into the
write head `x`, and step the matching reader. When `nums1` runs out, flush `nums2`'s
leftovers; `nums1`'s own leftovers are already sitting in their correct places.

- **Time:** `O(m + n)` (each element touched once)
- **Space:** `O(1)` (pure in-place, no auxiliary array)

```java
public static void merge(int[] nums1, int m, int[] nums2, int n) {
    int i = m - 1;
    int j = n - 1;
    int x = m + n - 1;

    // Merge from the back to utilize the buffer space without overwriting elements
    while (i >= 0 && j >= 0) {
        if (nums1[i] > nums2[j]) {
            nums1[x] = nums1[i];
            i--;
        } else {
            nums1[x] = nums2[j];
            j--;
        }
        x--;
    }

    // Copy remaining elements from nums2 if nums1 finishes first
    while (j >= 0) {
        nums1[x] = nums2[j];
        j--;
        x--;
    }
}
```

---

## 🎤 How to Explain to the Interviewer

"We're merging two sorted arrays in-place into `nums1`, which has extra zero-padded space at the end to hold `nums2`'s elements.

The naive approach would be to copy `nums2` into the tail of `nums1` and then call `Arrays.sort()` — that's O((m+n) log(m+n)) and wastes the fact that both arrays are already sorted.

The key insight is: if we fill from the **back**, we can never overwrite an element we haven't read yet, because the write pointer always trails behind the read pointer. That zero buffer at the end is our free scratch space.

So I use three pointers — `i` at the last real element of `nums1`, `j` at the last element of `nums2`, and `x` at the very end of `nums1`. Each step I compare `nums1[i]` and `nums2[j]`, place the larger at `nums1[x]`, and move that reader and `x` left. When the main loop ends, any leftover `nums2` elements get flushed in; `nums1` leftovers are already in position so I skip that flush.

This runs in O(m+n) time and O(1) space. Edge cases: if `m = 0`, the first loop never runs and the flush handles everything; if `n = 0`, nothing needs to happen at all."

---

## 🔑 Pattern & Mnemonic

**Pattern:** Three-Pointer Backwards Merge — when merging in-place into a buffer array, always fill from the tail to avoid overwriting unread data.

**Mnemonic:** "Read both tails, write the bigger one to the back." — Start at the end, never look forward.

---

## ⚠️ Pitfalls

- **Filling from the front** overwrites unread `nums1` values before they are compared — always go backward.
- **Flushing `nums1` leftovers** is unnecessary; only `nums2` needs a flush loop. Adding a second flush loop for `nums1` is harmless but signals a misunderstanding.
- **Off-by-one on initialization:** `i = m - 1`, not `m`; `x = m + n - 1`, not `m + n`.
- **Tie-breaking:** when `nums1[i] == nums2[j]`, placing either is correct — the `else` branch (placing `nums2[j]`) works fine.

---

## 🗒️ Notes

- **Why backward, not forward?** A forward merge would overwrite unread `nums1` values; filling from the back uses the zero buffer as scratch space, so no temp array is needed.
- **Only flush `nums2` leftovers.** If `nums1` empties first, remaining `nums2` values still need placing. If `nums2` empties first, remaining `nums1` values are already home — no second loop required.
- **Edge case:** `m = 0` means everything comes from `nums2`; the optimal loop handles it via the `while (j >= 0)` flush.
