import java.util.Scanner;
public class Bai7 
{
    public static int TTSTN(int N)
    {
        int Tong = 0;
        for(int i = 1;i<N;i++)
        {
            Tong += i;
        }
        return Tong;
    }
    public static int TTSC(int N)
    {
        int Tong = 0;
        for(int i = 2;i<N;i+=2)
        {
            Tong += i;
        }
        return Tong;
    }
    public static int TTSL(int N)
    {
        int Tong = 0;
        for(int i = 1;i<N;i+=2)
        {
            Tong += i;
        }
        return Tong;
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
    public static int TSNT(int N)
    {
        int Tong = 0;
        for(int i = 2;i<N;i++)
        {
            if(SNT(i))
            {
                Tong+=i;
            }
        }
        return Tong;
    }
    public static void XNT (int N)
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
    public static void main(String[] args) throws Exception
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap so N ban muon nhap");
        int N = sc.nextInt();
        System.out.print("Ket qua cau a: " + TTSTN(N) + "\n" );
        System.out.print("Ket qua cau b: " + TTSC(N) + "\n");
        System.out.print("Ket qua cau c: " + TTSL(N) +"\n");
        System.out.print("Ket qua cua cau d: " + TSNT(N) + "\n");
        System.out.println("Ket qua cua cau e:");
        XNT(N);
        sc.close();
    }
}
