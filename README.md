# taskboard

Kanban-style task board core with columns, WIP limits, and card moves. Pure Java.

## Run

```bash
javac -d out src/*.java && java -cp out TaskBoard
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
