# loanamortizer

Loan amortization calculator: monthly payment, full schedule, and extra-payment savings. Pure Java.

## Run

```bash
javac -d out src/*.java && java -cp out LoanAmortizer
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
