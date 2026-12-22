# textsearch

**Difficulty:** Beginner  
**Location:** `java/textsearch/` in this consolidation; original repository: https://github.com/fairooz-rubayet/textsearch (history preserved via `git subtree`).

Tiny inverted-index text search: term-frequency ranking over in-memory documents. Pure Java.

## Learning objectives

- Tiny inverted-index text search: term-frequency ranking over in-memory documents.
- Pure Java.

## Run it

```bash
cd java/textsearch
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Replace TF ranking with BM25 and compare rankings on a sample corpus.
2. Add stopword removal.
3. Support exact-phrase queries.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
