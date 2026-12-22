# mdlint

**Difficulty:** Beginner  
**Location:** `python/mdlint/` in this consolidation; original repository: https://github.com/fairooz-rubayet/mdlint (history preserved via `git subtree`).

Lint Markdown files for common issues (heading levels, trailing spaces, long lines, missing newline). Python stdlib.

## Learning objectives

- Lint Markdown files for common issues (heading levels, trailing spaces, long lines, missing newline).
- Python stdlib.

## Run it

```bash
cd python/mdlint
python -m pytest -q   # tests
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add a rule: heading levels must not jump by more than one.
2. Add a config file to disable individual rules.
3. Add a `--fix` mode for trailing-whitespace issues.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
