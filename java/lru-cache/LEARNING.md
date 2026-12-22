# lru-cache

**Difficulty:** Beginner  
**Location:** `java/lru-cache/` in this consolidation; original repository: https://github.com/fairooz-rubayet/lru-cache (history preserved via `git subtree`).

Fixed-capacity LRU cache backed by an access-ordered LinkedHashMap. Pure Java.

## Learning objectives

- Fixed-capacity LRU cache backed by an access-ordered LinkedHashMap.
- Pure Java.

## Run it

```bash
cd java/lru-cache
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add a TTL-expiry variant and test eviction by age.
2. Wrap with synchronization and add a concurrent-access test.
3. Add an eviction-listener callback.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
