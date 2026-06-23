# K most Frequent Elements
> **Source:** Apna Sheet · **Difficulty:** `Easy` · **Topic:** `Arrays` · **ID:** AP123
> **Companies:** Adobe, Amazon, Apple, Google, Hive, Infosys, Meta, Oracle, Tcs
> **LeetCode:** [top-k-frequent-elements](https://leetcode.com/problems/top-k-frequent-elements/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem
Given an integer array and an integer k, return the k most frequent elements. The answer can be in any order. The answer is guaranteed to be unique (no two elements have the same frequency tie for the k-th spot).

## 🧠 Intuition & Visualization
Count frequencies with a HashMap. Then find the top-k by frequency. Three approaches: sort by frequency (O(N log N)), min-heap of size k (O(N log k)), or bucket sort by frequency (O(N)).

Example: `nums = [1,1,1,2,2,3]`, k=2

| Element | Frequency |
|---------|-----------|
| 1       | 3         |
| 2       | 2         |
| 3       | 1         |

Min-heap approach (size k=2):  
- Push (3,1): heap = [(3,1)]  
- Push (2,2): heap = [(2,2),(3,1)]  
- Push (1,3): heap size = 3 > k → pop min: pop (1,3)... wait, min-heap by freq: pop (1,3)? No — heap = [(1,3),(2,2),(3,1)]; pop (1,3). Heap = [(2,2),(3,1)].  
Result: elements 1 and 2.

## 🐌 Brute Force
Count frequencies, sort all elements by frequency descending, return first k.
- **Time:** O(N log N) · **Space:** O(N)

## ⚡ Optimal Option 1
Min-heap of size k (keyed by frequency). For each (element, freq), push to heap; if size > k, pop the minimum.
- **Time:** O(N log k) · **Space:** O(N + k)

## ⚡ Optimal Option 2 (O(N))
Bucket sort by frequency. Create an array of lists indexed 0..N (bucket[i] = elements with frequency i). Scan from N down to 1, collect k elements.
- **Time:** O(N) · **Space:** O(N)

## 🎤 How to Explain to the Interviewer
"First, count frequencies with a HashMap in O(N). Then to find top-k: sorting by frequency is O(N log N). Better: maintain a min-heap of size k — push each element, pop when size exceeds k; this gives O(N log k). Best: bucket sort — index buckets by frequency, scan from high to low, collect k elements in O(N). I'd use the heap for general top-k problems, or bucket sort if the interviewer wants O(N). Edge cases: k = n (return all), all same frequency."

## 🔑 Pattern & Mnemonic
**Pattern:** Frequency map + min-heap (size k) OR bucket sort  
**Mnemonic:** "Count → Rank → Pick top k. Heap keeps the best k candidates alive."

## ⚠️ Pitfalls
- Min-heap, not max-heap — we want to eject the least frequent among our k candidates.
- Bucket sort index: max frequency can be N (all elements same), so bucket needs size N+1.
- For the bucket approach: collect from the back (highest frequency first).
- Return elements, not frequencies.

## ✍️ Your turn
1. Build `Map<Integer, Integer> freq` from nums.
2. Create min-heap ordered by frequency.
3. For each entry in freq map: push to heap. If heap.size() > k, poll (removes lowest frequency).
4. Extract all elements from heap into result array.
5. Dry-run on `[4,1,1,1,2,2,3]`, k=2 in your notebook — expect [1,2].
