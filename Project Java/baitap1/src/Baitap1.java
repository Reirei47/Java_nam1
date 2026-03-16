import java.util.Scanner;
public class Baitap1 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so nguyen X1");
        int x1 = sc.nextInt();
        System.out.println("Nhap so nguyen X2");
        int x2 = sc.nextInt();
        System.out.println("Tong so nguyen la " + (x1+x2) );
        System.out.println("Hieu so nguyen la " + (x1-x2) );
        System.out.println("Tich so nguyen la " + (x1*x2) );
        System.out.println("Thuong so nguyen la " + (x1/x2) );
        sc.close();
    }
}
