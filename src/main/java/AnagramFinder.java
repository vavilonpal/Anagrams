import java.util.*;
import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileNotFoundException;

public class AnagramFinder {

    public List<List<String>> groupAnagramByFile(String fileName) {
        List<String> words = readFile(fileName);
        Map<String, List<String>> map = new HashMap<>();

        words.forEach((word) -> {
            char[] charArray = word.toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        });

        return new ArrayList<>(map.values());
    }

    public List<List<String>> groupAnagramByList(List<String> words) {
        Map<String, List<String>> map = new HashMap<>();

        words.forEach((word) -> {
            char[] charArray = word.toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        });

        return new ArrayList<>(map.values());
    }


    private List<String> readFile(String fileName) {
        List<String> words = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                words.add(line);
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return words;
    }

}
