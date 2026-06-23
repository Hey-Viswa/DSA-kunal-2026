# Q042 — 4 Sum

> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** Arrays
> **Companies:** Microsoft
> **LeetCode:** [4sum](https://leetcode.com/problems/4sum/)
> **Status:** ✅ DONE · **Last solved:** 5/2/26 · **Revision 1:** PENDING

Given an array `nums` and a `target`, return **all unique quadruplets** `[a, b, c, d]`
such that `a + b + c + d == target`. No quadruplet may be repeated, and order inside
a quadruplet does not matter.

---

## 🧠 Visualization

Sort first, fix two **anchors** `i, j`, then send two **scouts** `L, R` inward — light
sum → `L++`, heavy sum → `R--`, exact → record + skip clones.

Sorted Array: `[-2, -1, 0, 0, 1, 2]`

| i  | j  | L  | R  | Sum                | Action                |
|----|----|----|----|--------------------|-----------------------|
| -2 | -1 | 0  | 2  | `-2-1+0+2 = -1`    | light → `L++`         |
| -2 | -1 | 0  | 2  | `-2-1+0+2 = -1`    | light → `L++`         |
| -2 | -1 | 1  | 2  | `-2-1+1+2 = 0`     | hit → **[-2,-1,1,2]** |
| -2 | 0  | 0  | 2  | `-2+0+0+2 = 0`     | hit → **[-2,0,0,2]**  |
| -2 | 0  | 1  | 1  | `L==R`             | scouts meet → stop    |
| -1 | 0  | 0  | 2  | `-1+0+0+1 = 0`     | hit → **[-1,0,0,1]**  |

**Protocol**
- **Sort** so the L/R two-pointer gradient is valid.
- **Nested anchors** `i, j` fix the leaders; **scouts** `L, R` solve the inner 2-Sum.
- **Duplicate guards** on `i, j, L, R` (skip `nums[x] == nums[x-1]`) kill clone squads.
- **Long cast** the 4-way sum to dodge `int` overflow.

---

## 🐌 Brute Force

Walk every quadruplet `i<j<k<l`, sum with a `long` cast, and on a hit drop the
**sorted** quadruplet into a `Set<List<Integer>>`. The Set silently absorbs duplicate
squads, so no manual skip rules are needed.

- **Time:** `O(n^4)` (four nested loops)
- **Space:** `O(k)` for the result set (`k` = number of quadruplets)

```java
public List<List<Integer>> fourSumBrute(int[] nums, int target) {
    Set<List<Integer>> set = new HashSet<>();
    int n = nums.length;

    // No squad possible without 4 bodies.
    if (n < 4) return new ArrayList<>();

    // Four anchors, no scouts — every combination gets weighed.
    for (int i = 0; i < n - 3; i++) {
        for (int j = i + 1; j < n - 2; j++) {
            for (int k = j + 1; k < n - 1; k++) {
                for (int l = k + 1; l < n; l++) {
                    // OVERFLOW TRAP: long sum dodges int overflow.
                    long sum = (long) nums[i] + nums[j] + nums[k] + nums[l];
                    if (sum == (long) target) {
                        // SORT the squad so {1,2,-1,2} & {-1,1,2,2} collapse to one.
                        List<Integer> quad =
                                Arrays.asList(nums[i], nums[j], nums[k], nums[l]);
                        Collections.sort(quad);
                        set.add(quad);
                    }
                }
            }
        }
    }
    return new ArrayList<>(set);
}
```

---

## ⚡ Optimal

Sort once, fix the two leaders `i, j`, then collapse the rest to a 2-Sum that the
`L`/`R` scouts solve in linear time. Inline skip rules on `i, j, L, R` squash
duplicate squads, so no `Set` is required.

- **Time:** `O(n^3)` (two nested anchors × linear scout sweep)
- **Space:** `O(1)` extra (ignoring the output list)

```java
public List<List<Integer>> fourSum(int[] nums, int target) {
    List<List<Integer>> res = new ArrayList<>();
    int n = nums.length;

    if (n < 4) return res;          // no squad possible
    Arrays.sort(nums);              // setup the gradient

    for (int i = 0; i < n - 3; i++) {
        if (i > 0 && nums[i] == nums[i - 1]) continue;       // clone leader
        for (int j = i + 1; j < n - 2; j++) {
            if (j > i + 1 && nums[j] == nums[j - 1]) continue; // clone 2nd-leader

            int L = j + 1, R = n - 1;                          // scouts
            while (L < R) {
                long sum = (long) nums[i] + nums[j] + nums[L] + nums[R];
                if (sum == (long) target) {
                    res.add(Arrays.asList(nums[i], nums[j], nums[L], nums[R]));
                    L++; R--;
                    while (L < R && nums[L] == nums[L - 1]) L++; // clone scout
                    while (L < R && nums[R] == nums[R + 1]) R--; // clone scout
                } else if (sum < (long) target) {
                    L++;   // too light
                } else {
                    R--;   // too heavy
                }
            }
        }
    }
    return res;
}
```

---

## 🎤 How to Explain to the Interviewer

"The problem asks for all unique quadruplets that sum to a target — essentially a k-Sum problem where k equals 4.

My brute-force baseline is four nested loops over every combination, collecting sorted quadruplets in a HashSet to deduplicate. That's O(n^4) time.

The key insight is that once the array is sorted, I can reduce 4-Sum to a 3-Sum, and 3-Sum to a 2-Sum. I fix two anchors i and j with outer loops, then use two pointers L and R on the remaining window to find the pair that completes the target. If the four-way sum is too small I advance L; if too large I retreat R.

The tricky parts are duplicates and overflow. I skip repeated values at each of the four positions — using the condition `i > 0` for the outer anchor but `j > i + 1` for the inner, because j starts at i+1 each time. For overflow I cast to long before adding, since four ints near Integer.MAX_VALUE can silently wrap.

Final complexity is O(n^3) time and O(1) extra space. Edge case: return empty immediately if n is less than 4."

---

## 🔑 Pattern & Mnemonic

**Pattern:** k-Sum reduction — sort once, fix (k-2) anchors with nested loops, solve the remaining 2-Sum with two pointers.

**Mnemonic:** **Bobsled Team** — 2 anchors (leaders) sit up front, 2 scouts (L, R) slide inward until they meet. Skip clone riders at every seat.

---

## ⚠️ Pitfalls

- Using `j > 0` instead of `j > i + 1` for the inner skip rule — wrongly skips the first valid `j` in each outer iteration.
- Forgetting the `long` cast — four ints near `Integer.MAX_VALUE` overflow silently and produce wrong sums.
- Not skipping duplicates for the L and R scouts after a hit — leads to duplicate quadruplets in output.
- Not guarding `n < 4` — accessing `n - 3` as a loop bound can go negative.

---

## 🗒️ Notes

- **Long cast the sum.** Four `int`s near `Integer.MAX_VALUE` overflow silently; the `(long)` cast (and casting `target` too) is the whole reason missed answers vanish.
- **Skip rules need the right starting condition:** `i > 0` for the outer anchor but `j > i + 1` for the inner — using `j > 0` would wrongly skip the first valid `j`.
- **Generalize:** this is k-Sum. Brute is `O(n^k)`; the sort + recurse-to-2-Sum pattern is `O(n^(k-1))`. 4-Sum is just 3-Sum with one extra fixed anchor.
