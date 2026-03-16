import java.util.Scanner;
public class baitap4 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap X ");
        int x = sc.nextInt();
        if(x%2 == 0)
        {    
            System.out.print("X la so chan");
            sc.close();
            return;
        }
        System.out.print("X la so le");
        sc.close();
    }
}
