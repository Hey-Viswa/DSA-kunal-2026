# DSA 2026 Mandates

## Git & File Management
- **Always Track:** Always stage and commit all new Java files (`.java`), PDF assets, and tracker updates.
- **Commit Style:** Use Conventional Commits (e.g., `feat:`, `fix:`).
- **Auto-Sync:** Ensure `TODO_TRACKER.csv` and `TODO_TRACKER.md` are updated via the Python tool before committing.
- **Date Rule:** ALWAYS use the current system date (fetched via `date`) when marking a problem as `DONE` in the tracker. Never use placeholder or hardcoded dates.

## Implementation Standards
- Solve questions topic-wise and level-wise (Easy -> Medium -> Hard).
- Use local Java stubs under `dsa/`.
- **Mandatory Documentation:** Every new Java file MUST include:
    - `🧠 THE VISUALIZATION`: A text-based dry run or ASCII table showing how the logic processes an example input.
    - `🔱 THE [STRATEGY] PROTOCOL`: A numbered list of the core steps or rules followed in the implementation.
- **Package Declaration:** Do NOT include `package` statements in `.java` files to ensure they remain easily runnable in this environment.
