# 🛡️ DSA 2026: THE ELITE ARCHITECT STRIKE
> **FAANG + Tier-1 Product Company Roadmap**

---

## 🔥 ACTIVE DASHBOARD: 75-DAY GRIND
| Metric | Status |
| :--- | :--- |
| **Current Goal** | `AP-AP063 Re-Indexing Strike` |
| **Latest Win** | `AP072 - 1st Non-Repeating in Stream` 🧹 |
| **Next Target** | `AP071 - Valid Parenthesis` 🧠 |
| **Focus** | Stack Psychology & Symmetry |

---

## 🔱 THE ARCHITECT'S PHILOSOPHY (SENTINEL PROTOCOL)
- **Understanding > Implementation:** Logic first, syntax second.
- **The Trinity:** Every problem follows: **ADD -> CLEAN -> ANSWER**.
- **The Bank Line:** We use real-world analogies to bypass complexity.
- **No Sugarcoat:** We don't solve for "Easy", we solve for "Scale".

---

## 📊 PROJECT METRICS
| Track | Count | Purpose |
| :--- | :--- | :--- |
| `Q###` | 151 | **Core Foundation** (Non-negotiable) |
| `AP###` | 1034 | **Company-Mapped Strike Set** |
| **Total** | **1185** | Full Prep Inventory |

---

## 📂 REPOSITORY ARCHITECTURE
```text
dsa/
  ├── <Company>/         # Target-specific strikes (Amazon, Google, etc.)
  │   └── <Topic>/       # Modular logic (Arrays, Trees, DP)
  │       ├── Q###_*.java  # Core Roadmap Files
  │       └── AP###_*.java # Company-Specific Practice
```

---

## 🛠️ AUTOMATION & TRACKING
- **CSV Source:** `TODO_TRACKER.csv` (The Ground Truth).
- **Clickable Hub:** `TODO_TRACKER.md` (Navigation).

**Sync Command:**
```bash
python3 tools/update_tracker_links.py
```

---

## ⚡ PROGRESS COMMANDS (POWERSHELL)

**Check Overall Progress:**
```powershell
$files = Get-ChildItem .\dsa -Recurse -Filter '*.java' | Where-Object { $_.Name -ne 'Main.java' }
$pending = ($files | Where-Object { Select-String -Path $_.FullName -Pattern '// TODO: implement' -Quiet }).Count
$done = $files.Count - $pending
"Done: $done / $($files.Count)"
```

**Company-wise Status:**
```powershell
Get-ChildItem .\dsa -Directory | ForEach-Object {
  $cfiles = Get-ChildItem $_.FullName -Recurse -Filter '*.java'
  if ($cfiles.Count -eq 0) { return }
  $cpending = ($cfiles | Where-Object { Select-String -Path $_.FullName -Pattern '// TODO: implement' -Quiet }).Count
  $cdone = $cfiles.Count - $cpending
  "{0}: {1}/{2}" -f $_.Name, $cdone, $cfiles.Count
}
```

---

## ✅ MILESTONE CHECKLISTS

### 🏎️ Core Roadmap (Q001-Q151)
- [ ] Q001-Q030 | Foundation
- [ ] Q031-Q060 | Intermediate Logic
- [ ] Q061-Q090 | Advanced Data Structures
- [ ] Q091-Q120 | System Design & Hard Logic
- [ ] Q121-Q151 | The Final Polish

### 🏢 Company Strikes (AP###)
- [ ] Amazon | Google | Microsoft | Meta
- [ ] Adobe | Atlassian | Uber | Salesforce
- [ ] Oracle | Apple | GoldmanSachs | Nvidia
- [ ] LinkedIn | Intuit | Flipkart | PayPal

---

## 🏗️ EXECUTION
```bash
javac .\dsa\Main.java
java -cp . dsa.Main
```
