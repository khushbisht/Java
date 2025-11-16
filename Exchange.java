    import java.util.Scanner;

class Exchange {
    String sent;
    String rev;
    int size;

    Exchange() {
        sent = "";
        rev = "";
        size = 0;
    }

    void read() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence (terminated by a full stop):");
        sent = sc.nextLine();
        if (sent.charAt(sent.length() - 1) == '.') {
            sent = sent.substring(0, sent.length() - 1); // Remove the full stop
        }
        size = sent.length();
    }

    void exfirstlast() {
        String[] words = sent.split(" ");
        StringBuilder newSentence = new StringBuilder();

        for (String word : words) {
            if (word.length() > 1) {
                // Interchange first and last letters
                String newWord = word.charAt(word.length() - 1) + 
                                 word.substring(1, word.length() - 1) + 
                                 word.charAt(0);
                newSentence.append(newWord).append(" ");
            } else {
                // Keep single-letter words unchanged
                newSentence.append(word).append(" ");
            }
        }

        rev = newSentence.toString().trim(); // Trim to remove trailing space
    }

    void display() {
        System.out.println("Original Sentence: " + sent);
        System.out.println("Modified Sentence: " + rev);
    }

    public static void main(String[] args) {
        Exchange obj = new Exchange();
        obj.read();
        obj.exfirstlast();
        obj.display();
    }
}
