import java.util.Arrays;
import java.util.Scanner;
class DSSV
{
    Scanner sc = new Scanner(System.in);
    SINHVIEN[] ds = new SINHVIEN[0]; 
    int N;
    public DSSV()
    {
        
    }
    public DSSV(SINHVIEN[] y,int x)
    {
        N = x;
        ds = y;
    }
    public void nhapN()
    {
        System.out.print("Nhap so luong sinh vien: ");
        N = sc.nextInt();
        sc.nextLine();
    }
    public void xuatSV()
    {
        for(SINHVIEN sv : ds)
        {
            sv.xuat();
        }
    }
    public void nhapSV_N()
    {
        ds = new SINHVIEN[N];
        for(int i = 0;i<N;i++)
        {
            ds[i] = new SINHVIEN();
            ds[i].nhap();
        }
    }
    public void themSV()
    {
        ds = Arrays.copyOf(ds,++N);
        ds[N-1] = new SINHVIEN();
        ds[N-1].nhap();
    }
    public void findSV()
    {
        String a = sc.nextLine();
        for(SINHVIEN sv : ds)
        {
            if(sv.getMA().equals(a))
            {
                System.out.println("Tim thay SV");
                sv.xuat();
                return;
            }
        }
        System.out.println("Khong tim thay");
    }
    public DSSV findHO()
    {
        boolean found = false;
        DSSV b = new DSSV();
        String Ho = sc.nextLine();
        for(SINHVIEN sv: ds)
        {
            if(sv.getHO().equals(Ho))
            {
                b.ds = Arrays.copyOf(b.ds, ++N);
                b.ds[N - 1] = new SINHVIEN();
                b.ds[N - 1] = sv;
                found = true;
            }
        }
        if(found == false)
            System.out.print("Khong tim thay ket qua");
        return b;
    }
    public DSSV findTEN()
    {

        boolean found = false;
        DSSV b = new DSSV();
        String Ten = sc.nextLine();
        for(SINHVIEN sv: ds)
        {
            if(sv.getTEN().equals(Ten))
            {
                b.ds = Arrays.copyOf(b.ds, ++N);
                b.ds[N - 1] = new SINHVIEN();
                b.ds[N - 1] = sv;
                found = true;
            }
        }
        if(found == false)
            System.out.print("Khong tim thay ket qua");
        return b;
    }
    public void xoaSV()
    {
        boolean found = false;
        String a = sc.nextLine();
        for(int i = 0;i<N;i++)
        {
            if(ds[i].getMA().equals(a))
            {
                found = true;
                for(int j = i;j<N-1;j++)
                {
                    ds[j] = ds[j+1];
                }
            }
            if(found == true)
            {
                ds = Arrays.copyOf(ds,--N);
                System.out.println("Da xoa sinh vien co ma: " + a);
                return;

            }
        }
            
    }
    public void thongkeGT()
    {
        int nam = 0; int nu = 0;
        for(SINHVIEN sv : ds)
        {
            if(sv.getGT().equals("NAM"))
            {
                nam++;
            }
            else
                nu++;
        }
        System.out.println("So SV Nam: " + nam);
        System.out.println("So SV Nu: " + nu);
    }
    public void thongkeDOTUOI()
    {
        int nhoHon20 = 0, tu20den22 = 0, lonHon22 = 0;
        for(SINHVIEN sv : ds)
        {
            if(sv.getAGE() < 20)
            {
                nhoHon20++;
            }
            else
            {
            if(sv.getAGE()>22)
            {
                lonHon22++;
            }
            else
                tu20den22++;
            }
        }
        System.out.println("Nhom duoi 20:" + nhoHon20);
        System.out.println("Nhom tu 20 den 22:" + tu20den22);
        System.out.println("Nhom tren 22:" + lonHon22);
    }
}