import os, sys, tempfile, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from habittracker import HabitTracker


class TestHabitTracker(unittest.TestCase):
    def setUp(self):
        self.dir = tempfile.TemporaryDirectory()
        self.tr = HabitTracker(os.path.join(self.dir.name, "habits.json"))
        self.tr.add_habit("read", on="2026-01-01")
        for d in ("2026-01-01", "2026-01-02", "2026-01-03", "2026-01-05"):
            self.tr.checkin("read", on=d)

    def tearDown(self):
        self.dir.cleanup()

    def test_streaks(self):
        self.assertEqual(self.tr.current_streak("read", today="2026-01-03"), 3)
        self.assertEqual(self.tr.current_streak("read", today="2026-01-06"), 1)  # yesterday still alive
        self.assertEqual(self.tr.current_streak("read", today="2026-01-08"), 0)  # a full day missed
        self.assertEqual(self.tr.longest_streak("read"), 3)
        self.assertEqual(self.tr.total("read"), 4)

    def test_duplicate_checkin_and_persistence(self):
        self.tr.checkin("read", on="2026-01-05")
        self.assertEqual(self.tr.total("read"), 4)
        again = HabitTracker(os.path.join(self.dir.name, "habits.json"))
        self.assertEqual(again.total("read"), 4)

    def test_errors(self):
        with self.assertRaises(ValueError):
            self.tr.add_habit("read")
        with self.assertRaises(KeyError):
            self.tr.checkin("nope")


if __name__ == "__main__":
    unittest.main()
