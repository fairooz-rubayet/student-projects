import os, sys, tempfile, unittest
sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
from fileorganizer import categorize, organize


class TestFileOrganizer(unittest.TestCase):
    def setUp(self):
        self.dir = tempfile.TemporaryDirectory().name
        os.makedirs(self.dir)
        for name in ("photo.jpg", "notes.txt", "song.mp3", "mystery.xyz"):
            with open(os.path.join(self.dir, name), "w") as fh:
                fh.write(name)
        os.makedirs(os.path.join(self.dir, "subdir"))

    def test_categorize(self):
        self.assertEqual(categorize("a.PNG"), "Images")
        self.assertEqual(categorize("b.pdf"), "Documents")
        self.assertEqual(categorize("c.unknown"), "Other")

    def test_dry_run_moves_nothing(self):
        actions = organize(self.dir, apply=False)
        self.assertEqual(len(actions), 4)
        self.assertTrue(os.path.exists(os.path.join(self.dir, "photo.jpg")))

    def test_apply_and_collision(self):
        os.makedirs(os.path.join(self.dir, "Images"))
        with open(os.path.join(self.dir, "Images", "photo.jpg"), "w") as fh:
            fh.write("original")
        organize(self.dir, apply=True)
        self.assertTrue(os.path.exists(os.path.join(self.dir, "Images", "photo (1).jpg")))
        with open(os.path.join(self.dir, "Images", "photo.jpg")) as fh:
            self.assertEqual(fh.read(), "original")  # never overwritten
        self.assertTrue(os.path.exists(os.path.join(self.dir, "Documents", "notes.txt")))


if __name__ == "__main__":
    unittest.main()
