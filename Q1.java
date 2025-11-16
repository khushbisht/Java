import java.util.Scanner;

class Q1 {
    String word; // to store the word input
    String frequencyResult = "";
    String removedDuplicates = "";
    String toggledWord = "";
    int vowelCount = 0, consonantCount = 0;

    // Method to input word
    void inputWord() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a word: ");
        word = sc.next();
    }

    // a. Method to show frequency of each character
    void showFrequency() {
        String str = word;
        String temp = "";  // to store checked characters
        frequencyResult += "Character\tFrequency\n";

        while (str.length() > 0) {
            char ch = str.charAt(0); // check first character
            int freq = 0;

            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == ch) {
                    freq++;
                }
            }

            frequencyResult += ch + "\t\t" + freq + "\n";
            str = str.replace(ch + "", ""); // remove all occurrences of current char
        }
    }

    // b. Method to remove duplicates
    void removeDuplicates() {
        String newstr = "";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (newstr.indexOf(ch) == -1) {
                newstr += ch; // if the character is not already present
            }
        }
        removedDuplicates = newstr;
    }

    // c. Method to toggle the word
    void toggleWord() {
        String result = "";
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (Character.isUpperCase(ch)) {
                result += Character.toLowerCase(ch);
            } else {
                result += Character.toUpperCase(ch);
            }
        }
        toggledWord = result;
    }

    // d. Method to count vowels and consonants
    void countVowelsAndConsonants() {
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if ("AEIOUaeiou".indexOf(ch) >= 0) {
                vowelCount++;
            } else {
                consonantCount++;
            }
        }
    }

    // Method to display all the results
    void display() {
        System.out.println(frequencyResult);
        System.out.println("Word after removing duplicates: " + removedDuplicates);
        System.out.println("Word after toggling: " + toggledWord);
        System.out.println("Vowels: " + vowelCount);
        System.out.println("Consonants: " + consonantCount);
    }

    // Main method
    public static void main(String[] args) {
        Q1 obj = new Q1();

        // Step-wise operations
        obj.inputWord();
        obj.showFrequency();
        obj.removeDuplicates();
        obj.toggleWord();
        obj.countVowelsAndConsonants();

        // Display results
        obj.display();
    }
}
