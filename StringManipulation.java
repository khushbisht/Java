import java.util.Scanner;

class Q3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for user input

        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine(); // Read input

        // Call the methods to perform tasks
        int wordCount = countWords(sentence);
        String capitalizedSentence = capitalizeWords(sentence);
        String reversedVowelWords = reverseVowelWords(sentence);
        String reversedAndToggledConsonantWords = reverseAndToggleConsonantWords(sentence);

        // Display the results
        display(wordCount, capitalizedSentence, reversedVowelWords, reversedAndToggledConsonantWords);

        scanner.close(); // Close scanner
    }

    // Count the number of words in a sentence
    static int countWords(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        return words.length;
    }

    // Capitalize the first letter of each word in a sentence
    static String capitalizeWords(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        StringBuilder capitalizedSentence = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                capitalizedSentence.append(Character.toUpperCase(word.charAt(0)))
                .append(word.substring(1)).append(" ");
            }
        }

        return capitalizedSentence.toString().trim();
    }

    // Reverse words beginning with a vowel
    static String reverseVowelWords(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0 && "AEIOUaeiou".indexOf(word.charAt(0)) >= 0) {
                result.append(new StringBuilder(word).reverse().toString()).append(" ");
            } else {
                result.append(word).append(" ");
            }
        }

        return result.toString().trim();
    }

    // Reverse and toggle case for words beginning with a consonant
    static String reverseAndToggleConsonantWords(String sentence) {
        String[] words = sentence.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0 && "AEIOUaeiou".indexOf(word.charAt(0)) < 0) {
                StringBuilder reversedWord = new StringBuilder(word).reverse();
                for (int i = 0; i < reversedWord.length(); i++) {
                    char ch = reversedWord.charAt(i);
                    reversedWord.setCharAt(i, Character.isLowerCase(ch) ? Character.toUpperCase(ch) : Character.toLowerCase(ch));
                }
                result.append(reversedWord).append(" ");
            } else {
                result.append(word).append(" ");
            }
        }

        return result.toString().trim();
    }

    // Display results
    static void display(int wordCount, String capitalizedSentence, String reversedVowelWords, String reversedAndToggledConsonantWords) {
        System.out.println("\na. Number of words: " + wordCount);
        System.out.println("Capitalized Sentence: " + capitalizedSentence);
        System.out.println("\nb. Sentence with Vowel Words Reversed: " + reversedVowelWords);
        System.out.println("\nc. Sentence with Consonant Words Reversed and Case Toggled: " + reversedAndToggledConsonantWords);
    }
}
