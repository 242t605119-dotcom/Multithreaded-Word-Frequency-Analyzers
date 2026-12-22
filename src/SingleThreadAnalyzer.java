
import java.nio.file.*;
import java.util.*;
import java.io.*;

public class SingleThreadAnalyzer {

    public static Map<String, Integer> analyze(List<Path> files)
            throws IOException {

        Map<String, Integer> totalCounts = new HashMap<>();

        for (Path file : files) {

            Map<String, Integer> counts =
                    WordCounter.countWords(file);

            counts.forEach((word, count) ->
                    totalCounts.merge(word, count, Integer::sum));
        }

        return totalCounts;
    }

    public static void main(String[] args) throws Exception {

        List<Path> files = Files.list(Paths.get("books"))
                .filter(path -> path.toString().endsWith(".txt"))
                .sorted()
                .toList();

        long start = System.nanoTime();

        Map<String, Integer> result = analyze(files);

        long end = System.nanoTime();

        System.out.println("Single Thread Execution");
        System.out.println("Total unique words: " + result.size());

        System.out.println("Execution time: "
                + (end - start) / 1_000_000.0 + " ms");
    }
}
