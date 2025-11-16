import java.util.*;

class Q3 {

    static String s; // Input string
    static String s1; // For capitalizing words
    static String str; // For reversing vowel words
    static String newStr; // For reversing and toggling consonant words

    // Count words and capitalize first letter of each word
    static void wordCountAndCapitalize() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        s = scanner.nextLine();
        String words[] = s.split("[ ]+");
        s1 = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > 0) {
                s1 += Character.toUpperCase(words[i].charAt(0)) + words[i].substring(1) + " ";
            }
        }
    }

    // Reverse words that begin with a vowel
    static void reverseVowelWords() {
        String words[] = s.split("[ ]+");
        str = "";
        for (String word : words) {
            if (word.length() > 0 && "AEIOUaeiou".indexOf(word.charAt(0)) >= 0) {
                String rev = "";
                for (int j = word.length() - 1; j >= 0; j--) {
                    rev += word.charAt(j);
                }
                str += rev + " ";
            } else {
                str += word + " ";
            }
        }
    }

    // Reverse and toggle case of consonant words
    static void reverseToggleConsonantWords() {
        String words[] = s.split("[ ]+");
        newStr = "";
        for (String word : words) {
            if (word.length() > 0 && "AEIOUaeiou".indexOf(word.charAt(0)) < 0) {
                String rev = "";
                for (int j = word.length() - 1; j >= 0; j--) {
                    char ch = word.charAt(j);
                    if (Character.isLowerCase(ch)) {
                        rev += Character.toUpperCase(ch);
                    } else {
                        rev += Character.toLowerCase(ch);
                    }
                }
                newStr += rev + " ";
            } else {
                newStr += word + " ";
            }
        }
    }

    // Display results
    static void display() {
        System.out.println("Capitalized Sentence: " + s1.trim());
        System.out.println("Reversed Vowel Words: " + str.trim());
        System.out.println("Reversed and Toggled Consonant Words: " + newStr.trim());
    }

    public static void main(String[] args) {
        wordCountAndCapitalize();
        reverseVowelWords();
        reverseToggleConsonantWords();
        display(); // Call display to show all results
    }
}
