//Write a program to count number of occurrences of a word in a file. The file name and word should be supplied through commandline.
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Question13 {

    public static void main(String[] args) {

        // Check if required command-line arguments are provided
        if (args.length < 2) {
            System.out.println("Usage: java Question3 <filename> <word>");
            return;
        }

        String fileName = args[0];
        String searchWord = args[1];
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {

            String line;

            // Read file line by line
            while ((line = reader.readLine()) != null) {

                // Split line into words
                String[] words = line.split("\\W+");

                // Count occurrences
                for (String word : words) {
                    if (word.equalsIgnoreCase(searchWord)) {
                        count++;
                    }
                }
            }

            System.out.println("The word \"" + searchWord + "\" occurred " + count + " times.");

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}
