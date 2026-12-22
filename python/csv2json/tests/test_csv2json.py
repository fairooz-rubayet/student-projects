import os, sys, tempfile, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from csv2json import csv_to_json, json_to_csv_rows, infer_value


class TestCsv2Json(unittest.TestCase):
    def test_infer(self):
        self.assertEqual(infer_value("42"), 42)
        self.assertEqual(infer_value("2.5"), 2.5)
        self.assertIs(infer_value("true"), True)
        self.assertIsNone(infer_value(""))
        self.assertEqual(infer_value("hello"), "hello")

    def test_csv_to_json(self):
        with tempfile.NamedTemporaryFile("w", suffix=".csv", delete=False) as fh:
            fh.write("a,b\n1,true\n2.5,\n")
            path = fh.name
        try:
            self.assertEqual(csv_to_json(path), [{"a": "1", "b": "true"}, {"a": "2.5", "b": ""}])
            self.assertEqual(csv_to_json(path, infer=True),
                             [{"a": 1, "b": True}, {"a": 2.5, "b": None}])
        finally:
            os.unlink(path)

    def test_json_to_csv_rows_union_keys(self):
        fields, rows = json_to_csv_rows([{"a": 1}, {"b": 2, "a": 3}])
        self.assertEqual(fields, ["a", "b"])
        self.assertEqual(rows[1], {"b": 2, "a": 3})
        with self.assertRaises(ValueError):
            json_to_csv_rows({"not": "a list"})


if __name__ == "__main__":
    unittest.main()
