# matrixops

Dense matrix operations: add, multiply, transpose, and determinant. Pure Java, no dependencies.

## Run

```bash
javac -d out src/*.java && java -cp out MatrixOps
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
