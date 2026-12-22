import os, sys, tempfile, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from pomodoro import PomodoroEngine, load_stats, save_session_stats


class TestPomodoro(unittest.TestCase):
    def test_work_break_cycle(self):
        e = PomodoroEngine(work_seconds=10, break_seconds=5, cycles=2)
        e.start()
        ev = e.tick(10)
        self.assertIn("work-complete", ev)
        self.assertEqual(e.phase, "break")
        self.assertEqual(e.completed_cycles, 1)
        ev = e.tick(5)
        self.assertEqual(e.phase, "work")
        e.tick(10)
        self.assertEqual(e.phase, "done")
        self.assertEqual(e.total_focus_seconds, 20)

    def test_tick_overshoot(self):
        e = PomodoroEngine(work_seconds=10, break_seconds=5, cycles=1)
        e.start()
        e.tick(1000)
        self.assertEqual(e.phase, "done")
        self.assertEqual(e.total_focus_seconds, 10)

    def test_stats_persistence(self):
        e = PomodoroEngine(work_seconds=10, break_seconds=5, cycles=1)
        e.start(); e.tick(10)
        with tempfile.TemporaryDirectory() as d:
            path = os.path.join(d, "stats.json")
            save_session_stats(path, e)
            stats = load_stats(path)
            self.assertEqual(stats["sessions"], 1)
            self.assertEqual(stats["total_focus_seconds"], 10)
            self.assertEqual(stats["completed_cycles"], 1)


if __name__ == "__main__":
    unittest.main()
