import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;
import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.*;


public class AnagramFinderTest {
    private AnagramFinder anagramFinder;


    @BeforeEach
    void setUp() {
        anagramFinder = new AnagramFinder();
    }

    private Path createTempFileWithWords(List<String> words) throws IOException {
        Path tempFile = Files.createTempFile("words", ".txt");
        Files.write(tempFile, words);
        return tempFile;
    }

    @Test
    void testGroupAnagram_withValidWords() throws IOException {
        List<String> words = List.of("listen", "silent", "enlist", "rat", "tar", "art", "hello");
        Path file = createTempFileWithWords(words);

        List<List<String>> result = anagramFinder.groupAnagramByFile(file.toString());

        // Checks that all groups exist
        assertEquals(3, result.size());

        // Checks that one of the groups contains all variants of the anagram "listen"
        assertTrue(result.stream()
                .anyMatch(group -> group.containsAll(List.of("listen", "silent", "enlist"))));

        // Check the group for "rat"
        assertTrue(result.stream()
                .anyMatch(group -> group.containsAll(List.of("rat", "tar", "art"))));

        //  Checks word without anagram
        assertTrue(result.stream()
                .anyMatch(group -> group.contains("hello")));
    }

    @Test
    void testGroupAnagram_withEmptyFile() throws IOException {
        Path file = createTempFileWithWords(List.of());

        List<List<String>> result = anagramFinder.groupAnagramByFile(file.toString());

        assertTrue(result.isEmpty());
    }

    @Test
    void testGroupAnagram_withSingleWord() throws IOException {
        Path file = createTempFileWithWords(List.of("java"));

        List<List<String>> result = anagramFinder.groupAnagramByFile(file.toString());

        assertEquals(1, result.size());
        assertEquals(List.of("java"), result.get(0));
    }

    @Test
    void testGroupAnagram_fileNotFound() {
        assertThrows(RuntimeException.class, () -> anagramFinder.groupAnagramByFile("nonexistent.txt"));
    }
}
