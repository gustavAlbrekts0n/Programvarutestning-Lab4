import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Search {
    
    public static void main(String[] args) {

        if (args.length < 2) {
            System.out.println("Usage: java Search <pattern> <file>");
            return;
        }

        String pattern = args[0];
        String file = args[1];

        searchFile(pattern, file);
    }

    private static void searchFile(String pattern, String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(pattern)) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }
}
