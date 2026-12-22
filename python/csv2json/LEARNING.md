# csv2json

**Difficulty:** Beginner  
**Location:** `python/csv2json/` in this consolidation; original repository: https://github.com/fairooz-rubayet/csv2json (history preserved via `git subtree`).

Convert CSV files to JSON (and back) with header mapping. Python stdlib CLI.

## Learning objectives

- Convert CSV files to JSON (and back) with header mapping.
- Python stdlib CLI.

## Run it

```bash
cd python/csv2json
python -m pytest -q   # tests
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add a `--delimiter` option and test TSV input with it.
2. Write a round-trip test (CSV -> JSON -> CSV) and check which value types survive.
3. Handle a quoted field containing commas and newlines.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
