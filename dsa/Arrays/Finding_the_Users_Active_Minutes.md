# Finding the Users Active Minutes

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Arrays` · **ID:** Q077
> **Companies:** Atlassian
> **LeetCode:** [finding-the-users-active-minutes](https://leetcode.com/problems/finding-the-users-active-minutes/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

You are given a 2D array `logs` where `logs[i] = [id, time]` means user `id` performed an action at minute `time`. The User Active Minutes (UAM) for a user is the number of **unique** minutes they performed an action. Return an array `answer` of size `k+1` where `answer[j]` = number of users whose UAM equals `j` (1-indexed, answer[0] is always 0).

## 🧠 Intuition & Visualization

1. Group actions by user ID.
2. Count distinct minutes per user (use a Set per user).
3. Count how many users have each UAM value.

Example: `logs = [[0,5],[1,2],[0,2],[0,5],[1,3]]`, `k = 5`

| user | minutes | unique | UAM |
|------|---------|--------|-----|
| 0 | {5, 2, 5} | {5,2} | 2 |
| 1 | {2, 3} | {2,3} | 2 |

Both users have UAM = 2 → `answer[2] = 2`. Result: `[0,0,2,0,0,0]`

## 🐌 Brute Force

- Same as optimal — no significant alternative; naive approach is already O(n log n) sorting.
- **Time:** O(n) · **Space:** O(n)

## ⚡ Optimal

**Technique:** HashMap<user_id → HashSet<minute>> + frequency count.

1. Iterate over `logs`, build `Map<Integer, Set<Integer>>` — userId → set of unique minutes.
2. For each user, get `uam = set.size()`, increment `answer[uam]`.
3. Return `answer`.

**Time:** O(n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer

"The core task is finding unique active minutes per user. I use a HashMap from user ID to a HashSet of minutes — adding each log entry automatically deduplicates minutes. Then I iterate over all users, get their set size as their UAM, and increment the answer array at that index. Total time is O(n) for processing all logs, space is O(n) for the map and sets. Edge cases: k is given so answer has k+1 slots, and answer[0] is always 0 since UAM is at least 1 for any user who appears."

## 🔑 Pattern & Mnemonic

**Map of Sets for deduplication**: "When you need unique counts per group, map each group to a Set."

## ⚠️ Pitfalls

- UAM is 1-indexed in output: `answer[uam]` not `answer[uam-1]`.
- Don't count a user twice — the map naturally handles this since each user ID is a key.
- k is guaranteed ≥ max UAM, but double-check bounds if problem doesn't guarantee.
- answer[0] = 0 always (no user has 0 active minutes since they appear in logs).

## ✍️ Your turn

1. Create `HashMap<Integer, HashSet<Integer>> userMinutes`.
2. For each log `[id, t]`: `userMinutes.computeIfAbsent(id, x -> new HashSet<>()).add(t)`.
3. Init `int[] answer = new int[k+1]`.
4. For each user in map: `answer[userMinutes.get(id).size()]++`.
5. Dry-run `logs = [[1,1],[2,2],[2,3]]`, `k=4` in your notebook — verify answer array.
