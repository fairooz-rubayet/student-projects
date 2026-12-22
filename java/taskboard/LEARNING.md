# taskboard

**Difficulty:** Beginner  
**Location:** `java/taskboard/` in this consolidation; original repository: https://github.com/fairooz-rubayet/taskboard (history preserved via `git subtree`).

Kanban-style task board core with columns, WIP limits, and card moves. Pure Java.

## Learning objectives

- Kanban-style task board core with columns, WIP limits, and card moves.
- Pure Java.

## Run it

```bash
cd java/taskboard
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Test WIP-limit enforcement at the boundary.
2. Order cards by explicit priority within a column.
3. Add an archive action for completed columns.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
