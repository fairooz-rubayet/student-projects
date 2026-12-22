import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

/** Usage: java Main [file]  (reads stdin when no file is given) */
public class Main {
    public static void main(String[] args) throws Exception {
        String text = args.length > 0
                ? Files.readString(Path.of(args[0]))
                : new String(System.in.readAllBytes());
        WordFreq.Analysis a = WordFreq.analyze(text, 20);
        System.out.printf("words=%d unique=%d avgWordLength=%.2f flesch=%.1f%n",
                a.totalWords(), a.uniqueWords(), a.avgWordLength(), a.fleschReadingEase());
        for (Map.Entry<String, Integer> e : a.top()) {
            System.out.printf("%s %d%n", e.getKey(), e.getValue());
        }
    }
}
