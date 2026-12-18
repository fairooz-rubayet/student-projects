import os, sys, unittest
from datetime import timedelta
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from timediff import parse_duration, parse_dt, business_days_between, fmt_duration


class TestTimediff(unittest.TestCase):
    def test_parse_duration(self):
        self.assertEqual(parse_duration("1h30m"), timedelta(seconds=5400))
        self.assertEqual(parse_duration("2d"), timedelta(days=2))
        self.assertEqual(parse_duration("1w1h"), timedelta(weeks=1, hours=1))
        with self.assertRaises(ValueError):
            parse_duration("1x")
        with self.assertRaises(ValueError):
            parse_duration("")

    def test_add_and_format(self):
        self.assertEqual(parse_dt("2026-01-01T09:00:00") + parse_duration("1h30m"),
                         parse_dt("2026-01-01T10:30:00"))
        self.assertEqual(fmt_duration(timedelta(seconds=90061)), "1d1h1m1s")
        self.assertEqual(fmt_duration(timedelta(minutes=90)), "1h30m0s")

    def test_business_days(self):
        # 2026-01-05 is a Monday, 2026-01-09 a Friday, 2026-01-12 a Monday.
        self.assertEqual(business_days_between("2026-01-05", "2026-01-09"), 4)
        self.assertEqual(business_days_between("2026-01-09", "2026-01-12"), 1)
        self.assertEqual(business_days_between("2026-01-09", "2026-01-05"), -4)


if __name__ == "__main__":
    unittest.main()
