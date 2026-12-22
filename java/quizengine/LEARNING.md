# quizengine

**Difficulty:** Beginner  
**Location:** `java/quizengine/` in this consolidation; original repository: https://github.com/fairooz-rubayet/quizengine (history preserved via `git subtree`).

Sequential quiz engine with scoring, grading, and optional seeded shuffle. Pure Java.

## Learning objectives

- Sequential quiz engine with scoring, grading, and optional seeded shuffle.
- Pure Java.

## Run it

```bash
cd java/quizengine
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Shuffle multiple-choice options (not just question order).
2. Add an optional per-question time limit.
3. Persist best score to a file.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
