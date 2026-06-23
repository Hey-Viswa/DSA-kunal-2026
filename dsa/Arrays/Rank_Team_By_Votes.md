# Rank Teams By Votes

> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** Q079
> **Companies:** Atlassian
> **LeetCode:** [rank-teams-by-votes](https://leetcode.com/problems/rank-teams-by-votes/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

In an election, voters rank teams. `votes[i]` is a string where the j-th character is the team ranked j-th by voter i. Rank all teams: higher rank at position 1 beats lower. Ties at position 1 go to position 2, etc. Ties at all positions → alphabetical order.

## 🧠 Intuition & Visualization

Build a 2D count array: `rank_count[team][position]` = number of votes team got at that position.

Example: `votes = ["ABC","ACB","ABC","ACB","ACB"]` (3 teams A,B,C; 5 voters)

| team | pos0 | pos1 | pos2 |
|------|------|------|------|
| A | 5 | 0 | 0 |
| B | 0 | 2 | 3 |
| C | 0 | 3 | 2 |

Compare by pos0 first: A wins. Then B vs C: tie at pos0=0, pos1: C=3 > B=2 → C before B. Result: "ACB".

Sort teams using a custom comparator that compares rank_count arrays lexicographically, with alphabetical tie-break.

## 🐌 Brute Force

- For each pair of teams, compare position by position. O(n * m²) to sort.
- **Time:** O(m² * n) where m=teams, n=voters · **Space:** O(m*n)

## ⚡ Optimal

**Technique:** Count matrix + custom sort.

1. Let `m` = number of teams (length of votes[0]).
2. Build `int[26][m]` count array. For each vote string, for each position j, increment `count[team][j]`.
3. Sort the team characters using comparator: compare `count[a][0..m-1]` vs `count[b][0..m-1]` lexicographically descending; on full tie, use `a - b` (alphabetical).
4. Collect sorted characters as result string.

**Time:** O(n*m + m² log m) · **Space:** O(m²)

## 🎤 How to Explain to the Interviewer

"I build a vote count matrix: for each team and each rank position, count how many voters placed that team there. Then I sort the teams with a custom comparator that compares their count arrays position by position in descending order — a team with more first-place votes beats one with fewer, breaking ties by second place, and so on. Alphabetical order breaks the final tie. Total time is O(n*m) to build counts and O(m² log m) to sort, where n is voter count and m is team count."

## 🔑 Pattern & Mnemonic

**Custom sort with multi-key comparator**: "Build a score vector per candidate, then sort by that vector descending."

## ⚠️ Pitfalls

- Teams are characters from votes[0] only — not all 26 letters.
- Tie-break must be alphabetical ascending (smaller char wins), so comparator ends with `a - b`.
- Count arrays are compared descending: `count[b][j] - count[a][j]` in comparator.
- All voters rank all teams (complete ranking), so no missing position counts.

## ✍️ Your turn

1. Extract teams from `votes[0]`; build `count[team_char][position]`.
2. Process all votes: for each vote, for each position j, `count[vote.charAt(j)][j]++`.
3. Create list of team chars; sort with comparator.
4. Build result string from sorted list.
5. Dry-run `["BCA","CAB","CBA","ABC","ACB","BAC"]` in your notebook — build count matrix and verify output "ABC".
