# roman-numerals

Strict Roman numeral <-> integer converter (1..3999) with canonical validation. Pure Java.

## Run

```bash
javac -d out src/*.java && java -cp out RomanNumerals
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
