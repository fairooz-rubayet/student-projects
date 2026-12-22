import os, sys, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from mdlint import lint_markdown


def rules(text, **kw):
    return {r for _, r, _ in lint_markdown(text, **kw)}


class TestMdlint(unittest.TestCase):
    def test_clean(self):
        self.assertEqual(lint_markdown("# Title\n\nSome text.\n"), [])

    def test_heading_skip_and_multiple_h1(self):
        got = rules("# One\n\n### Deep\n\n# Two\n")
        self.assertIn("heading-skip", got)
        self.assertIn("multiple-h1", got)

    def test_trailing_ws_long_line_no_final_newline(self):
        got = rules("text with trailing space \n" + "x" * 200)
        self.assertIn("trailing-whitespace", got)
        self.assertIn("long-line", got)
        self.assertIn("no-final-newline", got)

    def test_code_fence_headings_ignored(self):
        got = rules("# T\n\n```\n### not a heading\n```\n")
        self.assertNotIn("heading-skip", got)


if __name__ == "__main__":
    unittest.main()
