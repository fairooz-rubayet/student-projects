# sudokusolver

**Difficulty:** Beginner  
**Location:** `java/sudokusolver/` in this consolidation; original repository: https://github.com/fairooz-rubayet/sudokusolver (history preserved via `git subtree`).

Sudoku solver and puzzle generator using backtracking. Pure Java, no dependencies.

## Learning objectives

- Sudoku solver and puzzle generator using backtracking.
- Pure Java, no dependencies.

## Run it

```bash
cd java/sudokusolver
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Check generated puzzles have a unique solution.
2. Generate by difficulty (givens count) and test the counts.
3. Detect contradictory puzzles and report no-solution instead of hanging.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
