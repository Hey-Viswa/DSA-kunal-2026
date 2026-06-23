# Top K Frequent Words

> **Source:** Core Roadmap · **Difficulty:** `Medium` · **Topic:** `HeapPriorityQueue` · **ID:** Q080
> **Companies:** Atlassian
> **LeetCode:** [top-k-frequent-words](https://leetcode.com/problems/top-k-frequent-words/)
> **Status:** ⬜ TODO — solve it yourself

## 📘 Problem

Given an array of strings `words` and integer `k`, return the `k` most frequent words. Sort results by frequency descending; for ties, sort alphabetically ascending.

## 🧠 Intuition & Visualization

Count frequencies, then extract top k with the correct ordering.

Example: `words = ["i","love","leetcode","i","love","coding"]`, k=2

| word | freq |
|------|------|
| i | 2 |
| love | 2 |
| leetcode | 1 |
| coding | 1 |

Top 2 by freq desc, alpha asc on ties: "i" and "love" (both freq=2, "i" < "love"). Output: `["i","love"]`.

Using a **min-heap of size k** (ordered by freq asc, alpha desc for min-heap logic): keeps the best k candidates. At the end, poll heap and reverse.

## 🐌 Brute Force

- Count frequencies with HashMap. Sort all words by (freq desc, alpha asc). Return first k.
- **Time:** O(n log n) · **Space:** O(n)

## ⚡ Optimal

**Technique:** HashMap + min-heap of size k (log k per insertion).

1. Count frequencies: `Map<String, Integer> freq`.
2. Use a min-heap (PriorityQueue) with comparator: lower frequency first; if equal frequency, lexicographically greater first (so the worst candidate is at the top for easy removal).
3. For each word, add to heap. If size > k, poll (removes the least desired).
4. Poll all from heap, reverse the list → result.

**Time:** O(n log k) · **Space:** O(n) for freq map + O(k) for heap

## 🎤 How to Explain to the Interviewer

"I count word frequencies with a HashMap, then use a min-heap of size k. The heap orders by frequency ascending and alphabetically descending — so the 'worst' current top-k candidate sits at the top for eviction. After processing all words, the heap contains exactly the top k. I poll them out and reverse to get descending frequency order. Time is O(n log k), better than O(n log n) sort when k is small."

## 🔑 Pattern & Mnemonic

**Min-heap of size k for top-k**: "Keep k winners in the heap — evict the worst (top of min-heap) when exceeding k."

## ⚠️ Pitfalls

- Min-heap comparator for (freq desc, alpha asc) means heap-top should be: lowest freq first, and for equal freq, lexicographically largest (so it gets evicted). Comparator: `(a,b) -> freq[a] != freq[b] ? freq[a] - freq[b] : b.compareTo(a)`.
- After polling heap, order is reversed — must reverse the list.
- Don't add duplicates to heap; process each unique word once (or process all, heap handles it).
- k ≤ number of unique words guaranteed by constraints.

## ✍️ Your turn

1. Build `HashMap<String, Integer>` counting frequencies.
2. Create min-heap with comparator `(a,b) -> freq[a] == freq[b] ? b.compareTo(a) : freq[a] - freq[b]`.
3. Add each unique word; poll if size > k.
4. Collect heap into list; reverse; return.
5. Dry-run `["the","day","is","sunny","the","the","the","sunny","is","is"]`, k=4 in your notebook.
