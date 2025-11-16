import java.util.Scanner;

class Q2{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Scanner for user input
        
        // Prompt the user for input
        System.out.print("Enter a word: ");
        String inputWord = scanner.nextLine(); // Read the input word
        
        StringBuilder encrypted = new StringBuilder(); // StringBuilder for efficient string manipulation

        // Loop through each character in the input word
        for (char ch : inputWord.toCharArray()) {
            // Check and replace the character based on the encryption criteria using if-else
            if (ch == 'A' || ch == 'a') {
                encrypted.append('I');
            } else if (ch == 'E' || ch == 'e') {
                encrypted.append('O');
            } else if (ch == 'I' || ch == 'i') {
                encrypted.append('U');
            } else if (ch == 'O' || ch == 'o') {
                encrypted.append('A');
            } else if (ch == 'U' || ch == 'u') {
                encrypted.append('E');
            } else {
                encrypted.append(ch); // If it's not a vowel, keep it as it is
            }
        }

        // Display the encrypted word
        System.out.println("Encrypted word: " + encrypted.toString());
        
        scanner.close(); // Close the scanner to avoid resource leaks
    }
}
