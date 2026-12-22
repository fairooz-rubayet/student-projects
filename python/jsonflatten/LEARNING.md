# jsonflatten

**Difficulty:** Beginner  
**Location:** `python/jsonflatten/` in this consolidation; original repository: https://github.com/fairooz-rubayet/jsonflatten (history preserved via `git subtree`).

Flatten nested JSON to dot-notation keys and unflatten back. Python stdlib CLI.

## Learning objectives

- Flatten nested JSON to dot-notation keys and unflatten back.
- Python stdlib CLI.

## Run it

```bash
cd python/jsonflatten
python -m pytest -q   # tests
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Make the separator configurable.
2. Flatten lists using index keys (`a.0.b`).
3. Fuzz round-trips: flatten(unflatten(x)) == x for generated nested values.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
