# lru-cache

Fixed-capacity LRU cache backed by an access-ordered LinkedHashMap. Pure Java.

## Run

```bash
javac -d out src/*.java && java -cp out LruCache
```

## Test

```bash
mkdir -p out && javac -d out src/*.java tests/TestMain.java && java -cp out TestMain
```

## CI

A GitHub Actions workflow runs the test suite on every push and pull request.

## License

MIT
