import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Usage: java Main <filename>");
            return;
        }
        // Get filename by console params
        String fileName = args[0];
        AnagramFinder anagramFinder = new AnagramFinder();
        List<List<String>> anagramGroupsList = anagramFinder.groupAnagramByFile(fileName);
        anagramGroupsList.forEach(System.out::println);

        /*String fileName = "sample.txt";
        AnagramFinder anagramFinder= new AnagramFinder();

        List<List<String>> anagramGroupsList = anagramFinder.groupAnagramByFile(fileName);
        anagramGroupsList.forEach(System.out::println);*/



    }
}
