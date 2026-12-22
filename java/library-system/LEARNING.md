# library-system

**Difficulty:** Beginner  
**Location:** `java/library-system/` in this consolidation; original repository: https://github.com/fairooz-rubayet/library-system (history preserved via `git subtree`).

Library circulation core: catalog, members, loans (14-day), and late-fine calculation. Pure Java.

## Learning objectives

- Library circulation core: catalog, members, loans (14-day), and late-fine calculation.
- Pure Java.

## Run it

```bash
cd java/library-system
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add loan renewal (extends the 14-day term).
2. Add a reservation queue for checked-out books.
3. Test the late-fine cap behaviour.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
