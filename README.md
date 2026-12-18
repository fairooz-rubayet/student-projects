# wordfreq

Text statistics in Java: word frequencies (count-desc, then alphabetical),
unique/total words, average word length, and Flesch reading ease.
No dependencies — JDK 17+.

## Build, test, run

```bash
javac -d out src/*.java tests/TestMain.java
java -cp out TestMain          # 9 checks
java -cp out Main article.txt  # or pipe text via stdin
```

## Example output

```
words=9 unique=6 avgWordLength=3.00 flesch=100.0
the 3
cat 2
mat 1
on 1
ran 1
sat 1
```

(Syllables use a documented vowel-group heuristic — good enough for
relative comparisons, not a linguistic oracle.)

## License

MIT — see LICENSE.
