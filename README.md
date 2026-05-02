# DSA 2026: FAANG + Product Company Prep

Structured, trackable roadmap for interview prep using this repository layout:
**company -> topic -> question file**.

## At a glance

| Track | Count | Purpose |
|---|---:|---|
| `Q###` | 151 | Core curated roadmap (foundation + progression) |
| `AP###` | 1034 | Company-mapped practice set |
| Total Java question files | 1185 | Full prep inventory |

## What this repo includes

- **Curated core roadmap:** 151 hand-picked questions (`Q###`) in recommended order.
- **Company-mapped practice:** 1000+ questions (`AP###`) grouped by company and topic.
- **Two trackers:** CSV for data, MD for clickable navigation.
- **Difficulty labels:** Auto-filled to reduce overwhelm during practice.

## Study plan (recommended order)

1. **Core first:** Complete `Q001` -> `Q151`
2. **Targeted practice:** Solve `AP###` for your target companies
3. **Revision cycles:** Repeat Graph, DP, Trees, Sliding Window, Heap, Binary Search

## Target companies

**FAANG-style focus:** Amazon, Google, Microsoft, Meta  
**Top product focus:** Adobe, Atlassian, Uber, Salesforce, Oracle, Apple, GoldmanSachs, Flipkart, Intuit, Nvidia, LinkedIn

## Repository layout

```text
dsa/
  <Company>/
    <Topic>/
      Q###_<Problem_Name>.java
      AP###_<Problem_Name>.java
```

## Trackers

- **CSV source:** `TODO_TRACKER.csv`
- **Clickable tracker:** `TODO_TRACKER.md`

The markdown tracker groups questions by company and shows:
- Difficulty (color-coded)
- **Direct:** Best-effort LeetCode problem link (synced via API).
- **Search:** Fallback search link if the direct link fails.
- **File:** Local Java file link.

## Update the tracker

Run the script to regenerate the CSV and MD after edits:

```bash
python3 tools/update_tracker_links.py
```

This script:
1. Syncs with the LeetCode API to retrieve valid problem slugs.
2. Uses fuzzy matching to link your local files to LeetCode.
3. Updates `TODO_TRACKER.csv` and `TODO_TRACKER.md`.


## Progress tracking (without CSV)

You can track directly from code files:
- **Unsolved:** file still has `// TODO: implement`
- **Solved:** replace TODO with full implementation

### PowerShell progress commands

```powershell
# Overall progress
$files = Get-ChildItem .\dsa -Recurse -Filter '*.java' | Where-Object { $_.Name -ne 'Main.java' }
$pending = ($files | Where-Object { Select-String -Path $_.FullName -Pattern '// TODO: implement' -Quiet }).Count
$done = $files.Count - $pending
"Done: $done / $($files.Count)"
```

```powershell
# Company-wise progress
Get-ChildItem .\dsa -Directory | ForEach-Object {
  $cfiles = Get-ChildItem $_.FullName -Recurse -Filter '*.java'
  if ($cfiles.Count -eq 0) { return }
  $cpending = ($cfiles | Where-Object { Select-String -Path $_.FullName -Pattern '// TODO: implement' -Quiet }).Count
  $cdone = $cfiles.Count - $cpending
  "{0}: {1}/{2}" -f $_.Name, $cdone, $cfiles.Count
}
```

```powershell
# Next 20 unsolved core questions
Get-ChildItem .\dsa -Recurse -Filter 'Q*.java' |
  Sort-Object Name |
  Where-Object { Select-String -Path $_.FullName -Pattern '// TODO: implement' -Quiet } |
  Select-Object -First 20 -ExpandProperty FullName
```

## Add a new question

1. Create the Java file under `dsa/<Company>/<Topic>/`.
2. Add a row to `TODO_TRACKER.csv`.
3. Re-run the tracker script to refresh `TODO_TRACKER.md`.

## Core roadmap checklist (`Q001`-`Q151`)

- [ ] Q001-Q015
- [ ] Q016-Q030
- [ ] Q031-Q045
- [ ] Q046-Q060
- [ ] Q061-Q075
- [ ] Q076-Q090
- [ ] Q091-Q105
- [ ] Q106-Q120
- [ ] Q121-Q135
- [ ] Q136-Q151

## Company checklist (`AP###`)

- [ ] Amazon
- [ ] Google
- [ ] Microsoft
- [ ] Meta
- [ ] Adobe
- [ ] Atlassian
- [ ] Uber
- [ ] Salesforce
- [ ] Oracle
- [ ] Apple
- [ ] GoldmanSachs
- [ ] Flipkart
- [ ] Intuit
- [ ] Nvidia
- [ ] LinkedIn

## Run

```bash
javac .\dsa\Main.java
java -cp . dsa.Main
```

