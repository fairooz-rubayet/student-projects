# bmi-calculator

**Difficulty:** Beginner  
**Location:** `java/bmi-calculator/` in this consolidation; original repository: https://github.com/fairooz-rubayet/bmi-calculator (history preserved via `git subtree`).

BMI/BMR calculator with category and healthy-weight range. Pure Java, no dependencies.

## Learning objectives

- BMI/BMR calculator with category and healthy-weight range.
- Pure Java, no dependencies.

## Run it

```bash
cd java/bmi-calculator
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add imperial-unit input mode.
2. Report BMI prime (BMI divided by the upper healthy bound).
3. Boundary tests at every category edge.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
