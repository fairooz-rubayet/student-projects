# urlshortener

**Difficulty:** Beginner-intermediate  
**Location:** `java/urlshortener/` in this consolidation; original repository: https://github.com/fairooz-rubayet/urlshortener (history preserved via `git subtree`).

Java URL shortener: base-62 codes, TTL expiry, click stats, JDK HTTP server front-end.

## Learning objectives

- An in-memory URL shortener in Java: base-62 codes, optional TTL expiry
(clock-injectable for deterministic tests), click counting, and a tiny
HTTP front-end built on the JDK's built-in server, no dependencies, JDK 17+.

## Run it

```bash
cd java/urlshortener
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Support user-chosen aliases with collision tests.
2. Per-code click-statistics endpoint test over HTTP.
3. Grow the base-62 code length when the counter passes 62^n.

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
