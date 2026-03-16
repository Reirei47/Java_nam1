import java.util.Arrays;
import java.util.Scanner;
class Mang
{
    Scanner sc = new Scanner(System.in);
    private int N = 0;
    private int[] a;
    public void nhap()
    {
        if(N==0)
        {
            System.out.print("Nhap N: ");
            N = sc.nextInt();
        }
        a = new int[N]; 
    }
    public void nhap2()
    {
        a = new int[N]; 
    }
    public void nhapMA()
    {
        System.out.println("Nhap Mang A: ");
        for(int i = 0;i<N;i++)
        {
            a[i] = sc.nextInt();
        }
    }
    public Mang(int x)
    {
        N = x;
    }
    public Mang()
    {
        N = 0;
    }
    public Mang(Mang a)
    {
        N = a.N;
    }
    public void xuat()
    {
        TongPTA();
        //Cac phan tu chan cua mang A va tong cua chung
        TongPTAC();
        //Cac phan tu le cua mang A va tong cua chung
        TongPTAL();
        //Cac phan tu NT cua mang A va tong cua chung
        TongPTANT();
        //Nhap mot phan tu moi vao mang
        NhapPTM();
        //Xoa PT thu k
        System.out.print("Nhap phan tu thu k can xoa ");
        int k = sc.nextInt();
        XoaPTK(k);
        for(int i = 0;i<N;i++)
            System.out.print(a[i] + " ");        
        System.out.print("Nhap so X can kiem tra: ");
        int x = sc.nextInt();
        TimKX(x);

    }
    public void TongPTA()
    {
        int Tong = 0;
        System.out.println("Cac phan tu A: ");
        for(int i = 0;i<N;i++)
        {
            System.out.print(a[i] + " ");
            Tong += a[i];
        }
        System.out.println("Tong: " + Tong);
    }
    public void TongPTAC()
    {
        System.out.println("Cac phan tu chan A:");
        int Tong = 0;
        for(int i = 0;i<N;i++)
        {
            if(a[i] % 2 == 0)
            {
                System.out.print(a[i] + " ");
                Tong += a[i];
            }
        }
        System.out.println("Tong: " + Tong);
    }
    public void TongPTAL()
    {
        System.out.println("Cac phan tu le A:");
        int Tong = 0;
        for(int i = 0;i<N;i++)
        {
            if(a[i] % 2 == 1)
            {
                System.out.print(a[i] + " ");
                Tong += a[i];
            }
        }
        System.out.println("Tong: " + Tong);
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
    public void TongPTANT()
    {
        System.out.println("Cac phan tu NT cua A: ");
        int Tong = 0;
        for(int i = 0;i<N;i++)
        {
            if(SNT(a[i]))
            {
                System.out.print(a[i] + " ");
                Tong += a[i];
            }
        }
        System.out.println("Tong: " + Tong);
    }
    public void NhapPTM ()
    {
        System.out.print("Nhap mot phan tu moi vao mang: ");
        a = Arrays.copyOf(a, N+1);

        a[N] = sc.nextInt();
    }
    public void XoaPTK(int k)
    {
        for(int i = k;i<N;i++)
        {
            a[i] = a[i+1];
        }
        a = Arrays.copyOf(a, N);
    }
    public void TimKX (int x)
    {
        boolean Flag = false;
        int i;
        for(i = 0;i<N;i++)
        {
            if(a[i] == x)
            {
                System.out.println("Da tim thay X trong mang a, bao gom cac vi tri: ");
                System.out.print(i + " ");
                i++;
                Flag = true;
                break;
            }
        }
        while(i<N && Flag)
        {
            if(a[i] == x)
            {
                System.out.print(i + " ");   
            }
            i++;
        }
        if(!Flag)
        {
        System.out.println("Khong tim thay ");
        return;
        }
    }
}
public class TestMang
{
    public static void main(String[] args)
    {
        Mang b1 = new Mang(); b1.nhap(); b1.nhapMA(); b1.xuat();
        // Bai7 b2 = new Bai7(6);b2.nhapMA(); b2.xuat();
        // Bai7 b3 = new Bai7(b2); b3.nhapMA(); b2.xuat();
    }
}