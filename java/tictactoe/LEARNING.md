# tictactoe

**Difficulty:** Beginner  
**Location:** `java/tictactoe/` in this consolidation; original repository: https://github.com/fairooz-rubayet/tictactoe (history preserved via `git subtree`).

Tic-tac-toe engine with an unbeatable minimax AI. Pure Java, no dependencies.

## Learning objectives

- Tic-tac-toe engine with an unbeatable minimax AI.
- Pure Java, no dependencies.

## Run it

```bash
cd java/tictactoe
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Generalise to a 4x4 board and note what changes for minimax.
2. Add move-history undo.
3. Depth-limited heuristic AI for the larger board (exercise).

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
