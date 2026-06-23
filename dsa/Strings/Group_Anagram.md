# Group Anagram
> **Source:** Core Roadmap · **Difficulty:** `Easy` · **Topic:** `Strings` · **ID:** Q009
> **Companies:** Adobe, Amazon, Samsung
> **LeetCode:** [group-anagrams](https://leetcode.com/problems/group-anagrams/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an array of strings, group all anagrams together. Two strings are anagrams if one is a rearrangement of the other's characters. Return a list of groups (any order within groups/across groups is acceptable).

## 🧠 Intuition & Visualization
The key insight: two strings are anagrams if and only if their **sorted versions are identical**. So `"eat"`, `"tea"`, `"ate"` all sort to `"aet"` — use that as a hash map key to bucket them together.

| String | Sorted Key | Group |
|--------|-----------|-------|
| "eat"  | "aet"     | A     |
| "tea"  | "aet"     | A     |
| "tan"  | "ant"     | B     |
| "ate"  | "aet"     | A     |
| "nat"  | "ant"     | B     |
| "bat"  | "abt"     | C     |

Map: `{"aet": ["eat","tea","ate"], "ant": ["tan","nat"], "abt": ["bat"]}` → return values.

## 🐌 Brute Force
Compare every pair of strings: for each pair check if they're anagrams by sorting both. Group accordingly.
- **Time:** O(n² · k log k) where k = max string length  
- **Space:** O(n·k)

## ⚡ Optimal
Use a **HashMap** with sorted string as key. For each string, sort its characters to get the key, then append the original string to that key's list.
- **Time:** O(n · k log k) — sorting each of n strings of length k  
- **Space:** O(n · k) — storing all strings in the map

Steps:
1. Create `HashMap<String, List<String>>`
2. For each string, sort its characters → `key`
3. `map.computeIfAbsent(key, x -> new ArrayList<>()).add(str)`
4. Return `map.values()`

Alternative: use character frequency array (26 ints) as key for O(n·k) time.

## 🎤 How to Explain to the Interviewer
"We're given a list of strings and need to group anagrams together. The brute force would compare every pair in O(n²·k log k). The key insight is that all anagrams of a word produce the **same string when sorted** — so I can use a HashMap where the key is the sorted version of each word. I iterate once through the array, sort each word in O(k log k), and bucket it. Total time is O(n·k log k) and space is O(n·k). Edge cases: single-character strings each form their own group, and empty string maps to a group of empty strings."

## 🔑 Pattern & Mnemonic
**Canonical form as hash key** — transform each element into a normalized representative form (sorted chars) to group equivalent items.

Mnemonic: *"Sort to court the group."*

## ⚠️ Pitfalls
- Forgetting that the same word appearing twice should appear twice in the same group
- Using mutable arrays as HashMap keys (use `Arrays.toString(freq)` or sort-to-string)
- Not handling empty string `""` — it's a valid anagram of itself
- Assuming all lowercase; clarify character set with interviewer

## ✍️ Your turn
1. Create a HashMap of `String → List<String>`
2. For each string in input: sort its characters, use sorted string as key
3. Append original string to `map.get(key)`
4. Return `new ArrayList<>(map.values())`
5. Dry-run `["eat","tea","tan","ate","nat","bat"]` in your notebook — draw the map state after each insertion
