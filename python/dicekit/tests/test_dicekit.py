import os, random, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from dicekit import parse, roll


class MaxRng:
    def randint(self, a, b):
        return b


class TestDicekit(unittest.TestCase):
    def test_parse(self):
        self.assertEqual(parse("2d6+3"), (2, 6, 3))
        self.assertEqual(parse("d20"), (1, 20, 0))
        self.assertEqual(parse("4d6-2"), (4, 6, -2))
        for bad in ("2x6", "0d6", "1d1", "hello", "2d6+"):
            with self.assertRaises(ValueError, msg=bad):
                parse(bad)

    def test_roll_with_stub_rng(self):
        total, rolls, mod = roll("2d6+3", rng=MaxRng())
        self.assertEqual(rolls, [6, 6])
        self.assertEqual((total, mod), (15, 3))

    def test_seeded_reproducible(self):
        a = roll("3d10", rng=random.Random(42))
        b = roll("3d10", rng=random.Random(42))
        self.assertEqual(a, b)
        self.assertTrue(all(1 <= r <= 10 for r in a[1]))


if __name__ == "__main__":
    unittest.main()
