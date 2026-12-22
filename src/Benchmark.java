
import java.nio.file.*;
import java.util.*;

public class Benchmark {

    public static void main(String[] args) throws Exception {

        List<Path> files;

        try (var stream = Files.list(Paths.get("books"))) {
            files = stream
                    .filter(p -> p.toString().endsWith(".txt"))
                    .sorted()
                    .toList();
        }

        long[] singleTimes = new long[3];
        long[] multiTimes = new long[3];

        System.out.println("SINGLE-THREADED RESULTS");

        for (int i = 0; i < 3; i++) {
            long start = System.nanoTime();

            SingleThreadAnalyzer.analyze(files);

            long end = System.nanoTime();

            singleTimes[i] = end - start;

            System.out.printf("Run %d: %.3f ms%n",
                    i + 1, singleTimes[i] / 1_000_000.0);
        }

        System.out.println("\nMULTITHREADED RESULTS");

        for (int i = 0; i < 3; i++) {
            long start = System.nanoTime();

            MultiThreadAnalyzer.analyze(files);

            long end = System.nanoTime();

            multiTimes[i] = end - start;

            System.out.printf("Run %d: %.3f ms%n",
                    i + 1, multiTimes[i] / 1_000_000.0);
        }

        System.out.println("\nAVERAGE EXECUTION TIMES");

        double singleAvg = Arrays.stream(singleTimes).average().orElse(0)
                / 1_000_000.0;

        double multiAvg = Arrays.stream(multiTimes).average().orElse(0)
                / 1_000_000.0;

        System.out.printf("Single-threaded: %.3f ms%n", singleAvg);
        System.out.printf("Multithreaded: %.3f ms%n", multiAvg);

        System.out.printf("Speed-up: %.2fx%n", singleAvg / multiAvg);
    }
}
