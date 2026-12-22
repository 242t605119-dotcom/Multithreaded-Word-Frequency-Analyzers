
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;
import java.io.*;

public class MultiThreadAnalyzer {

    public static Map<String, Integer> analyze(List<Path> files)
            throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(files.size());

        try {
            List<Future<Map<String, Integer>>> futures =
                    new ArrayList<>();

            for (Path file : files) {
                futures.add(executor.submit(
                        () -> WordCounter.countWords(file)
                ));
            }

            Map<String, Integer> totalCounts = new HashMap<>();

            for (Future<Map<String, Integer>> future : futures) {
                Map<String, Integer> counts = future.get();

                counts.forEach((word, count) ->
                        totalCounts.merge(word, count, Integer::sum));
            }

            return totalCounts;

        } finally {
            executor.shutdown();
        }
    }

    public static void main(String[] args) throws Exception {

        List<Path> files = Files.list(Paths.get("books"))
                .filter(path -> path.toString().endsWith(".txt"))
                .sorted()
                .toList();

        long start = System.nanoTime();

        Map<String, Integer> result = analyze(files);

        long end = System.nanoTime();

        System.out.println("Multithreaded Execution");
        System.out.println("Total unique words: " + result.size());

        System.out.println("Execution time: "
                + (end - start) / 1_000_000.0 + " ms");
    }
}
