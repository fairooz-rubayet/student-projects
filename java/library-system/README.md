# library-system

Library circulation core: catalog, members, loans (14-day), and late-fine calculation. Pure Java.

## Run

```bash
javac -d out src/*.java && java -cp out LibrarySystem
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
