#!/usr/bin/env python3
"""hashchain-ledger — a tamper-evident append-only ledger (hash chain).

Each entry is SHA-256 chained to the previous entry's hash, so editing any
historical entry breaks verification at that point. JSON Lines storage.

Usage:
    python ledger.py add "paid invoice #42" [--file chain.jsonl]
    python ledger.py verify [--file chain.jsonl]
    python ledger.py list [--file chain.jsonl]
Stdlib only. This is tamper-evidence, not encryption or a consensus system.
"""
import argparse, hashlib, json, sys
from datetime import datetime, timezone

GENESIS = "0" * 64


def _hash(index, timestamp, entry, prev_hash):
    payload = f"{index}|{timestamp}|{entry}|{prev_hash}".encode("utf-8")
    return hashlib.sha256(payload).hexdigest()


class Ledger:
    def __init__(self, clock=None):
        self.blocks = []
        self._clock = clock or (lambda: datetime.now(timezone.utc).isoformat())

    def append(self, entry):
        if not isinstance(entry, str) or entry == "":
            raise ValueError("entry must be a non-empty string")
        index = len(self.blocks)
        prev = self.blocks[-1]["hash"] if self.blocks else GENESIS
        ts = self._clock()
        block = {"index": index, "timestamp": ts, "entry": entry,
                 "prev_hash": prev, "hash": _hash(index, ts, entry, prev)}
        self.blocks.append(block)
        return block

    def verify(self):
        """Return index of first tampered block, or -1 if chain is intact."""
        prev = GENESIS
        for i, b in enumerate(self.blocks):
            if b["index"] != i or b["prev_hash"] != prev:
                return i
            if b["hash"] != _hash(b["index"], b["timestamp"], b["entry"], b["prev_hash"]):
                return i
            prev = b["hash"]
        return -1

    def save(self, path):
        with open(path, "w", encoding="utf-8") as fh:
            for b in self.blocks:
                fh.write(json.dumps(b) + "\n")

    @classmethod
    def load(cls, path):
        led = cls()
        with open(path, encoding="utf-8") as fh:
            for line in fh:
                line = line.strip()
                if line:
                    led.blocks.append(json.loads(line))
        return led


def main(argv=None):
    ap = argparse.ArgumentParser(description="Tamper-evident hash-chain ledger")
    ap.add_argument("--file", default="chain.jsonl")
    sub = ap.add_subparsers(dest="cmd", required=True)
    p_add = sub.add_parser("add")
    p_add.add_argument("entry")
    sub.add_parser("verify")
    sub.add_parser("list")
    args = ap.parse_args(argv)

    import os
    led = Ledger.load(args.file) if os.path.exists(args.file) else Ledger()
    if args.cmd == "add":
        block = led.append(args.entry)
        led.save(args.file)
        print(f"appended #{block['index']} hash={block['hash'][:12]}…")
        return 0
    if args.cmd == "verify":
        bad = led.verify()
        if bad == -1:
            print(f"OK: {len(led.blocks)} blocks intact")
            return 0
        print(f"TAMPERED at block #{bad}", file=sys.stderr)
        return 1
    for b in led.blocks:
        print(f"#{b['index']} [{b['timestamp']}] {b['entry']} ({b['hash'][:12]}…)")
    return 0


if __name__ == "__main__":
    sys.exit(main())
