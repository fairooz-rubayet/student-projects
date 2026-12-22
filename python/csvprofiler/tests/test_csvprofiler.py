import os, sys, tempfile, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from csvprofiler import profile_csv


class TestCsvProfiler(unittest.TestCase):
    def setUp(self):
        fd, self.path = tempfile.mkstemp(suffix=".csv")
        with os.fdopen(fd, "w") as fh:
            fh.write("a,b,name\n1,2.5,x\n2,,y\n3,4.5,x\n")

    def tearDown(self):
        os.unlink(self.path)

    def test_types_and_stats(self):
        p = profile_csv(self.path)
        self.assertEqual(p["rows"], 3)
        self.assertEqual(p["duplicate_rows"], 0)
        a = p["columns"]["a"]
        self.assertEqual(a["type"], "integer")
        self.assertEqual((a["min"], a["max"], a["mean"]), (1.0, 3.0, 2.0))
        b = p["columns"]["b"]
        self.assertEqual(b["type"], "number")
        self.assertEqual(b["missing"], 1)
        name = p["columns"]["name"]
        self.assertEqual(name["type"], "string")
        self.assertEqual(name["unique"], 2)
        self.assertEqual(name["top_values"][0], ("x", 2))

    def test_duplicate_rows(self):
        with open(self.path, "a") as fh:
            fh.write("1,2.5,x\n")
        self.assertEqual(profile_csv(self.path)["duplicate_rows"], 1)


if __name__ == "__main__":
    unittest.main()
