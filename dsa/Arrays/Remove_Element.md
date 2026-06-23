# Remove Element
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** Q125
> **Companies:** Adobe
> **LeetCode:** [remove-element](https://leetcode.com/problems/remove-element/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array `nums` and a value `val`, remove all occurrences of `val` in-place. Return `k`, the count of elements not equal to `val`. The first `k` elements of `nums` must contain the non-val elements (order doesn't matter).

## 🧠 Intuition & Visualization
Use a write pointer `k` that only advances when a non-val element is found. Think of `k` as pointing to the next "available slot" for a valid element.

**Example:** `nums = [3,2,2,3]`, `val = 3`

| i | nums[i] | == val? | k before | Action | k after |
|---|---------|---------|----------|--------|---------|
| 0 | 3 | yes | 0 | skip | 0 |
| 1 | 2 | no | 0 | nums[0]=2 | 1 |
| 2 | 2 | no | 1 | nums[1]=2 | 2 |
| 3 | 3 | yes | 2 | skip | 2 |

Result: k=2, nums = [2,2,_,_]. Return 2.

## 🐌 Brute Force
Shift elements left each time a val is found — O(n²) due to repeated shifting.

- **Time:** O(n²)
- **Space:** O(1)

## ⚡ Optimal
**Two-pointer (overwrite pattern):**
1. Initialize `k = 0`.
2. For each element `x` in nums: if `x != val`, write `nums[k] = x`, then `k++`.
3. Return `k`.

- **Time:** O(n)
- **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"I use a single write pointer `k`. I scan through the array and whenever I find an element that's not equal to `val`, I copy it to position `k` and increment `k`. Elements equal to `val` are simply skipped. At the end, the first `k` positions contain all the valid elements. This is O(n) time, O(1) space, and it's in-place with exactly one pass."

## 🔑 Pattern & Mnemonic
**Overwrite/filter pattern** — write pointer collects valid elements.
Mnemonic: *"Copy the keepers to the front, ignore the rest."*

## ⚠️ Pitfalls
- Order doesn't matter for this problem — no need to preserve relative order (though this approach does).
- The elements beyond index k can be anything — the judge only checks `nums[0..k-1]`.
- The write pointer `k` is also the return value (count of valid elements).
- Handle empty array: return 0 immediately.

## ✍️ Your turn
1. Initialize k=0.
2. For i from 0 to n-1: if nums[i] != val, set nums[k++] = nums[i].
3. Return k.
4. Dry-run `[3,2,2,3]` with val=3 in your notebook.
5. Also try all-same `[2,2,2]` with val=2 → should return 0.
