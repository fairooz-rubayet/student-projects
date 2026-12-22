# matrixops

**Difficulty:** Beginner  
**Location:** `java/matrixops/` in this consolidation; original repository: https://github.com/fairooz-rubayet/matrixops (history preserved via `git subtree`).

Dense matrix operations: add, multiply, transpose, and determinant. Pure Java, no dependencies.

## Learning objectives

- Dense matrix operations: add, multiply, transpose, and determinant.
- Pure Java, no dependencies.

## Run it

```bash
cd java/matrixops
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Implement matrix inverse via Gauss-Jordan with pivoting.
2. Tests: multiply with mismatched shapes must fail cleanly.
3. Determinant via LU decomposition for larger matrices; compare with the naive result.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
