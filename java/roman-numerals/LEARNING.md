# roman-numerals

**Difficulty:** Beginner  
**Location:** `java/roman-numerals/` in this consolidation; original repository: https://github.com/fairooz-rubayet/roman-numerals (history preserved via `git subtree`).

Strict Roman numeral <-> integer converter (1..3999) with canonical validation. Pure Java.

## Learning objectives

- Strict Roman numeral <-> integer converter (1..3999) with canonical validation.
- Pure Java.

## Run it

```bash
cd java/roman-numerals
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Reject non-canonical forms (`IIII`, `IC`, `VX`) with tests.
2. Accept lowercase input.
3. Document how values >= 4000 would be represented (vinculum) and implement if feasible.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
