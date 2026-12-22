
import java.nio.file.*;
import java.util.*;

public class TopWords {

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

        System.out.println("TOP 20 MOST FREQUENT WORDS");
        System.out.println("--------------------------");

        counts.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue()
                        .reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(20)
                .forEach(entry ->
                        System.out.println(
                                entry.getKey() + " : " + entry.getValue()
                        ));
    }
}
