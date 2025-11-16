import java.util.*;

class Q3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in); // Create a scanner for input
        System.out.print("Enter a sentence: "); // Prompt for input
        String str = s.nextLine(); // Read the entire line as input

        // Split the input string into words
        String words[] = str.split("[ ,;?.!]+");

        // Insertion Sort to arrange words in alphabetical order
        for (int i = 1; i < words.length; i++) {
            String key = words[i]; // The current word to insert
            int j = i - 1;

            // Move elements of words[0..i-1], that are greater than key,
            // to one position ahead of their current position
            while (j >= 0 && words[j].compareTo(key) > 0) {
                words[j + 1] = words[j];
                j = j - 1;
            }
            words[j + 1] = key; // Insert the current word
        }

        // Display the sorted words
        System.out.println("Words after arranging in alphabetical order:");
        for (int i = 0; i < words.length; i++) {
            System.out.print(words[i] + " "); // Print each word
        }
        System.out.println(); // Print a new line after all words
    }
}
