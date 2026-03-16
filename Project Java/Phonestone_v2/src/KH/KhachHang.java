package KH;

import java.util.*;

class Keyboard {
    public static final Scanner scanner = new Scanner(System.in);

    public static void closeScanner() {
        scanner.close();
    }
}

class KhachHang {
    private String makh;
    private String ho;
    private String ten;
    private String diachi;
    private String sdt;

    public KhachHang() {
    }

    public KhachHang(String makh, String ho, String ten, String diachi, String sdt) {
        this.makh = makh;
        this.ho = ho;
        this.ten = ten;
        this.diachi = diachi;
        this.sdt = sdt;
    }

    public KhachHang(KhachHang kh1) {
        this.makh = kh1.makh;
        this.ho = kh1.ho;
        this.ten = kh1.ten;
        this.diachi = kh1.diachi;
        this.sdt = kh1.sdt;
    }

    public void nhap() {
        System.out.print("Nhap MAKH: ");
        makh = Keyboard.scanner.nextLine();
        System.out.print("Nhap ho: ");
        ho = Keyboard.scanner.nextLine();
        System.out.print("Nhap ten: ");
        ten = Keyboard.scanner.nextLine();
        System.out.print("Nhap dia chi: ");
        diachi = Keyboard.scanner.nextLine();
        System.out.print("Nhap so dien thoai: ");
        sdt = Keyboard.scanner.nextLine();
    }

    public void xuat() {
        System.out.printf("%-10s %-10s %-10s %-30s %-15s\n", makh, ho, ten, diachi, sdt);
    }

    public String getMaKH() {
        return makh;
    }

    public void setMaKH(String makh) {
        this.makh = makh;
    }

    public String getHo() {
        return ho;
    }

    public void setHo(String ho) {
        this.ho = ho;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getDiaChi() {
        return diachi;
    }

    public void setDiaChi(String diachi) {
        this.diachi = diachi;
    }

    public String getSDT() {
        return sdt;
    }

    public void setSDT(String sdt) {
        this.sdt = sdt;
    }

    @Override
    public String toString() {
        return makh + "," + ho + "," + ten + "," + diachi + "," + sdt;
    }
    
}
