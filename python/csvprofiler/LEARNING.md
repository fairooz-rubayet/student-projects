# csvprofiler

**Difficulty:** Beginner  
**Location:** `python/csvprofiler/` in this consolidation; original repository: https://github.com/fairooz-rubayet/csvprofiler (history preserved via `git subtree`).

Profile CSV files: column types, missing values, numeric stats, top values. Python stdlib CLI.

## Learning objectives

- Profile a CSV file in one command: inferred column types, missing-value and
unique counts, numeric statistics (min/max/mean/median), top values for text
columns, and duplicate-row detection.
- Pure Python 3 standard library.

## Run it

```bash
cd python/csvprofiler
python -m pytest -q   # tests
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add min/max per numeric column to the profile output.
2. Flag constant columns (single distinct value) in the report.
3. Add a `--json` output mode for the profile.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
