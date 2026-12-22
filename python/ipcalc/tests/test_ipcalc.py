import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from ipcalc import network_info, contains


class TestIpCalc(unittest.TestCase):
    def test_slash24(self):
        info = network_info("192.168.1.55/24")
        self.assertEqual(info["network"], "192.168.1.0")
        self.assertEqual(info["broadcast"], "192.168.1.255")
        self.assertEqual(info["netmask"], "255.255.255.0")
        self.assertEqual(info["num_addresses"], 256)
        self.assertEqual(info["usable_hosts"], 254)
        self.assertEqual(info["first_host"], "192.168.1.1")
        self.assertEqual(info["last_host"], "192.168.1.254")

    def test_slash30_and_contains(self):
        info = network_info("10.0.0.0/30")
        self.assertEqual(info["usable_hosts"], 2)
        self.assertTrue(contains("192.168.1.0/24", "192.168.1.55"))
        self.assertFalse(contains("192.168.1.0/24", "192.168.2.55"))

    def test_invalid(self):
        with self.assertRaises(ValueError):
            network_info("999.1.1.1/24")


if __name__ == "__main__":
    unittest.main()
