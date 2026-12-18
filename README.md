# textsearch

Tiny inverted-index text search: term-frequency ranking over in-memory documents. Pure Java.

## Run

```bash
javac -d out src/*.java && java -cp out TextSearch
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
