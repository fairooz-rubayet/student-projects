#!/usr/bin/env python3
"""jsondiff, structural diff for two JSON documents.

Usage:
    python jsondiff.py OLD.json NEW.json [--json] [--exit-code]

Exit code is 0 unless --exit-code is given and differences exist (then 1),
which makes it handy in CI / config-drift checks. Stdlib only.
"""
import argparse, json, sys


def diff(a, b, path="$"):
    out = []
    if isinstance(a, dict) and isinstance(b, dict):
        for k in sorted(set(a) | set(b)):
            p = f"{path}.{k}"
            if k not in a:
                out.append({"path": p, "kind": "added", "new": b[k]})
            elif k not in b:
                out.append({"path": p, "kind": "removed", "old": a[k]})
            else:
                out.extend(diff(a[k], b[k], p))
    elif isinstance(a, list) and isinstance(b, list):
        for i in range(max(len(a), len(b))):
            p = f"{path}[{i}]"
            if i >= len(a):
                out.append({"path": p, "kind": "added", "new": b[i]})
            elif i >= len(b):
                out.append({"path": p, "kind": "removed", "old": a[i]})
            else:
                out.extend(diff(a[i], b[i], p))
    elif type(a) is not type(b):
        out.append({"path": path, "kind": "type_changed", "old": a, "new": b})
    elif a != b:
        out.append({"path": path, "kind": "changed", "old": a, "new": b})
    return out


def format_diff(entries):
    lines = []
    for e in entries:
        if e["kind"] == "added":
            lines.append(f"+ {e['path']} = {json.dumps(e['new'])}")
        elif e["kind"] == "removed":
            lines.append(f"- {e['path']} = {json.dumps(e['old'])}")
        elif e["kind"] == "changed":
            lines.append(f"~ {e['path']}: {json.dumps(e['old'])} -> {json.dumps(e['new'])}")
        else:
            lines.append(f"type {e['path']}: {json.dumps(e['old'])} ({type(e['old']).__name__})"
                         f" -> {json.dumps(e['new'])} ({type(e['new']).__name__})")
    return lines


def main(argv=None):
    ap = argparse.ArgumentParser(description="Structural JSON diff")
    ap.add_argument("old_path")
    ap.add_argument("new_path")
    ap.add_argument("--json", action="store_true", help="print machine-readable JSON diff")
    ap.add_argument("--exit-code", action="store_true", help="exit 1 when differences exist")
    args = ap.parse_args(argv)
    try:
        with open(args.old_path, encoding="utf-8") as fh:
            a = json.load(fh)
        with open(args.new_path, encoding="utf-8") as fh:
            b = json.load(fh)
    except (OSError, json.JSONDecodeError) as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    entries = diff(a, b)
    if args.json:
        print(json.dumps(entries, indent=2))
    else:
        for line in format_diff(entries):
            print(line)
        if not entries:
            print("no differences")
    return 1 if (args.exit_code and entries) else 0


if __name__ == "__main__":
    sys.exit(main())
