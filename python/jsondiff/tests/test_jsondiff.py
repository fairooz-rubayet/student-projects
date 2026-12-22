import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from jsondiff import diff, format_diff


class TestJsonDiff(unittest.TestCase):
    def test_identical(self):
        self.assertEqual(diff({"a": [1, 2]}, {"a": [1, 2]}), [])

    def test_nested_changes(self):
        a = {"x": 1, "y": {"z": 2}, "gone": True}
        b = {"x": 2, "y": {"z": 2, "new": 3}}
        got = {(d["path"], d["kind"]) for d in diff(a, b)}
        self.assertEqual(got, {("$.x", "changed"), ("$.gone", "removed"), ("$.y.new", "added")})

    def test_list_and_types(self):
        got = diff([1, "a"], [1, 2, 3])
        kinds = {(d["path"], d["kind"]) for d in got}
        self.assertEqual(kinds, {("$[1]", "type_changed"), ("$[2]", "added")})
        self.assertTrue(any(line.startswith("~") or line.startswith("type") for line in format_diff(got)))


if __name__ == "__main__":
    unittest.main()
