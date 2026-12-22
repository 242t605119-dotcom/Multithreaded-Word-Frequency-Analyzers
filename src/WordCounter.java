
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class WordCounter {

    public static Map<String, Integer> countWords(Path file) throws IOException {

        Map<String, Integer> wordCounts = new HashMap<>();

        String content = Files.readString(file).toLowerCase();

        Pattern pattern = Pattern.compile("[a-z]+");
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()) {
            String word = matcher.group();
            wordCounts.merge(word, 1, Integer::sum);
        }

        return wordCounts;
    }
}
