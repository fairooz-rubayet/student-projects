#!/usr/bin/env python3
"""gitstats, summarize a local git repository's history.

Commits per author, commits per month, first/last commit dates. Reads the
repo with `git log` subprocess, no network, no extra dependencies.

Usage:
    python gitstats.py [repo-path]
Stdlib only (plus the git executable).
"""
import argparse, subprocess, sys
from collections import Counter


def _git_log(repo):
    r = subprocess.run(
        ["git", "-C", repo, "log", "--no-merges",
         "--pretty=format:%an%x09%ad", "--date=format:%Y-%m-%d"],
        capture_output=True, text=True)
    if r.returncode != 0:
        raise RuntimeError(f"git log failed (is {repo!r} a git repository?): {r.stderr.strip()[:200]}")
    return [line.split("\t") for line in r.stdout.splitlines() if "\t" in line]


def analyse(repo="."):
    rows = _git_log(repo)
    authors = Counter(a for a, _ in rows)
    months = Counter(d[:7] for _, d in rows)
    dates = sorted(d for _, d in rows)
    return {
        "commits": len(rows),
        "authors": dict(authors.most_common()),
        "months": dict(sorted(months.items())),
        "first_commit": dates[0] if dates else None,
        "last_commit": dates[-1] if dates else None,
    }


def main(argv=None):
    ap = argparse.ArgumentParser(description="Summarize a git repository's history")
    ap.add_argument("repo", nargs="?", default=".")
    args = ap.parse_args(argv)
    try:
        s = analyse(args.repo)
    except RuntimeError as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    print(f"commits: {s['commits']}  span: {s['first_commit']} .. {s['last_commit']}")
    print("authors:")
    for name, n in s["authors"].items():
        print(f"  {name}: {n}")
    print("by month:")
    for m, n in s["months"].items():
        print(f"  {m}: {n}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
