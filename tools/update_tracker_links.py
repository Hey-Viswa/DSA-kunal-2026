import csv
import json
import re
import os
import requests
from urllib.parse import quote

# Configuration
WORKSPACE_ROOT = "/mnt/c/Users/agent/projects/dsa/DSA-kunal-2026"
CSV_PATH = os.path.join(WORKSPACE_ROOT, "TODO_TRACKER.csv")
MD_PATH = os.path.join(WORKSPACE_ROOT, "TODO_TRACKER.md")

SUFFIX_TOKENS = {
    "bfs","dfs","dp","ll","bst","graph","graphs","tree","trees","linkedlist","linked","list",
    "array","arrays","string","strings","matrix","matrixgrid","grid","heap","priorityqueue","queue",
    "stack","greedy","slidingwindow","intervals","backtracking","design","dynamicprogramming","mathbit",
    "math","bit","bitmask","bitmanipulation","trie","foundational","foundation","hard","medium","easy"
}

SLUG_ALIASES = {
    "remove-duplicates-sorted-array": "remove-duplicates-from-sorted-array",
    "remove-duplicates-sorted-array-ii": "remove-duplicates-from-sorted-array-ii",
    "kth-row-of-pascals-triangle": "pascals-triangle-ii",
    "pascals-triangle": "pascals-triangle",
    "intersection-of-two-linked-lists": "intersection-of-two-linked-lists",
    "palindromic-linked-list": "palindrome-linked-list",
    "course-schedule-graph": "course-schedule",
    "lru-cache": "lru-cache",
    "missing-number": "missing-number",
    "merge-two-sorted-lists": "merge-two-sorted-lists",
    "last-stone-weight": "last-stone-weight",
    "partition-list": "partition-list",
    "k-most-frequent-elements": "top-k-frequent-elements",
    "k-frequent-elements": "top-k-frequent-elements",
    "top-k-frequent": "top-k-frequent-elements",
    "3-sum": "3sum",
    "4-sum": "4sum",
    "2-sum": "two-sum",
    "valid-parenthesis": "valid-parentheses",
    "remove-duplicates-from-sorted-array": "remove-duplicates-from-sorted-array",
    "remove-duplicates-from-sorted-array-ii": "remove-duplicates-from-sorted-array-ii"
}

def normalize_title(title):
    if not title: return ""
    # Remove Q###_ or AP###_
    t = re.sub(r'^[A-Z]+\d+[\s_]+', '', title)
    t = t.lower()
    t = re.sub(r'[^a-z0-9]+', ' ', t)
    # Handle common word variations
    t = t.replace("palindromic", "palindrome")
    t = t.replace("anagrams", "anagram")
    t = t.replace("swaps", "swap")
    t = t.replace("trees", "tree")
    t = t.replace("graphs", "graph")
    t = t.replace("arrays", "array")
    t = t.replace("strings", "string")
    t = re.sub(r'\s+', ' ', t).strip()
    return t

def tokenize_title(title):
    norm = normalize_title(title)
    if not norm: return set()
    return set(norm.split())

def trim_suffix_tokens(norm):
    if not norm: return ""
    tokens = norm.split()
    while len(tokens) > 2 and tokens[-1] in SUFFIX_TOKENS:
        tokens.pop()
    return " ".join(tokens)

def get_jaccard(set_a, set_b):
    if not set_a or not set_b: return 0
    intersection = len(set_a.intersection(set_b))
    union = len(set_a.union(set_b))
    return intersection / union if union > 0 else 0

def fetch_leetcode_problems():
    url = "https://leetcode.com/api/problems/all/"
    headers = {"User-Agent": "Mozilla/5.0"}
    try:
        print("Fetching LeetCode problems...")
        resp = requests.get(url, headers=headers, timeout=20)
        resp.raise_for_status()
        data = resp.json()
        items = []
        for p in data.get("stat_status_pairs", []):
            title = p["stat"]["question__title"]
            slug = p["stat"]["question__title_slug"]
            difficulty = {1: "Easy", 2: "Medium", 3: "Hard"}.get(p["difficulty"]["level"], "Unknown")
            norm = normalize_title(title)
            tokens = tokenize_title(title)
            items.append({
                "title": title,
                "slug": slug,
                "difficulty": difficulty,
                "norm": norm,
                "tokens": tokens
            })
        print(f"Fetched {len(items)} problems.")
        return items
    except Exception as e:
        print(f"LeetCode fetch failed: {e}")
        return []

def find_lc_match(question_title, lc_items):
    if not question_title or not lc_items: return None
    
    norm = normalize_title(question_title)
    # Direct match
    for item in lc_items:
        if item["norm"] == norm: return item
        
    trimmed = trim_suffix_tokens(norm)
    if trimmed and trimmed != norm:
        for item in lc_items:
            if item["norm"] == trimmed: return item
            
    # Fuzzy match
    tokens = tokenize_title(question_title)
    if not tokens: return None
    
    best = None
    best_score = 0.0
    for item in lc_items:
        # Jaccard score
        score = get_jaccard(tokens, item["tokens"])
        
        # Boost if one is a subset of the other
        if tokens.issubset(item["tokens"]) or item["tokens"].issubset(tokens):
            score += 0.2
            
        if score > best_score:
            best_score = score
            best = item
            
    if best_score >= 0.45:
        return best
    return None

def build_search_url(title):
    clean = re.sub(r'[^a-zA-Z0-9 ]+', '', title)
    return f"https://www.google.com/search?q={quote(clean + ' leetcode')}"

def build_direct_url(title):
    norm = normalize_title(title)
    trimmed = trim_suffix_tokens(norm)
    slug = trimmed.replace(" ", "-")
    if slug in SLUG_ALIASES:
        slug = SLUG_ALIASES[slug]
    return f"https://leetcode.com/problems/{slug}/"

def format_difficulty(difficulty):
    colors = {"Easy": "#1b7f3a", "Medium": "#b36b00", "Hard": "#b00020"}
    color = colors.get(difficulty, "#666666")
    return f'<span style="color:{color};font-weight:600">{difficulty}</span>'

def main():
    if not os.path.exists(CSV_PATH):
        print(f"Error: {CSV_PATH} not found.")
        return

    lc_items = fetch_leetcode_problems()
    
    rows = []
    with open(CSV_PATH, "r", encoding="utf-8") as f:
        reader = csv.DictReader(f)
        fieldnames = list(reader.fieldnames)
        for row in reader:
            rows.append(row)

    # Ensure columns exist
    for col in ["Difficulty", "LeetCodeUrl", "LeetCodeSearchUrl"]:
        if col not in fieldnames:
            # Insert after Question if possible
            if "Question" in fieldnames:
                idx = fieldnames.index("Question") + 1
                fieldnames.insert(idx, col)
            else:
                fieldnames.append(col)

    matched = 0
    for row in rows:
        q = row["Question"]
        match = find_lc_match(q, lc_items)
        
        if match:
            row["LeetCodeUrl"] = f"https://leetcode.com/problems/{match['slug']}/"
            matched += 1
            if not row.get("Difficulty") or row["Difficulty"] in ["Unknown", "Medium", ""]:
                row["Difficulty"] = match["difficulty"]
        else:
            row["LeetCodeUrl"] = build_direct_url(q)
            # Basic difficulty guess if still empty
            if not row.get("Difficulty") or row["Difficulty"] == "Unknown":
                row["Difficulty"] = "Medium"
        
        row["LeetCodeSearchUrl"] = build_search_url(q)

    # Write CSV
    with open(CSV_PATH, "w", encoding="utf-8", newline="") as f:
        writer = csv.DictWriter(f, fieldnames=fieldnames)
        writer.writeheader()
        writer.writerows(rows)

    # Generate Markdown
    md_lines = [
        "# DSA Master Roadmap",
        "",
        "Progressive learning path: Solve **Easy** to build confidence, **Medium** for interview patterns, and **Hard** for FAANG mastery.",
        "",
        "## Topic Progression",
        ""
    ]

    # Logical Learning Order
    topic_order = [
        "Arrays", "Strings", "MathBit", "SlidingWindow", "TwoPointers", 
        "LinkedList", "StackQueue", "Trees", "HeapPriorityQueue", 
        "BinarySearch", "Greedy", "Backtracking", "Graphs", 
        "DynamicProgramming", "Design", "Intervals", "MatrixGrid"
    ]

    # Get all unique topics from data
    all_topics = sorted(list(set(r["TopicFolder"] for r in rows)))
    # Filter out empty or Unspecified
    all_topics = [t for t in all_topics if t and t != "Unspecified"]
    
    # Final order: predefined ones first, then any remaining
    final_topic_order = [t for t in topic_order if t in all_topics]
    final_topic_order += [t for t in all_topics if t not in topic_order]

    # Add index links
    index_links = []
    for topic in final_topic_order:
        slug = topic.lower().replace(" ", "-")
        index_links.append(f"[{topic}](#{slug})")
    md_lines.append(" > ".join(index_links))
    md_lines.append("")

    diff_order = {"Easy": 1, "Medium": 2, "Hard": 3, "Unknown": 4}

    for topic in final_topic_order:
        md_lines.append(f"## {topic}")
        md_lines.append("")
        md_lines.append("| Difficulty | Question | Companies | Links | Status |")
        md_lines.append("|---|---|---|---|---|")
        
        topic_rows = [r for r in rows if r["TopicFolder"] == topic]
        
        # Consolidate duplicates: group by normalized question title
        unique_questions = {}
        for r in topic_rows:
            q_key = normalize_title(r["Question"])
            if q_key not in unique_questions:
                unique_questions[q_key] = {
                    "Difficulty": r["Difficulty"],
                    "Question": r["Question"],
                    "Companies": set([r["CompanyFolder"]]),
                    "LeetCodeUrl": r["LeetCodeUrl"],
                    "LeetCodeSearchUrl": r["LeetCodeSearchUrl"],
                    "FilePath": r["FilePath"],
                    "Status": r["Status"],
                    "TrackId": r["TrackId"] # Keep one ID for reference
                }
            else:
                unique_questions[q_key]["Companies"].add(r["CompanyFolder"])
                # If one entry is solved, mark as solved
                if r["Status"] == "DONE":
                    unique_questions[q_key]["Status"] = "DONE"

        # Sort consolidated rows: Difficulty (E->M->H) -> Question
        sorted_qs = sorted(unique_questions.values(), 
                          key=lambda x: (diff_order.get(x["Difficulty"], 99), x["Question"]))
        
        for q in sorted_qs:
            diff_cell = format_difficulty(q["Difficulty"])
            # Format companies as small tags/text
            sorted_companies = sorted(list(q["Companies"]))
            comp_cell = ", ".join([f"`{c}`" for t, c in enumerate(sorted_companies)])
            
            links_cell = f"[Direct]({q['LeetCodeUrl']}) / [Search]({q['LeetCodeSearchUrl']}) / [File]({q['FilePath']})"
            md_lines.append(f"| {diff_cell} | **{q['Question']}** | {comp_cell} | {links_cell} | {q['Status']} |")
        
        md_lines.append("")

    with open(MD_PATH, "w", encoding="utf-8") as f:
        f.write("\n".join(md_lines))

    print(f"Done! Matched {matched} problems from LeetCode API.")

if __name__ == "__main__":
    main()
