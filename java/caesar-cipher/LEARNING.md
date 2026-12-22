# caesar-cipher

**Difficulty:** Beginner  
**Location:** `java/caesar-cipher/` in this consolidation; original repository: https://github.com/fairooz-rubayet/caesar-cipher (history preserved via `git subtree`).

Caesar cipher CLI: encrypt/decrypt text with a configurable shift. Pure Java, no dependencies.

## Learning objectives

- Caesar cipher CLI: encrypt/decrypt text with a configurable shift.
- Pure Java, no dependencies.

## Run it

```bash
cd java/caesar-cipher
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Write a chi-squared breaker that recovers an unknown shift.
2. Handle non-ASCII letters correctly (and test it).
3. Extend to Vigenere as a follow-up exercise, noting why it is stronger.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
