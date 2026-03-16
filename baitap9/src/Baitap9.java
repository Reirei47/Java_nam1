import java.util.Arrays;
import java.util.Scanner;
public class Baitap9 {
    public static void XBKT(char[] a,int dodai, char[] b)
    {

        int j = 0;                      // vị trí ghi vào mảng b
        boolean inSpace = false;

        for (int i = 0; i < dodai; i++) 
        {
            if (a[i] == ' ')
            {
                if (!inSpace && j > 0)
                {   // chỉ thêm 1 khoảng trắng
                    b[j++] = ' ';
                }
                inSpace = true;
            } else 
            {
                b[j++] = a[i];
                inSpace = false;
            }
        }

        // bỏ khoảng trắng cuối cùng nếu có
        if (j > 0 && b[j - 1] == ' ')
        {
            j--;
        }
        b = Arrays.copyOf(b, j);

        // in kết quả
        System.out.println(new String(b));
    }
    public static void demST(char[] a)
    {
        int i = 0;
        int dem = 1;
        while(i < a.length)
        {
            if(a[i]==' ')
            {
                System.out.print("\n");
                dem++;
                i++;
            }
            else
            {
                System.out.print(a[i]);
                i++;
            }
        }
        System.out.print("\n" + "Vay so tu la: "+dem+"\n");
    }
    public static void KTTP(char[] a,int k)
    {
        int dem = 0;int i = 0;
        while(dem!=k)
        {
            System.out.print(a[i++]);
            dem++;
        }
        System.out.print("\n");
        i = a.length - 1;
        dem = 0;
        while(dem!=k)
        {
            System.out.print(a[i--]);
            dem++;
        }
        System.out.print("\n");
    }
    public static void KTNK(char[] a,int k,int n)
    {
        int dem = 0;
        while(dem!= n)
        {
            System.out.print(a[k++]);
            dem++;
        }
        System.out.print("\n");
    }
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap chuoi ki tu: ");
        String s = sc.nextLine();
        char[] a = s.toCharArray();
        int dodai = a.length;
        char[] b = new char[dodai];
        System.out.println("Do dai cua chuoi ki tu vua nhap la " + a.length);
        //Xoa bo khoang trang thua
        System.out.println("Xoa bo khoang trang thua:");
        XBKT(a,dodai,b);
        //Dem so tu va xuat so tu nam tren 1 dong
        System.out.println("Dem so tu va cho ket qua tren dong:");
        demST(b);
        //nhập số tự nhiên k, xuất k ký tự bên trái của s, k kí tự bên phải của s
        System.out.print("Nhap k ki tu: ");
        int k = sc.nextInt();
        KTTP(b, k);
        //nhập số tự nhiên k, n, xuất n kí tự của s kể từ vị trí k
        System.out.print("Nhap ki tu k va n lan luot la: ");
        k = sc.nextInt(); int n = sc.nextInt();
        KTNK(b, k, n);
        sc.close();
    }

}
