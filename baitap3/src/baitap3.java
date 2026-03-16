import java.util.Scanner;
public class baitap3 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ban kinh hinh tron ");
        float R = sc.nextFloat();
        System.out.println("Dien tich hinh tron " + (R * R * Math.PI));
        System.out.println("Chu vi hinh tron " + (2*R*Math.PI));
        sc.close();
    }
}
