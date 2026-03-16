import java.util.Scanner;
public class Baitap8{
    public static void NPT(int[] a,int N,Scanner sc)
    {
        for(int i = 0;i<N;i++)
        {
            a[i] = sc.nextInt();
        }
    }
    public static void TongPTA(int[] a,int N)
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
    public static void TongPTAC(int[] a,int N)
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
    public static void TongPTAL(int[] a,int N)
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

    public static boolean SNT(int N)
    {
        for(int i = 2;i<=N/2;i++)
        {
            if(N%i==0)
                return false;
        }
        return true;
    }
    public static void TongPTANT(int[] a,int N)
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
    public static void NPTM (int[] a,int N,Scanner sc)
    {
        System.out.print("Nhap mot phan tu moi vao mang: ");
        a[N] = sc.nextInt();
    }
    public static void xoaPTK(int[] a,int N,int k)
    {
        for(int i = k;i<N;i++)
        {
            a[i] = a[i+1];
        }
    }
    public static void TKX (int[] a, int N, int x)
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
    public static void main(String[] args) throws Exception
    {
        int[] a = new int[10000];
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so tu nhien N ");
        int N = sc.nextInt();
        NPT(a, N, sc);
        //Cac phan tu cua mang A va tong cua chung
        TongPTA(a, N);
        //Cac phan tu chan cua mang A va tong cua chung
        TongPTAC(a, N);
        //Cac phan tu le cua mang A va tong cua chung
        TongPTAL(a, N);
        //Cac phan tu NT cua mang A va tong cua chung
        TongPTANT(a, N);
        //Nhap mot phan tu moi vao mang
        NPTM(a, N, sc);
        //Xoa PT thu k
        System.out.print("Nhap phan tu thu k can xoa ");
        int k = sc.nextInt();
        xoaPTK(a, N, k);
        //Nhap 1 so x, kiem tra so X co trong mang a hay khong, neu co thi tra ve vi tri so x trong mang a
         System.out.print("Mang hien tai: ");
        for(int i = 0;i<N;i++)
        {
            System.out.print(a[i] + " ");
        }
        System.out.print("Nhap so X can kiem tra: ");
        int x = sc.nextInt();
        TKX(a, N, x);
    }
}