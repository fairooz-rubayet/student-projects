import os, string, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from passwordgen import generate, generate_passphrase, entropy_bits, WORDS


class TestPasswordGen(unittest.TestCase):
    def test_length_and_classes(self):
        for _ in range(20):
            pwd, pool = generate(16)
            self.assertEqual(len(pwd), 16)
            self.assertTrue(any(c.islower() for c in pwd))
            self.assertTrue(any(c.isupper() for c in pwd))
            self.assertTrue(any(c.isdigit() for c in pwd))
            self.assertTrue(any(c in "-_!@#$%&*+=?" for c in pwd))
            self.assertTrue(set(pwd) <= set(pool))

    def test_no_symbols(self):
        pwd, _ = generate(12, use_symbols=False)
        self.assertTrue(set(pwd) <= set(string.ascii_letters + string.digits))

    def test_passphrase(self):
        phrase = generate_passphrase(5)
        words = phrase.split("-")
        self.assertEqual(len(words), 5)
        self.assertTrue(all(w in WORDS for w in words))

    def test_entropy_and_validation(self):
        self.assertGreater(entropy_bits(16, 62), entropy_bits(8, 62))
        with self.assertRaises(ValueError):
            generate(3)


if __name__ == "__main__":
    unittest.main()
