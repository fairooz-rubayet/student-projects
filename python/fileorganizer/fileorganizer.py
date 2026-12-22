#!/usr/bin/env python3
"""fileorganizer, sort a folder into category subfolders by extension.

Dry-run by default: it prints the plan and moves nothing. Pass --apply to
actually move files. Existing destination files are never overwritten
(a " (1)", " (2)", … suffix is added instead).

Usage:
    python fileorganizer.py ~/Downloads            # preview
    python fileorganizer.py ~/Downloads --apply    # move for real
Stdlib only.
"""
import argparse, os, shutil, sys

CATEGORIES = {
    "Images": {".jpg", ".jpeg", ".png", ".gif", ".bmp", ".webp", ".svg", ".tiff"},
    "Documents": {".pdf", ".doc", ".docx", ".txt", ".md", ".rtf", ".odt", ".xls", ".xlsx", ".ppt", ".pptx", ".csv"},
    "Audio": {".mp3", ".wav", ".flac", ".ogg", ".m4a"},
    "Video": {".mp4", ".mkv", ".avi", ".mov", ".webm"},
    "Archives": {".zip", ".tar", ".gz", ".bz2", ".xz", ".7z", ".rar"},
    "Code": {".py", ".java", ".c", ".cpp", ".h", ".js", ".ts", ".html", ".css", ".json", ".yml", ".yaml"},
}
_BY_EXT = {ext: cat for cat, exts in CATEGORIES.items() for ext in exts}


def categorize(filename):
    return _BY_EXT.get(os.path.splitext(filename)[1].lower(), "Other")


def _free_destination(dst_dir, name):
    dst = os.path.join(dst_dir, name)
    if not os.path.exists(dst):
        return dst
    stem, ext = os.path.splitext(name)
    i = 1
    while True:
        candidate = os.path.join(dst_dir, f"{stem} ({i}){ext}")
        if not os.path.exists(candidate):
            return candidate
        i += 1


def plan(directory):
    actions = []
    for name in sorted(os.listdir(directory)):
        src = os.path.join(directory, name)
        if not os.path.isfile(src):
            continue
        dst_dir = os.path.join(directory, categorize(name))
        actions.append((src, _free_destination(dst_dir, name)))
    return actions


def organize(directory, apply=False):
    actions = plan(directory)
    for src, dst in actions:
        if apply:
            os.makedirs(os.path.dirname(dst), exist_ok=True)
            shutil.move(src, dst)
    return actions


def main(argv=None):
    ap = argparse.ArgumentParser(description="Organize a folder by file type")
    ap.add_argument("directory")
    ap.add_argument("--apply", action="store_true", help="actually move files (default: preview only)")
    args = ap.parse_args(argv)
    if not os.path.isdir(args.directory):
        print(f"error: not a directory: {args.directory}", file=sys.stderr)
        return 2
    for src, dst in organize(args.directory, apply=args.apply):
        rel = os.path.relpath(dst, args.directory)
        print(f"{'moved' if args.apply else 'would move'}: {os.path.basename(src)} -> {rel}")
    if not args.apply:
        print("(dry run, pass --apply to move)")
    return 0


if __name__ == "__main__":
    sys.exit(main())
