# Maximum Profit in Job Scheduling

> **Source:** Core Roadmap · **Difficulty:** `Hard` · **Topic:** `DynamicProgramming` · **ID:** Q083
> **Companies:** Atlassian
> **LeetCode:** [maximum-profit-in-job-scheduling](https://leetcode.com/problems/maximum-profit-in-job-scheduling/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

You have `n` jobs where `startTime[i]`, `endTime[i]`, and `profit[i]` describe each job. You can do at most one job at a time. Return the maximum profit from non-overlapping jobs.

## 🧠 Intuition & Visualization

Sort jobs by end time. For each job, decide: skip it (carry forward prev max profit) or take it (add its profit to the best profit achievable before its start time).

After sorting by end time:

| job | start | end | profit | max profit at end |
|-----|-------|-----|--------|-------------------|
| 0 | 1 | 2 | 50 | 50 |
| 1 | 3 | 5 | 10 | 60? |
| 2 | 6 | 19 | 5 | — |
| 3 | 2 | 100| 70 | — |

Example: jobs sorted by end: `(1,2,50), (3,5,10), (2,100,70), (6,19,5)`
`dp[i]` = max profit using jobs from 0..i.
For job `i`, binary search for the latest job that ends ≤ `startTime[i]`.

## 🐌 Brute Force

- Try all subsets of non-overlapping jobs. 2^n subsets.
- **Time:** O(2^n) · **Space:** O(n)

## ⚡ Optimal

**Technique:** Sort by end time + DP + binary search.

1. Create job triples `(end, start, profit)`, sort by end time.
2. `dp[i]` = max profit considering first `i` jobs (1-indexed). `dp[0] = 0`.
3. For job `i` (1-indexed): find `j` = largest index where `end[j] <= start[i]` using binary search.
4. `dp[i] = max(dp[i-1], dp[j] + profit[i])`.
5. Return `dp[n]`.

Binary search on sorted end times for the latest non-conflicting job.

**Time:** O(n log n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer

"This is the weighted job scheduling problem. I sort jobs by end time, then use DP where dp[i] is the max profit from the first i jobs. For each job I have two choices: skip it and carry dp[i-1], or take it and add its profit to the best profit achievable by time start[i]. I binary search the sorted end times to find the latest job that finishes by start[i] — that's the latest non-conflicting prefix. The transition is dp[i] = max(dp[i-1], dp[j] + profit[i]). O(n log n) time."

## 🔑 Pattern & Mnemonic

**Weighted interval scheduling = sort by end + DP + binary search**: "Sort by deadline, then for each job: skip or (binary search latest compatible + add profit)."

## ⚠️ Pitfalls

- Sort by **end** time, not start time.
- Binary search target: find last job with `end <= currentJob.start` (strictly ≤ start, not <).
- dp array is 1-indexed; `dp[0] = 0` is the base case (empty prefix).
- When no compatible job exists, `j = 0` and `dp[0] = 0` — taking the job alone.

## ✍️ Your turn

1. Zip start/end/profit into triples; sort by end time.
2. Build sorted end-time array for binary search.
3. Compute dp[1..n] with transition: `dp[i] = max(dp[i-1], dp[bisect_right(ends, start[i])] + profit[i])`.
4. Return `dp[n]`.
5. Dry-run `startTime=[1,2,3,3]`, `endTime=[3,4,5,6]`, `profit=[50,10,40,70]` in your notebook.
