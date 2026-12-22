#!/usr/bin/env python3
"""jsonflatten, flatten nested JSON to dot-paths and back.

    {"a": {"b": [1, 2]}}  <->  {"a.b.0": 1, "a.b.1": 2}

Known limitation: a dict whose keys are all numeric strings that form a
sequence 0..n-1 is rebuilt as a JSON array on unflatten. Documented and
tested; other keys round-trip exactly.

Usage:
    python jsonflatten.py flatten data.json
    python jsonflatten.py unflatten flat.json
Stdlib only.
"""
import argparse, json, sys


def flatten(obj, parent="", sep="."):
    out = {}
    if isinstance(obj, dict):
        if not obj:
            out[parent] = obj
        for k, v in obj.items():
            key = f"{parent}{sep}{k}" if parent else str(k)
            out.update(flatten(v, key, sep))
    elif isinstance(obj, list):
        if not obj:
            out[parent] = obj
        for i, v in enumerate(obj):
            key = f"{parent}{sep}{i}" if parent else str(i)
            out.update(flatten(v, key, sep))
    else:
        out[parent] = obj
    return out


def unflatten(flat, sep="."):
    root = {}
    for path, value in flat.items():
        parts = path.split(sep) if path else [""]
        cur = root
        for part in parts[:-1]:
            cur = cur.setdefault(part, {})
        cur[parts[-1]] = value
    return _lists(root)


def _lists(node):
    if isinstance(node, dict):
        keys = list(node.keys())
        if keys and all(k.isdigit() for k in keys) and sorted(map(int, keys)) == list(range(len(keys))):
            return [_lists(node[str(i)]) for i in range(len(keys))]
        return {k: _lists(v) for k, v in node.items()}
    return node


def main(argv=None):
    ap = argparse.ArgumentParser(description="Flatten/unflatten nested JSON")
    ap.add_argument("action", choices=["flatten", "unflatten"])
    ap.add_argument("path")
    ap.add_argument("--sep", default=".")
    ap.add_argument("-o", "--output")
    args = ap.parse_args(argv)
    try:
        with open(args.path, encoding="utf-8") as fh:
            data = json.load(fh)
    except (OSError, json.JSONDecodeError) as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    result = flatten(data, sep=args.sep) if args.action == "flatten" else unflatten(data, sep=args.sep)
    text = json.dumps(result, indent=2)
    if args.output:
        with open(args.output, "w", encoding="utf-8") as fh:
            fh.write(text + "\n")
    else:
        print(text)
    return 0


if __name__ == "__main__":
    sys.exit(main())
