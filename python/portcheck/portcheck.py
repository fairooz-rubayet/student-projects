#!/usr/bin/env python3
"""portcheck, concurrent TCP port scanner with best-effort banner grabbing.

For scanning hosts you own or are authorised to test (your lab, localhost,
your servers). Usage:
    python portcheck.py 127.0.0.1 --ports 22,80,443
    python portcheck.py example.com --range 1-1024 --timeout 0.5 --workers 100
Stdlib only.
"""
import argparse, concurrent.futures, socket, sys


def probe(host, port, timeout):
    result = {"port": port, "open": False, "banner": ""}
    try:
        with socket.create_connection((host, port), timeout=timeout) as sock:
            result["open"] = True
            try:
                sock.settimeout(min(timeout, 0.5))
                data = sock.recv(1024)
                result["banner"] = data.decode("utf-8", errors="replace").strip().splitlines()[0][:80] if data else ""
            except (socket.timeout, OSError):
                pass  # open port, no banner, normal for many services
    except OSError:
        pass
    return result


def scan(host, ports, timeout=0.5, workers=50):
    ports = sorted(set(ports))
    with concurrent.futures.ThreadPoolExecutor(max_workers=max(1, workers)) as ex:
        results = list(ex.map(lambda p: probe(host, p, timeout), ports))
    return results


def parse_ports(spec, range_spec):
    ports = []
    if spec:
        ports += [int(p) for p in spec.split(",") if p.strip()]
    if range_spec:
        lo, hi = range_spec.split("-", 1)
        ports += range(int(lo), int(hi) + 1)
    for p in ports:
        if not (1 <= p <= 65535):
            raise ValueError(f"port out of range: {p}")
    return ports


def main(argv=None):
    ap = argparse.ArgumentParser(description="TCP port scanner (authorised hosts only)")
    ap.add_argument("host")
    ap.add_argument("--ports", help="comma-separated ports, e.g. 22,80,443")
    ap.add_argument("--range", dest="range_spec", help="inclusive range, e.g. 1-1024")
    ap.add_argument("--timeout", type=float, default=0.5)
    ap.add_argument("--workers", type=int, default=50)
    args = ap.parse_args(argv)
    try:
        ports = parse_ports(args.ports, args.range_spec)
    except ValueError as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    if not ports:
        ports = parse_ports("22,80,443,8080,8443", None)
    print(f"scanning {args.host} ({len(ports)} ports)…")
    for r in scan(args.host, ports, timeout=args.timeout, workers=args.workers):
        if r["open"]:
            print(f"  OPEN {r['port']}" + (f"  {r['banner']}" if r["banner"] else ""))
    print("done")
    return 0


if __name__ == "__main__":
    sys.exit(main())
