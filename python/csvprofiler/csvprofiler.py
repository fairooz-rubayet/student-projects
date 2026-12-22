#!/usr/bin/env python3
"""csvprofiler, profile a CSV file: column types, missing values,
numeric statistics, top-10 values, and duplicate-row count.

Stdlib only. Usage:
    python csvprofiler.py data.csv [--top N] [--json out.json]
"""
import argparse, csv, json, re, statistics, sys
from collections import Counter

_INT = re.compile(r"^[+-]?\d+$")
_NUM = re.compile(r"^[+-]?(\d+\.\d*|\.\d+|\d+)([eE][+-]?\d+)?$")


def infer_type(values):
    vals = [v for v in values if v.strip() != ""]
    if not vals:
        return "empty"
    if all(_INT.match(v.strip()) for v in vals):
        return "integer"
    if all(_NUM.match(v.strip()) for v in vals):
        return "number"
    return "string"


def profile_rows(fieldnames, rows, top=5):
    cols = {}
    for name in fieldnames:
        values = [(r.get(name) or "") for r in rows]
        non_empty = [v for v in values if v.strip() != ""]
        ctype = infer_type(values)
        info = {
            "type": ctype,
            "missing": len(values) - len(non_empty),
            "unique": len(set(non_empty)),
        }
        if ctype in ("integer", "number") and non_empty:
            nums = [float(v) for v in non_empty]
            info.update({
                "min": min(nums), "max": max(nums),
                "mean": statistics.fmean(nums), "median": statistics.median(nums),
            })
        elif non_empty:
            info["top_values"] = Counter(non_empty).most_common(top)
        cols[name] = info
    seen = set()
    dups = 0
    for r in rows:
        key = tuple((r.get(c) or "") for c in fieldnames)
        if key in seen:
            dups += 1
        seen.add(key)
    return {"rows": len(rows), "columns": cols, "duplicate_rows": dups}


def profile_csv(path, top=5):
    with open(path, newline="", encoding="utf-8-sig") as fh:
        reader = csv.DictReader(fh)
        if not reader.fieldnames:
            raise ValueError("CSV has no header row")
        return profile_rows(reader.fieldnames, list(reader), top=top)


def main(argv=None):
    ap = argparse.ArgumentParser(description="Profile a CSV file")
    ap.add_argument("csv_path")
    ap.add_argument("--top", type=int, default=5, help="top values per string column (default 5)")
    ap.add_argument("--json", metavar="PATH", help="also write the profile as JSON")
    args = ap.parse_args(argv)
    try:
        prof = profile_csv(args.csv_path, top=args.top)
    except (OSError, ValueError) as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    print(f"rows: {prof['rows']}  duplicate_rows: {prof['duplicate_rows']}")
    for name, info in prof["columns"].items():
        line = (f"{name}: type={info['type']} missing={info['missing']} "
                f"unique={info['unique']}")
        if "min" in info:
            line += (f" min={info['min']:g} max={info['max']:g} "
                     f"mean={info['mean']:.3f} median={info['median']:g}")
        elif "top_values" in info:
            line += " top=" + ", ".join(f"{v!r}x{c}" for v, c in info["top_values"])
        print(line)
    if args.json:
        with open(args.json, "w", encoding="utf-8") as fh:
            json.dump(prof, fh, indent=2, default=str)
    return 0


if __name__ == "__main__":
    sys.exit(main())
