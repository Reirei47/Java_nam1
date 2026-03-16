import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;
class SINHVIEN
{
    Scanner sc = new Scanner(System.in);
    private String Ma;
    private String Ho;
    private String Ten;
    private String Ngaysinh;
    private String GT;
    private String MaKhoa;
    private String MaLop;
    private String MaNganh;
    public void nhap()
    {
        System.out.print("Nhap Ma Sinh Vien: ");
        Ma = sc.nextLine();
        System.out.print("Nhap Ho: ");
        Ho = sc.nextLine();
        System.out.print("Nhap Ten: ");
        Ten = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        Ngaysinh = sc.nextLine();
        System.out.print("Nhap GT ");
        GT = sc.nextLine();
        System.out.print("Nhap Ma khoa ");
        MaKhoa = sc.nextLine();
        System.out.print("Nhap Ma lop: ");
        MaLop = sc.nextLine();
        System.out.print("Nhap Ma nganh: ");
        MaNganh = sc.nextLine();        
    }
    public void xuat()
    {
        System.out.println("Ma So SV: " + Ma + " Ho va Ten: " + Ho + Ten + " Ngay sinh: " + Ngaysinh + " Gioi tinh: " + GT+ " Ma khoa: " + MaKhoa +
                            " Ma lop: " + MaLop + " Ma Nganh: " + MaNganh);      
    }
    public void setMA(String x)
    {
        Ma = x;
    }
    public void setHO(String x)
    {
        Ho = x;
    }
    public void setTEN(String x)
    {
        Ten = x;
    }
    public void setNGAYSINH(String x)
    {
        Ngaysinh = x;
    }
    public void setGT(String x)
    {
        GT = x;
    }
    public void setMAKHOA(String x)
    {
        MaKhoa = x;
    }
    public void setLOP(String x)
    {
        MaLop = x;
    }
        public void setNGANH(String x)
    {
        MaNganh = x;
    }
    public String getMA()
    {
        return Ma;
    }
    public String getHO()
    {
        return Ho;
    }
    public String getTEN()
    {
        return Ten;
    }
    public String getNGAYSINH()
    {
        return Ngaysinh;
    }
    public String getGT()
    {
        return GT;
    }
    public String getMAKHOA()
    {
        return MaKhoa;
    }
    public String getLOP()
    {
        return MaLop;
    }
        public String getNGANH()
    {
        return MaNganh;
    }
    public int getAGE()
    {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // Parse sang LocalDate
        LocalDate ngaySinh = LocalDate.parse(Ngaysinh, formatter);

        // Lấy ngày hiện tại
        LocalDate today = LocalDate.now();

        // Tính tuổi chính xác
        int tuoi = Period.between(ngaySinh, today).getYears();
        return tuoi;
    }
}
class DSSV
{
    Scanner sc = new Scanner(System.in);
    List<SINHVIEN> ds = new ArrayList<>();
    int N;
    public DSSV()
    {

    }
    public DSSV(List<SINHVIEN> y,int x)
    {
        N = x;
        ds = y;
    }
    public void nhapN()
    {
        N = sc.nextInt();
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
        for(int i = 0;i<N;i++)
        {
            SINHVIEN a = new SINHVIEN();
            a.nhap();
            ds.add(a);
        }
    }
    public void themSV()
    {
        SINHVIEN a = new SINHVIEN();
            a.nhap();
            ds.add(a);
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
    public void findHO()
    {
        boolean found = false;
        String Ho = sc.nextLine();
        for(SINHVIEN sv: ds)
        {
            if(sv.getHO().contains(Ho))
            {
                sv.xuat();
                found = true;
            }
        }
        if(found == false)
            System.out.print("Khong tim thay ket qua");
    }
    public void findTEN()
    {
        boolean found = false;
        String Ten = sc.nextLine();
        for(SINHVIEN sv: ds)
        {
            if(sv.getTEN().equals(Ten))
            {
                sv.xuat();
                found = true;
            }
        }
        if(found == false)
            System.out.print("Khong tim thay ket qua");
    }
    public void xoaSV()
    {
        String a = sc.nextLine();
        for(int i = 0;i<ds.size();i++)
        {
            if(ds.get(i).getMA().equals(a))
            {
                ds.remove(i);
                System.out.println("Da xoa sinh vien co ma: " + a);
                return;
            }
        }
        System.out.println("Khong tim thay sinh vien co ma: " + a );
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
                nhoHon20++;
            if(sv.getAGE()>22)
            {
                lonHon22++;
            }
            else
                tu20den22++;
        }
        System.out.println("Nhom duoi 20:" + nhoHon20);
        System.out.println("Nhom tu 20 den 22:" + tu20den22);
        System.out.println("Nhom tren 22:" + lonHon22);
    }
    public void thongkeAGE()
    {

    }
}
class QUANLISV
{
    Scanner sc = new Scanner(System.in);
    boolean turn = true;
    public void start()
    {
        DSSV a = new DSSV();
        a.nhapN();
        a.nhapSV_N();
        while(turn == true)
        {
            System.out.println("\n==========================MENU:=======================");
            System.out.println("1: Xuat tat ca danh sach sinh vien hien co ");
            System.out.println("2: Them sinh vien ");
            System.out.println("3: Tim kiem sinh vien theo ma ");
            System.out.println("4: Tim kiem sinh vien theo ho  ");
            System.out.println("5: Tim kiem sinh vien theo ten ");
            System.out.println("6: Xoa sinh vien theo ma ");
            System.out.println("7: Thong ke tong hop");
            int choose = sc.nextInt();
            sc.nextLine();
            switch (choose) {
                case 1:
                    System.out.println("Danh sach SV hien tai:");
                    a.xuatSV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("Them chi tiet sinh vien: ");
                    a.themSV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 3: 
                    System.out.println("Nhap ma sv can tim: ");
                    a.findSV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 4:
                    System.out.println("Nhap ho sv can tim: ");
                    System.out.println("Ket qua la: ");
                    a.findHO();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 5:
                    System.out.println("Nhap ten sv can tim: ");
                    System.out.println("Ket qua la: ");
                    a.findTEN();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 6:
                    System.out.println("Nhap ma sv can xoa: ");
                    a.xoaSV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 7:
                    System.out.println("1: Thong ke theo gioi tinh: ");
                    System.out.println("2: Thong ke theo do tuoi: ");
                    int choose2 = sc.nextInt();
                    sc.nextLine();
                    switch (choose2) {
                        case 1:
                            a.thongkeGT();
                            sc.nextLine();
                            System.out.println("An enter de tiep tuc");
                            break;
                        case 2:
                            a.thongkeDOTUOI();
                            sc.nextLine();
                            System.out.println("An enter de tiep tuc");
                            break;
                        default:
                            sc.nextLine();
                            System.out.println("An enter de tiep tuc");
                            break;
                    }
                default:
                    System.out.println("An enter de tiep tuc");
                    break;
            }
        }
    }
}
public class TestQLSV
{
    public static void main(String[] args) {
        QUANLISV a = new QUANLISV();
        a.start();
    }
}