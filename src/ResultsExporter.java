
import java.nio.file.*;
import java.util.*;
import java.io.*;

public class ResultsExporter {

    public static void main(String[] args) throws Exception {

        List<Path> files;

        try (var stream = Files.list(Paths.get("books"))) {
            files = stream
                    .filter(p -> p.toString().endsWith(".txt"))
                    .sorted()
                    .toList();
        }

        Map<String, Integer> counts =
                MultiThreadAnalyzer.analyze(files);

        List<Map.Entry<String, Integer>> topWords =
                counts.entrySet()
                        .stream()
                        .sorted(Map.Entry.<String, Integer>comparingByValue()
                                .reversed()
                                .thenComparing(Map.Entry.comparingByKey()))
                        .limit(20)
                        .toList();

        Files.createDirectories(Paths.get("results"));

        try (PrintWriter writer =
                new PrintWriter("results/top20_words.csv")) {

            writer.println("Word,Frequency");

            for (Map.Entry<String, Integer> entry : topWords) {
                writer.println(entry.getKey() + "," + entry.getValue());
            }
        }

        System.out.println("CSV file created successfully!");
        System.out.println("Location: results/top20_words.csv");
    }
}
