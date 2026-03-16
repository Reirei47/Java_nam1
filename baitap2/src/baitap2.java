import java.util.Scanner;
public class baitap2 {
    public static void main(String[] args) throws Exception {
    Scanner sc = new Scanner(System.in);
    System.out.print("Nhap chieu dai ");
    int dai = sc.nextInt();
    System.out.print("Nhap chieu rong ");
    int rong = sc.nextInt();
    System.out.println("Dien tich " + (dai*rong) );
    System.out.println("Chu vi " + ((dai+rong)*2) );    
    sc.close();
    }
}
