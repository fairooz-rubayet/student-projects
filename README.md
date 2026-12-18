# hashchain-ledger

A tamper-evident, append-only ledger: every entry is SHA-256 chained to the
previous entry's hash, so editing history breaks verification at exactly
that block. JSON Lines storage, pure Python 3 standard library.

This is tamper-*evidence* (like a signed audit log), not encryption and not
a distributed consensus system.

## Usage

```bash
python ledger.py add "invoice #42 paid" --file chain.jsonl
python ledger.py list
python ledger.py verify        # exit 1 and reports the tampered block index
```

## Tests

```bash
python -m unittest discover -s tests -v
```

## License

MIT — see LICENSE.
