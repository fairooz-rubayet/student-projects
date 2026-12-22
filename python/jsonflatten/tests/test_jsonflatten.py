import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from jsonflatten import flatten, unflatten


class TestJsonFlatten(unittest.TestCase):
    def test_flatten_paths(self):
        data = {"a": {"b": [1, 2]}, "c": None}
        self.assertEqual(flatten(data), {"a.b.0": 1, "a.b.1": 2, "c": None})

    def test_roundtrip(self):
        data = {"user": {"name": "Sam", "tags": ["x", "y"], "meta": {"age": 30}},
                "items": [{"id": 1}, {"id": 2}], "empty_list": [], "empty_obj": {}}
        self.assertEqual(unflatten(flatten(data)), data)

    def test_custom_sep(self):
        flat = flatten({"a": {"b": 1}}, sep="/")
        self.assertEqual(flat, {"a/b": 1})
        self.assertEqual(unflatten(flat, sep="/"), {"a": {"b": 1}})


if __name__ == "__main__":
    unittest.main()
