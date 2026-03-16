package input;
import java.util.*;

public class Keyboard {
    public static final Scanner scanner = new Scanner(System.in);
    public static int nextIntSafe() {
        int num = scanner.nextInt();
        scanner.nextLine(); // clear buffer
        return num;
}   
public static Double nextDoubleSafe() {
        Double num = scanner.nextDouble();
        scanner.nextLine(); // clear buffer
        return num;
}
    public static void closeScanner() {
        scanner.close();
    }
}