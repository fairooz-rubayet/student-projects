import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from encodetools import encode, decode, FORMATS


class TestEncodeTools(unittest.TestCase):
    def test_roundtrips(self):
        for fmt in FORMATS:
            with self.subTest(fmt=fmt):
                self.assertEqual(decode(encode("héllo wörld", fmt), fmt), "héllo wörld")

    def test_known_values(self):
        self.assertEqual(encode("hi", "base64"), "aGk=")
        self.assertEqual(encode("hi", "hex"), "6869")
        self.assertEqual(encode("a b", "url"), "a%20b")
        self.assertEqual(encode("hello", "rot13"), "uryyb")

    def test_invalid(self):
        with self.assertRaises(ValueError):
            decode("!!!not-base64!!!", "base64")
        with self.assertRaises(ValueError):
            decode("012", "binary")
        with self.assertRaises(ValueError):
            encode("x", "nope")


if __name__ == "__main__":
    unittest.main()
