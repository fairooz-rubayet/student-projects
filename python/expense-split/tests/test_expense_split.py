import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from expense_split import Splitter


class TestExpenseSplit(unittest.TestCase):
    def test_equal_split_balances(self):
        s = Splitter()
        s.add_expense("alice", 3000, ["alice", "bob", "carol"], "dinner")
        b = s.balances()
        self.assertEqual(b, {"alice": 2000, "bob": -1000, "carol": -1000})
        self.assertEqual(sum(b.values()), 0)

    def test_remainder_cents_deterministic(self):
        s = Splitter()
        s.add_expense("x", 1000, ["a", "b", "c"])
        b = s.balances()
        self.assertEqual((b["a"], b["b"], b["c"]), (-334, -333, -333))

    def test_settle_zeroes_everyone(self):
        s = Splitter()
        s.add_expense("alice", 3000, ["alice", "bob", "carol"])
        s.add_expense("bob", 1200, ["alice", "bob"])
        bal = s.balances()
        for frm, to, cents in s.settle():
            bal[frm] += cents
            bal[to] -= cents
        self.assertTrue(all(v == 0 for v in bal.values()), bal)

    def test_validation(self):
        s = Splitter()
        with self.assertRaises(ValueError):
            s.add_expense("a", 0, ["a"])
        with self.assertRaises(ValueError):
            s.add_expense("a", 100, [])


if __name__ == "__main__":
    unittest.main()
