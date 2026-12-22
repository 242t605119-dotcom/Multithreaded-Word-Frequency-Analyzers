
import java.nio.file.*;
import java.util.*;

public class CompareAnalyzer {

    public static void main(String[] args) throws Exception {

        List<Path> files;

        try (var stream = Files.list(Paths.get("books"))) {
            files = stream
                    .filter(p -> p.toString().endsWith(".txt"))
                    .sorted()
                    .toList();
        }

        Map<String, Integer> single =
                SingleThreadAnalyzer.analyze(files);

        Map<String, Integer> multi =
                MultiThreadAnalyzer.analyze(files);

        if (single.equals(multi)) {
            System.out.println("SUCCESS: Both versions produce identical counts!");
        } else {
            System.out.println("ERROR: Word counts do not match!");
        }

        System.out.println("Single-thread unique words: " + single.size());
        System.out.println("Multithread unique words: " + multi.size());
    }
}
