import java.util.Scanner;
import java.util.Arrays;
class MangKiTu
{
    Scanner sc = new Scanner(System.in);
    private String s;
    private char[] a ;
    public MangKiTu()
    {

    }
    public MangKiTu(String x)
    {
        s = x;
    }
    public MangKiTu(MangKiTu a)
    {
        s = a.s;
    }
    public void nhap()
    {
        s = sc.nextLine();
        a = s.toCharArray();
    }
    public void xuat()
    {
        System.out.println("Do dai cua chuoi ki tu vua nhap la " + a.length);
        //Xoa bo khoang trang thua
        System.out.println("Xoa bo khoang trang thua:");
        XBKT();
        //Dem so tu va xuat so tu nam tren 1 dong
        System.out.println("Dem so tu va cho ket qua tren dong:");
        demST();
        //nhập số tự nhiên k, xuất k ký tự bên trái của s, k kí tự bên phải của s
        System.out.print("Nhap k ki tu: ");
        int k = sc.nextInt();
        KTTP(k);
        //nhập số tự nhiên k, n, xuất n kí tự của s kể từ vị trí k
        System.out.print("Nhap ki tu k va n lan luot la: ");
        k = sc.nextInt(); int n = sc.nextInt();
        KTNK(k, n);
    }
    public void XBKT()
    {

        int j = 0;                      // vị trí ghi vào mảng b
        boolean inSpace = false;

        for (int i = 0; i < a.length; i++) 
        {
            if (a[i] == ' ')
            {
                if (!inSpace && j > 0)
                {
                    a[j++] = ' ';  // ghi 1 space
                }
                inSpace = true;
            } 
            else 
            {
                a[j++] = a[i];     // ghi ký tự thường
                inSpace = false;
            }
        }

        // nếu cuối cùng vẫn còn space thì bỏ
        if (j > 0 && a[j - 1] == ' ') 
        {
            j--;
        }
        a = Arrays.copyOf(a, j);

        // in kết quả
        System.out.println(new String(a));
    }
    public void demST()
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
    public void KTTP(int k)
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
    public void KTNK(int k,int n)
    {
        int dem = 0;
        while(dem!= n)
        {
            System.out.print(a[k++]);
            dem++;
        }
        System.out.print("\n");
    }
}
public class TestMangKiTu
{
    public static void main(String[] args)
    {
        MangKiTu b1 = new MangKiTu(); b1.nhap();b1.xuat();
        // Bai8 b2 = new Bai8("Xin chao   cac ban"); b2.xuat();
        //Bai8 b3 = new Bai8(b2); b3.xuat();
    }
}