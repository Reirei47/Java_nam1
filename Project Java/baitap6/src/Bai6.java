import java.util.Scanner;
public class Bai6
 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap X can kiem tra ");
    // bay gio minh se lam kieu nay luon
        int x = sc.nextInt();
        while(x <= 1)
        {
            x = sc.nextInt();
        }       

        //boolean SNT = true;
        for(int i = 2;i<= x /2;i++)
        {
            if(x%i == 0)
            {
                sc.close();
                System.out.print("X khong phai la so nguyen to");
                return;
            }
        }
        System.out.print("X la so nguyen to");
        sc.close();
    }
}
