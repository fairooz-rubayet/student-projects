import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from stopwatch import Stopwatch, format_duration


class FakeClock:
    def __init__(self):
        self.t = 100.0
    def __call__(self):
        return self.t
    def advance(self, s):
        self.t += s


class TestStopwatch(unittest.TestCase):
    def test_laps_and_stop(self):
        clock = FakeClock()
        sw = Stopwatch(clock=clock)
        sw.start()
        clock.advance(10); sw.lap()
        clock.advance(5); sw.lap()
        clock.advance(3)
        self.assertEqual(sw.elapsed(), 18.0)
        self.assertEqual(sw.stop(), 18.0)
        self.assertEqual(sw.laps(), [10.0, 5.0])
        self.assertEqual(sw.elapsed(), 18.0)  # frozen after stop

    def test_reset_and_errors(self):
        sw = Stopwatch(clock=FakeClock())
        with self.assertRaises(RuntimeError):
            sw.lap()
        sw.start()
        with self.assertRaises(RuntimeError):
            sw.start()
        sw.reset()
        self.assertFalse(sw.running)
        self.assertEqual(sw.elapsed(), 0.0)
        self.assertEqual(sw.laps(), [])

    def test_format(self):
        self.assertEqual(format_duration(65), "01:05")
        self.assertEqual(format_duration(3661), "1:01:01")


if __name__ == "__main__":
    unittest.main()
