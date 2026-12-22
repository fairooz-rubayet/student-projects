import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from primekit import sieve, is_prime, factorize, nth_prime


class TestPrimekit(unittest.TestCase):
    def test_sieve(self):
        self.assertEqual(sieve(30), [2, 3, 5, 7, 11, 13, 17, 19, 23, 29])
        self.assertEqual(sieve(1), [])

    def test_is_prime(self):
        self.assertTrue(is_prime(2))
        self.assertTrue(is_prime(104729))   # 10000th prime
        self.assertFalse(is_prime(561))     # Carmichael number 3*11*17
        self.assertFalse(is_prime(1))
        self.assertFalse(is_prime(0))

    def test_factorize_and_nth(self):
        self.assertEqual(factorize(360), {2: 3, 3: 2, 5: 1})
        self.assertEqual(factorize(13), {13: 1})
        self.assertEqual(factorize(1), {})
        self.assertEqual(nth_prime(1), 2)
        self.assertEqual(nth_prime(100), 541)


if __name__ == "__main__":
    unittest.main()
