
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.*;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class WordCounterTest {

    @TempDir
    Path tempDir;

    @Test
    public void testWordFrequency() throws Exception {

        Path file = tempDir.resolve("sample.txt");

        Files.writeString(file, "Java java Python JAVA");

        Map<String, Integer> result =
                WordCounter.countWords(file);

        assertEquals(3, result.get("java"));
        assertEquals(1, result.get("python"));
        assertEquals(2, result.size());
    }

    @Test
    public void testIgnorePunctuation() throws Exception {

        Path file = tempDir.resolve("punctuation.txt");

        Files.writeString(file, "Hello, hello! World.");

        Map<String, Integer> result =
                WordCounter.countWords(file);

        assertEquals(2, result.get("hello"));
        assertEquals(1, result.get("world"));
    }

    @Test
    public void testEmptyFile() throws Exception {

        Path file = tempDir.resolve("empty.txt");

        Files.writeString(file, "");

        Map<String, Integer> result =
                WordCounter.countWords(file);

        assertTrue(result.isEmpty());
    }
}
