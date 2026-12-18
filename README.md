# urlshortener

An in-memory URL shortener in Java: base-62 codes, optional TTL expiry
(clock-injectable for deterministic tests), click counting, and a tiny
HTTP front-end built on the JDK's built-in server — no dependencies, JDK 17+.

## Build, test, run

```bash
javac -d out src/*.java tests/TestMain.java
java -cp out TestMain       # 9 checks (core logic)
java -cp out ServerMain 8080
```

```bash
curl -X POST --data 'https://example.com/hello' localhost:8080/shorten
# -> 1
curl -i localhost:8080/1
# -> HTTP 302, Location: https://example.com/hello
```

Optional expiry: send header `X-TTL-Seconds: 300` with the POST.

Notes: state is in-memory (codes reset on restart) — this is a core/demo
implementation, not a production service.

## License

MIT — see LICENSE.
