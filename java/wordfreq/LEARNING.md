# wordfreq

**Difficulty:** Beginner  
**Location:** `java/wordfreq/` in this consolidation; original repository: https://github.com/fairooz-rubayet/wordfreq (history preserved via `git subtree`).

Java text analyzer: word frequencies, readability (Flesch), average word length.

## Learning objectives

- Text statistics in Java: word frequencies (count-desc, then alphabetical),
unique/total words, average word length, and Flesch reading ease.
- No dependencies, JDK 17+.

## Run it

```bash
cd java/wordfreq
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```
See the project README.md in this folder for exact CLI usage and example output.

## Exercises

1. Add stopword filtering.
2. Estimate reading time from the word count.
3. Report the top bigrams (word pairs).

## Licence

MIT (see LICENSE in this folder, preserved from the original repository).
