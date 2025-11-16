import java.util.Scanner;

class StringWS1_23 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sent = s.nextLine();
        String[] words = sent.split("[ ,;?.!]+");
        System.out.print("Enter a word to search: ");
        String searchWord = s.next();
        java.util.Arrays.sort(words);
        int left = 0, right = words.length - 1;
        boolean found = false;

        while (left <= right) {
            int mid = (left + right) / 2;
            if (words[mid].equalsIgnoreCase(searchWord)) {
                found = true;
                break;
            }
            if (words[mid].compareToIgnoreCase(searchWord) < 0) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (found) {
            System.out.println("The word \"" + searchWord + "\" is present in the sentence.");
        } else {
            System.out.println("The word \"" + searchWord + "\" is not present in the sentence.");
        }
    }
}
