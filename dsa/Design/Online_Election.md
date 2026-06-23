# Online Election
> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `Design` · **ID:** Q071
> **Companies:** Atlassian
> **LeetCode:** [online-election](https://leetcode.com/problems/online-election/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given lists `persons[]` and `times[]` (of equal length), where `persons[i]` cast a vote at `times[i]`, answer queries `q(t)`: who was leading at time `t` (ties go to the most recent voter)? Multiple queries must be answered efficiently.

## 🧠 Intuition & Visualization
Precompute: for each timestamp in `times[]`, who is leading right then? Store `leader[i]` = leader at `times[i]`. For a query `q(t)`, binary search in `times[]` to find the latest time <= t, return `leader` at that index.

persons = [0,1,1,0,0,1,0], times = [0,5,10,15,20,25,30]

| i | person voted | vote counts | leader | times[i] |
|---|-------------|-------------|--------|----------|
| 0 | 0 | {0:1} | 0 | 0 |
| 1 | 1 | {0:1,1:1} | 1 (tie→recent) | 5 |
| 2 | 1 | {0:1,1:2} | 1 | 10 |
| 3 | 0 | {0:2,1:2} | 0 (tie→recent) | 15 |
| 4 | 0 | {0:3,1:2} | 0 | 20 |
| 5 | 1 | {0:3,1:3} | 1 (tie→recent) | 25 |
| 6 | 0 | {0:4,1:3} | 0 | 30 |

query(12) → binary search finds times[2]=10, leader=1 → return 1.

## 🐌 Brute Force
For each query, replay all votes up to time t and compute the leader fresh.
**Time:** O(n) per query · **Space:** O(n)

## ⚡ Optimal (Precompute + Binary Search)
- In constructor: simulate votes chronologically, track vote counts and current leader, store `leader[i]` for each timestamp.
- In query: binary search `times[]` for largest index with `times[idx] <= t`, return `leader[idx]`.

**Constructor Time:** O(n) · **Query Time:** O(log n) · **Space:** O(n)

## 🎤 How to Explain to the Interviewer
"I precompute the leader at every vote timestamp in the constructor — O(n) time. For each vote I update the tally and check if the new voter now ties or beats the current leader (ties go to the most recent, so just >=). Then for each query I binary search in the times array to find the latest timestamp <= t and return the precomputed leader there. Query time is O(log n). Space is O(n). Edge cases: query at exactly a vote time, query before any vote (guaranteed t >= times[0] per constraints), multiple votes at the same time — process in order."

## 🔑 Pattern & Mnemonic
**Precompute answers at known events + binary search for queries.**
Mnemonic: "Build the history table offline; binary search at query time."

## ⚠️ Pitfalls
- Tie-breaking: when a vote ties the current leader, the new voter wins (most recent vote wins). So update leader if `voteCount[person] >= voteCount[currentLeader]`.
- Binary search: find the rightmost index where `times[idx] <= t` (upper_bound - 1 pattern).
- The times array is sorted and non-decreasing, making binary search valid.

## ✍️ Your turn
1. In constructor: build `int[] leader` array. Simulate with vote map and current leader tracking.
2. Update leader when `votes[persons[i]] >= votes[leader]`.
3. In `q(t)`: binary search `times[]` for largest index with `times[idx] <= t`.
4. Return `leader[idx]`.
5. Dry-run query(25) and query(26) on the example above.
