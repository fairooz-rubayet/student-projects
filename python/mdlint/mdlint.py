#!/usr/bin/env python3
"""mdlint, a tiny Markdown linter for everyday documents.

Rules: trailing whitespace, overlong lines, skipped heading levels,
multiple top-level (#) headings, missing final newline, tab indentation
outside code fences. Exit code 1 when findings exist (CI-friendly).

Usage:
    python mdlint.py README.md docs/guide.md [--max-line 120]
Stdlib only.
"""
import argparse, re, sys

_HEADING = re.compile(r"^(#{1,6})\s+")


def lint_markdown(text, max_line=120):
    findings = []
    lines = text.splitlines()
    in_fence = False
    prev_level = 0
    h1_count = 0
    for i, line in enumerate(lines, 1):
        if line.lstrip().startswith("```"):
            in_fence = not in_fence
            continue
        if line != line.rstrip():
            findings.append((i, "trailing-whitespace", "trailing whitespace"))
        if len(line) > max_line and not line.startswith(("http://", "https://")):
            findings.append((i, "long-line", f"line is {len(line)} chars (max {max_line})"))
        if in_fence:
            continue
        if line.startswith("\t"):
            findings.append((i, "tab-indent", "tab indentation outside code fence"))
        m = _HEADING.match(line)
        if m:
            level = len(m.group(1))
            if prev_level and level > prev_level + 1:
                findings.append((i, "heading-skip", f"heading jumps from h{prev_level} to h{level}"))
            if level == 1:
                h1_count += 1
                if h1_count > 1:
                    findings.append((i, "multiple-h1", "multiple top-level (#) headings"))
            prev_level = level
    if text and not text.endswith("\n"):
        findings.append((len(lines), "no-final-newline", "file does not end with a newline"))
    return findings


def main(argv=None):
    ap = argparse.ArgumentParser(description="Markdown linter")
    ap.add_argument("files", nargs="+")
    ap.add_argument("--max-line", type=int, default=120)
    args = ap.parse_args(argv)
    total = 0
    for path in args.files:
        try:
            text = open(path, encoding="utf-8").read()
        except OSError as e:
            print(f"error: {e}", file=sys.stderr)
            return 2
        for line_no, rule, msg in lint_markdown(text, max_line=args.max_line):
            print(f"{path}:{line_no}: {rule}: {msg}")
            total += 1
    if total == 0:
        print("no findings")
    return 1 if total else 0


if __name__ == "__main__":
    sys.exit(main())
