# bank-ledger

A small Java bank-account core: integer-cents balances (never floating
point), deposit/withdraw/transfer with overdraft protection, atomic
transfers (validate before mutating either account), and a readable
per-account transaction log with statements. No dependencies, JDK 17+.

## Build, test, run

```bash
javac -d out src/*.java tests/TestMain.java
java -cp out TestMain        # 8 checks
java -cp out BankLedger      # demo with printed statements
```

## Example statement

```
Statement for Alice
  #1 DEPOSIT +$250.00 -> $250.00
  #2 WITHDRAW -$12.50 -> $237.50
  #3 TRANSFER-OUT to Bob -$100.00 -> $137.50
  BALANCE $137.50
```

## License

MIT, see LICENSE.
