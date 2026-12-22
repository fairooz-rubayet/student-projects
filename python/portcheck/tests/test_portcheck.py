import os, socket, sys, threading, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from portcheck import scan, parse_ports


def free_port():
    """A currently-unbound TCP port on localhost (bind port 0, then close)."""
    s = socket.socket()
    s.bind(("127.0.0.1", 0))
    port = s.getsockname()[1]
    s.close()
    return port


class TestPortcheck(unittest.TestCase):
    def test_open_and_closed_ports(self):
        srv = socket.socket()
        srv.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
        srv.bind(("127.0.0.1", 0))
        srv.listen(1)
        port = srv.getsockname()[1]

        # Pick the "closed" port independently of the server port. Using
        # port + 1 was flaky (~1-in-30 on Windows): the OS hands out
        # ephemeral ports sequentially, so a scanner probe socket could
        # be assigned local port == port + 1 while targeting port + 1,
        # and the connection then completes to itself ("open").
        closed_port = free_port()
        while closed_port == port:
            closed_port = free_port()

        def serve():
            conn, _ = srv.accept()
            conn.sendall(b"hello-banner\r\n")
            conn.close()
            srv.close()

        t = threading.Thread(target=serve, daemon=True)
        t.start()
        results = {r["port"]: r for r in scan("127.0.0.1", [port, closed_port], timeout=1.0, workers=2)}
        t.join(timeout=5)
        self.assertTrue(results[port]["open"])
        self.assertIn("hello-banner", results[port]["banner"])
        self.assertFalse(results[closed_port]["open"])

    def test_parse_ports(self):
        self.assertEqual(parse_ports("80,443", "8000-8002"), [80, 443, 8000, 8001, 8002])
        with self.assertRaises(ValueError):
            parse_ports("99999", None)


if __name__ == "__main__":
    unittest.main()
