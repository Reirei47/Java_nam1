import java.util.Scanner;
public class Keyboard {
    public static final Scanner sc = new Scanner(System.in);

    public static void closeScanner() {
        sc.close();
    }
    public static int nextIntSafe() {
        int num = sc.nextInt();
        sc.nextLine(); // clear buffer
        return num;
    }

}

