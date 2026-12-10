#!/usr/bin/env python3
"""Block until a file is saved, then exit.

usage: wait_for_file_save.py FILE [--since MTIME] [--timeout SECONDS]

Exit 0: the file was saved after MTIME (prints the new mtime).
Exit 2: timed out (prints the MTIME to pass back in with --since).

Without --since, the baseline is the file's current mtime.
Pass --since when re-running after a timeout, so a save in between isn't missed.
"""
import argparse
import os
import sys
import time


def mtime(path):
    try:
        return os.path.getmtime(path)
    except FileNotFoundError:
        return 0.0


def main():
    parser = argparse.ArgumentParser(description="Block until a file is saved.")
    parser.add_argument("file")
    parser.add_argument("--since", type=float, help="baseline mtime (default: current mtime)")
    parser.add_argument("--timeout", type=float, default=540, help="seconds to wait (default: 540)")
    parser.add_argument("--interval", type=float, default=1, help="seconds between checks (default: 1)")
    args = parser.parse_args()

    since = mtime(args.file) if args.since is None else args.since
    deadline = time.time() + args.timeout
    while time.time() < deadline:
        current = mtime(args.file)
        if current > since:
            print(f"SAVED {current}")
            return 0
        time.sleep(args.interval)
    print(f"TIMEOUT rerun with: --since {since}")
    return 2


if __name__ == "__main__":
    sys.exit(main())
