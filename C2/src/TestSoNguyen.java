import java.util.Scanner;
class SoNguyen
{
    Scanner sc = new Scanner(System.in);
    private int N;
    public SoNguyen()
    {
        N = 0;
    }
    public SoNguyen(int x)
    {
        N = x;
    }
    public SoNguyen(SoNguyen a)
    {
        N = a.N;
    }
    public void nhap()
    {
        System.out.println("Nhap so N ban muon nhap ");
        N = sc.nextInt();
    }
    public void xuat()
    {
        System.out.print("Ket qua cau a: " + TTSTN() + "\n" );
        System.out.print("Ket qua cau b: " + TTSC() + "\n");
        System.out.print("Ket qua cau c: " + TTSL() +"\n");
        System.out.print("Ket qua cua cau d: " + TSNT() + "\n");
        System.out.println("Ket qua cua cau e:");
        XNT();
    }
    public int TTSTN()
    {
        int Tong = 0;
        for(int i = 1;i<=N;i++)
        {
            Tong += i;
        }
        return Tong;
    }
    public int TTSC()
    {
        int Tong = 0;
        for(int i = 2;i<=N;i+=2)
        {
            Tong += i;
        }
        return Tong;
    }
    public int TTSL()
    {
        int Tong = 0;
        for(int i = 1;i<=N;i+=2)
        {
            Tong += i;
        }
        return Tong;
    }
    public boolean SNT(int N)
    {
        for(int i = 2;i<=N/2;i++)
        {
            if(N%i==0)
                return false;
        }
        return true;
    }
    public int TSNT()
    {
        int Tong = 0;
        for(int i = 2;i<=N;i++)
        {
            if(SNT(i))
            {
                Tong+=i;
            }
        }
        return Tong;
    }
    public void XNT ()
    {
        int S = 2;
        int dem = 0;
        boolean DK = false;
        while(!DK)
        {
            if(SNT(S))
            {
                System.out.print(S +" ");
                ++dem;
            }
            S++;
            if(dem == N)
                break;
        }
    }
}
public class TestSoNguyen
{
    public static void main(String[] args)
    {
        SoNguyen b1 = new SoNguyen();   b1.nhap(); b1.xuat();
        // Bai6 b2 = new Bai6(5); b2.xuat();
        // Bai6 b3 = new Bai6(b2); b3.xuat();
    }
}