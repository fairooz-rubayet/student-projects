# portcheck

Concurrent TCP port scanner with best-effort service banner grabbing.
Pure Python 3 standard library.

> For hosts you own or are authorised to test (localhost, your lab, your
> servers). Scanning third-party systems without permission may be illegal
> or against their terms.

## Usage

```bash
python portcheck.py 127.0.0.1 --ports 22,80,443
python portcheck.py example.com --range 1-1024 --timeout 0.5 --workers 100
```

Only open ports are printed, with the service banner when one is sent.

## Tests

```bash
python -m unittest discover -s tests -v
```

## License

MIT, see LICENSE.
