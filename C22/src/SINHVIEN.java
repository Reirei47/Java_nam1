import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.util.Scanner;

class SINHVIEN {
    Scanner sc = new Scanner(System.in);
    private String Ma;
    private String Ho;
    private String Ten;
    private String Ngaysinh;
    private String GT;
    private String MaKhoa;
    private String MaLop;
    private String MaNganh;

    public SINHVIEN() {
    }
    public SINHVIEN(String ma, String ho, String ten, String ngaysinh, String gT, String maKhoa, String maLop,
            String maNganh) {
        Ma = ma;
        Ho = ho;
        Ten = ten;
        Ngaysinh = ngaysinh;
        GT = gT;
        MaKhoa = maKhoa;
        MaLop = maLop;
        MaNganh = maNganh;
    }

    public void nhap() {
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

    public void xuat() {
        System.out.println("Ma So SV: " + Ma + " Ho va Ten: " + Ho + " " + Ten + " Ngay sinh: " + Ngaysinh
                + " Gioi tinh: " + GT + " Ma khoa: " + MaKhoa +
                " Ma lop: " + MaLop + " Ma Nganh: " + MaNganh);
    }

    public void setMA(String x) {
        Ma = x;
    }

    public void setHO(String x) {
        Ho = x;
    }

    public void setTEN(String x) {
        Ten = x;
    }

    public void setNGAYSINH(String x) {
        Ngaysinh = x;
    }

    public void setGT(String x) {
        GT = x;
    }

    public void setMAKHOA(String x) {
        MaKhoa = x;
    }

    public void setLOP(String x) {
        MaLop = x;
    }

    public void setNGANH(String x) {
        MaNganh = x;
    }

    public String getMA() {
        return Ma;
    }

    public String getHO() {
        return Ho;
    }

    public String getTEN() {
        return Ten;
    }

    public String getNGAYSINH() {
        return Ngaysinh;
    }

    public String getGT() {
        return GT;
    }

    public String getMAKHOA() {
        return MaKhoa;
    }

    public String getLOP() {
        return MaLop;
    }

    public String getNGANH() {
        return MaNganh;
    }

    public int getAGE() {
        DateTimeFormatter fm = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // ep kieu NgaySinh theo Formatter dd/MM/yyyy
        LocalDate ngaySinh = LocalDate.parse(Ngaysinh, fm);

        // lay ngay hien tai
        LocalDate today = LocalDate.now();

        // lenh tinh khoang cach theo lich cua hai mot thoi gian, va chi lay nam
        int tuoi = Period.between(ngaySinh, today).getYears();
        return tuoi;
    }
}
