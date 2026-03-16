import java.util.Scanner;
public class bai5 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so X can kiem tra ");
        int x = sc.nextInt();
        if(x < 0)
        {
            System.out.print("X la so am ");
        }
        else
            if(x == 0)
                System.out.print("X la so 0");
            else
                System.out.print("X la so duong");
    }
}
