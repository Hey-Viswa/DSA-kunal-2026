# Minimum index sum of two lists
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** Q113
> **Companies:** Adobe
> **LeetCode:** [minimum-index-sum-of-two-lists](https://leetcode.com/problems/minimum-index-sum-of-two-lists/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given two arrays of strings `list1` and `list2` representing restaurant preferences, return the list of common restaurants with the least index sum. If multiple have the same minimum index sum, return all of them.

## 🧠 Intuition & Visualization
Build a hash map of list1 with each string's index. Scan list2 looking up common strings and compute index sums.

list1 = ["Shogun","Tapioca Express","Burger King","KFC"]
list2 = ["Piatti","The Grill at Torrey Pines","Hungry Hunter Steakhouse","Shogun"]

| list2[j] | in map? | i+j sum | min so far |
|----------|---------|---------|-----------|
| "Piatti" | no | — | ∞ |
| "The Grill..." | no | — | ∞ |
| "Hungry Hunter..." | no | — | ∞ |
| "Shogun" | yes, i=0 | 0+3=3 | 3 |

Result: ["Shogun"].

## 🐌 Brute Force
Nested loop: for each string in list1, scan list2 for a match. **Time: O(n·m)** / **Space: O(1)**. Works but avoidable.

## ⚡ Optimal
**Hash map:**
1. Map each string in list1 to its index.
2. Init minSum = INF, result = [].
3. For j, string in list2: if in map, indexSum = map[string] + j. If < minSum: minSum=indexSum, result=[string]. If == minSum: result.append(string).
4. Return result.

**Time: O(n + m)** / **Space: O(n)** for map.

## 🎤 How to Explain to the Interviewer
"I want common restaurants with the minimum combined index. I build a hash map from list1 mapping each restaurant to its index. Then I scan list2: for each restaurant present in the map, I compute the sum of its list1-index and list2-index. I track the minimum such sum and collect all restaurants achieving it. If a new minimum is found I reset the result list; if it equals the current minimum I append. O(n+m) time and O(n) space. Edge cases: no common restaurants → empty result (problem guarantees at least one common); tie in sum → return all tied restaurants."

## 🔑 Pattern & Mnemonic
**"Hash one list, scan the other, track min-sum winners"**. Mnemonic: *map left list, walk right list, the cheapest combined position wins.*

## ⚠️ Pitfalls
- Reset result list when a strictly smaller sum is found (don't just append).
- When sum equals minSum, append to existing result (don't reset).
- The problem guarantees at least one common string — no need to handle empty result, but be safe.
- Case sensitivity: strings are compared as-is — don't lowercase.

## ✍️ Your turn
1. Build map: list1[i] → i.
2. minSum = INF, result = [].
3. For j, s in enumerate(list2): if s in map → compute sum; update result based on comparison.
4. Return result.
5. Dry-run the example above in your notebook — trace map lookup and sum computation.
