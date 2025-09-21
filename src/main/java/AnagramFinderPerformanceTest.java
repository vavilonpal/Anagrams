import java.util.List;
import java.util.Random;
import java.util.ArrayList;

public class AnagramFinderPerformanceTest {
    private static final String ALPHABET = "abcdefghijklmnopqrstuvwxyz";
    private static final Random RANDOM = new Random();

    public void performanceCheck(int wordCount, int wordLength) {
        List<String> generatedWords = new ArrayList<>(wordCount);
        AnagramFinder finder = new AnagramFinder();

        System.out.println("Generation " + wordCount + " words...");

        for (int i = 0; i < wordCount; i++) {
            generatedWords.add(generateRandomWord(wordLength));
        }
        System.out.println("The words are generated. The launch of the test...");

        long start = System.currentTimeMillis();
        finder.groupAnagramByList(generatedWords);
        long end = System.currentTimeMillis();

        System.out.println("Lead Time: " + (end - start) + " мс");
    }

    private String generateRandomWord(int length) {
        StringBuilder stringBuilder = new StringBuilder(length);

        for (int i = 0; i < length; i++) {
            stringBuilder.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
        }
        return stringBuilder.toString();
    }
}
