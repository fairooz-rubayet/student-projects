#!/usr/bin/env python3
"""csv2json, convert between CSV and JSON (list of objects).

CSV -> JSON with optional type inference (ints, floats, booleans, nulls).
JSON -> CSV uses the union of object keys in first-seen order.

Usage:
    python csv2json.py to-json data.csv [--infer] [-o out.json]
    python csv2json.py to-csv data.json [-o out.csv]
Stdlib only.
"""
import argparse, csv, json, sys


def infer_value(text):
    if text == "":
        return None
    low = text.lower()
    if low == "true":
        return True
    if low == "false":
        return False
    try:
        return int(text)
    except ValueError:
        pass
    try:
        return float(text)
    except ValueError:
        return text


def csv_to_json(csv_path, infer=False):
    with open(csv_path, newline="", encoding="utf-8-sig") as fh:
        rows = list(csv.DictReader(fh))
    if infer:
        rows = [{k: infer_value(v or "") for k, v in r.items()} for r in rows]
    return rows


def json_to_csv_rows(data):
    if not isinstance(data, list) or not all(isinstance(x, dict) for x in data):
        raise ValueError("JSON input must be a list of objects")
    fields = []
    for row in data:
        for k in row:
            if k not in fields:
                fields.append(k)
    return fields, data


def main(argv=None):
    ap = argparse.ArgumentParser(description="CSV <-> JSON converter")
    ap.add_argument("direction", choices=["to-json", "to-csv"])
    ap.add_argument("input")
    ap.add_argument("-o", "--output")
    ap.add_argument("--infer", action="store_true", help="infer scalar types (to-json)")
    args = ap.parse_args(argv)

    out = open(args.output, "w", newline="", encoding="utf-8") if args.output else sys.stdout
    try:
        if args.direction == "to-json":
            json.dump(csv_to_json(args.input, infer=args.infer), out, indent=2)
            out.write("\n")
        else:
            with open(args.input, encoding="utf-8") as fh:
                data = json.load(fh)
            fields, rows = json_to_csv_rows(data)
            writer = csv.DictWriter(out, fieldnames=fields)
            writer.writeheader()
            writer.writerows(rows)
    except (OSError, ValueError, json.JSONDecodeError) as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    finally:
        if args.output:
            out.close()
    return 0


if __name__ == "__main__":
    sys.exit(main())
