# gradescope

**Difficulty:** Beginner-intermediate  
**Location:** `java/gradescope/` in this consolidation; original repository: https://github.com/fairooz-rubayet/gradescope (history preserved via `git subtree`).

Java weighted grade book with letter grades and what-if needed-score calculator.

## Learning objectives

- A weighted grade book in Java: categories with weights, assignments,
category/overall percentages, letter grades, and a what-if calculator, "what do I need on the final to reach 85%?" No dependencies, JDK 17+.

## Run it

```bash
cd java/gradescope
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Compute GPA from letter grades.
2. Add a drop-the-lowest-score policy option.
3. Boundary tests where rounding decides the letter grade.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
