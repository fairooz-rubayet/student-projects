import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from unitconvert import convert


class TestUnitConvert(unittest.TestCase):
    def test_length_and_mass(self):
        self.assertAlmostEqual(convert(5, "km", "mi"), 5 * 1000 / 1609.344)
        self.assertAlmostEqual(convert(1, "lb", "kg"), 0.45359237)
        self.assertAlmostEqual(convert(1024, "B", "KiB"), 1.0)

    def test_temperature(self):
        self.assertAlmostEqual(convert(100, "C", "F"), 212.0)
        self.assertAlmostEqual(convert(-40, "C", "F"), -40.0)
        self.assertAlmostEqual(convert(0, "C", "K"), 273.15)
        self.assertAlmostEqual(convert(32, "fahrenheit", "celsius"), 0.0)

    def test_errors(self):
        with self.assertRaises(ValueError):
            convert(1, "km", "kg")
        with self.assertRaises(ValueError):
            convert(1, "parsec", "m")


if __name__ == "__main__":
    unittest.main()
