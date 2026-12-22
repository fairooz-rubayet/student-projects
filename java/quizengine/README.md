# quizengine

Sequential quiz engine with scoring, grading, and optional seeded shuffle. Pure Java.

## Run

```bash
javac -d out src/*.java && java -cp out QuizEngine
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
