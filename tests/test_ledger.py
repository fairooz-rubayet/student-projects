import os, sys, tempfile, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from ledger import Ledger


def fixed_clock():
    return "2026-01-01T00:00:00+00:00"


class TestLedger(unittest.TestCase):
    def make(self):
        led = Ledger(clock=fixed_clock)
        led.append("invoice #1 paid")
        led.append("invoice #2 paid")
        led.append("refund #2")
        return led

    def test_chain_verifies(self):
        self.assertEqual(self.make().verify(), -1)

    def test_tamper_detected(self):
        led = self.make()
        led.blocks[1]["entry"] = "invoice #2 FORGED"
        self.assertEqual(led.verify(), 1)

    def test_prev_link_tamper_detected(self):
        led = self.make()
        led.blocks[2]["prev_hash"] = "0" * 64
        self.assertEqual(led.verify(), 2)

    def test_save_load_roundtrip(self):
        with tempfile.TemporaryDirectory() as d:
            path = os.path.join(d, "chain.jsonl")
            self.make().save(path)
            loaded = Ledger.load(path)
            self.assertEqual(len(loaded.blocks), 3)
            self.assertEqual(loaded.verify(), -1)


if __name__ == "__main__":
    unittest.main()
