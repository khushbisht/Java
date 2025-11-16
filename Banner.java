import java.util.*;

public class Banner {
    int n;
    String teams[];

    Banner(int x) {
        n = x;
        if (n >= 2 && n <= 9) {
            teams = new String[n];
        }
    }

    void input() {
        Scanner sc = new Scanner(System.in);
        for (int a = 0; a < n; a++) {
            System.out.println("Team " + (a + 1) + ":");
            teams[a] = sc.nextLine();
        }
    }

    void display() {
        int count = 0;
        int max = 0;
        char ch;
        for (int i = 0; i < n; i++) {
            count = teams[i].length();
            if (count > max) {
                max = count;
            }
        }

        for (int i = 0; i < max; i++) {
            for (int j = 0; j < n; j++) {
                if (i < teams[j].length()) {
                    ch = teams[j].charAt(i);
                    System.out.print(ch + "\t");
                } else {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of teams:");
        int n = sc.nextInt();
        sc.nextLine(); // consume the newline character

        Banner b = new Banner(n);
        b.input();
        b.display();
    }
}
