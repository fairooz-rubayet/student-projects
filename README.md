# tictactoe

Tic-tac-toe engine with an unbeatable minimax AI. Pure Java, no dependencies.

## Run

```bash
javac -d out src/*.java && java -cp out TicTacToe
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
