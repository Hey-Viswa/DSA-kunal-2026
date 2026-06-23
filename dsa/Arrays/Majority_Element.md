# Majority Element
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP001
> **Companies:** Amazon, Google
> **LeetCode:** [majority-element](https://leetcode.com/problems/majority-element/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of size n, find the element that appears more than n/2 times. You may assume the majority element always exists in the array.

## 🧠 Intuition & Visualization
The key insight is the **Boyer-Moore Voting Algorithm**: if you pair up every occurrence of the majority element with a different element, the majority element still survives because it appears more than half the time.

Think of it like a vote: every non-majority element cancels one majority vote, but since majority has > n/2 votes, it can never be fully cancelled.

| Index | Element | Candidate | Count | Reasoning |
|-------|---------|-----------|-------|-----------|
| 0 | 3 | 3 | 1 | new candidate |
| 1 | 2 | 3 | 0 | cancel |
| 2 | 3 | 3 | 1 | count reset, pick 3 again |
| 3 | 1 | 3 | 0 | cancel |
| 4 | 3 | 3 | 1 | pick 3 |

Array = [3, 2, 3, 1, 3] → candidate = 3 ✓

## 🐌 Brute Force
For each element, count its occurrences in the array. Return the one with count > n/2.
- **Time:** O(n²) · **Space:** O(1)

Alternative: use a HashMap to count frequencies.
- **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal
**Boyer-Moore Voting Algorithm** — maintain a `candidate` and a `count`. Traverse once: if count is 0 set current as candidate; if current equals candidate increment count, else decrement.
- **Time:** O(n) · **Space:** O(1)

## 🎤 How to Explain to the Interviewer
"We need to find the element appearing more than n/2 times. The brute force is O(n²) by checking frequency of every element. A HashMap brings it to O(n) time but O(n) space. The optimal is Boyer-Moore Voting: we keep a candidate and a count. We traverse once — if count drops to zero we switch candidate. At the end the candidate is our majority element because the majority element can never be completely cancelled out. Time is O(n), space is O(1). Edge case: the problem guarantees a majority element exists, so no extra verification pass is needed unless the problem says 'if exists'."

## 🔑 Pattern & Mnemonic
**Boyer-Moore Voting** — "The survivor of all cancellations must be the majority."
Mnemonic: **VOTE** — Variable (candidate), One pass, Tally (count), End result.

## ⚠️ Pitfalls
- If the problem does NOT guarantee a majority element, you must do a second pass to verify the candidate.
- Don't confuse n/2 with n/3 (a different, harder problem).
- Resetting count to 1 (not 0) when you set a new candidate.
- Integer overflow is not an issue here but watch for it in frequency counting with large arrays.

## ✍️ Your turn
1. Initialize `candidate = arr[0]`, `count = 1`.
2. Loop from index 1: if `count == 0` set `candidate = arr[i]`, `count = 1`; else if `arr[i] == candidate` increment count; else decrement count.
3. Return `candidate`.
4. (Optional) Verify candidate in a second pass if the problem doesn't guarantee majority exists.
5. Dry-run [2,2,1,1,1,2,2] in your notebook tracking candidate and count at each step.
