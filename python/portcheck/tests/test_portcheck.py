import os, socket, sys, threading, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from portcheck import scan, parse_ports


class TestPortcheck(unittest.TestCase):
    def test_open_and_closed_ports(self):
        srv = socket.socket()
        srv.setsockopt(socket.SOL_SOCKET, socket.SO_REUSEADDR, 1)
        srv.bind(("127.0.0.1", 0))
        srv.listen(1)
        port = srv.getsockname()[1]

        def serve():
            conn, _ = srv.accept()
            conn.sendall(b"hello-banner\r\n")
            conn.close()
            srv.close()

        t = threading.Thread(target=serve, daemon=True)
        t.start()
        results = {r["port"]: r for r in scan("127.0.0.1", [port, port + 1], timeout=1.0, workers=2)}
        t.join(timeout=5)
        self.assertTrue(results[port]["open"])
        self.assertIn("hello-banner", results[port]["banner"])
        self.assertFalse(results[port + 1]["open"])

    def test_parse_ports(self):
        self.assertEqual(parse_ports("80,443", "8000-8002"), [80, 443, 8000, 8001, 8002])
        with self.assertRaises(ValueError):
            parse_ports("99999", None)


if __name__ == "__main__":
    unittest.main()
