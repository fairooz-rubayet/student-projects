#!/usr/bin/env python3
"""ipcalc, IPv4 subnet calculator.

Usage:
    python ipcalc.py 192.168.1.0/24
    python ipcalc.py contains 192.168.1.0/24 192.168.1.55
Stdlib only (ipaddress module).
"""
import argparse, ipaddress, sys


def network_info(cidr):
    net = ipaddress.IPv4Network(cidr, strict=False)
    hosts = list(net.hosts()) if net.num_addresses > 2 else []
    return {
        "network": str(net.network_address),
        "broadcast": str(net.broadcast_address),
        "netmask": str(net.netmask),
        "prefixlen": net.prefixlen,
        "num_addresses": net.num_addresses,
        "first_host": str(hosts[0]) if hosts else None,
        "last_host": str(hosts[-1]) if hosts else None,
        "usable_hosts": len(hosts),
    }


def contains(cidr, ip):
    return ipaddress.IPv4Address(ip) in ipaddress.IPv4Network(cidr, strict=False)


def main(argv=None):
    ap = argparse.ArgumentParser(description="IPv4 subnet calculator")
    sub = ap.add_subparsers(dest="cmd")
    p = sub.add_parser("contains")
    p.add_argument("cidr"); p.add_argument("ip")
    ap.add_argument("cidr", nargs="?")
    args = ap.parse_args(argv)
    try:
        if args.cmd == "contains":
            print(str(contains(args.cidr, args.ip)).lower())
            return 0
        if not args.cidr:
            ap.error("provide a CIDR, e.g. 192.168.1.0/24")
        for k, v in network_info(args.cidr).items():
            print(f"{k}: {v}")
    except ValueError as e:
        print(f"error: {e}", file=sys.stderr)
        return 2
    return 0


if __name__ == "__main__":
    sys.exit(main())
