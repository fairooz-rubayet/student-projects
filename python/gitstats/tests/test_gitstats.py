import os, subprocess, sys, tempfile, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from gitstats import analyse


def commit(repo, text, author, date):
    with open(os.path.join(repo, "f.txt"), "a") as fh:
        fh.write(text + "\n")
    env = dict(os.environ, GIT_AUTHOR_DATE=date, GIT_COMMITTER_DATE=date,
               GIT_AUTHOR_NAME=author, GIT_COMMITTER_NAME=author,
               GIT_AUTHOR_EMAIL="t@example.com", GIT_COMMITTER_EMAIL="t@example.com")
    subprocess.run(["git", "-C", repo, "add", "-A"], check=True, capture_output=True, env=env)
    subprocess.run(["git", "-C", repo, "commit", "-q", "-m", text], check=True, capture_output=True, env=env)


class TestGitstats(unittest.TestCase):
    def test_analyse_temp_repo(self):
        with tempfile.TemporaryDirectory() as repo:
            subprocess.run(["git", "-C", repo, "init", "-q"], check=True)
            commit(repo, "one", "Alice", "2026-01-05T10:00:00")
            commit(repo, "two", "Alice", "2026-01-20T10:00:00")
            commit(repo, "three", "Bob", "2026-02-02T10:00:00")
            s = analyse(repo)
            self.assertEqual(s["commits"], 3)
            self.assertEqual(s["authors"], {"Alice": 2, "Bob": 1})
            self.assertEqual(s["months"], {"2026-01": 2, "2026-02": 1})
            self.assertEqual(s["first_commit"], "2026-01-05")
            self.assertEqual(s["last_commit"], "2026-02-02")


if __name__ == "__main__":
    unittest.main()
