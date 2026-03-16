package Hang;

import input.Keyboard;
public class HangSanXuat {
    private String maHang;
    private String tenHang;
    private String diaChi;
    private int namThanhLap;

    public HangSanXuat(){}

    public HangSanXuat(String maHang, String tenHang, String diaChi, int namThanhLap) {
        this.maHang = maHang;
        this.tenHang = tenHang;
        this.diaChi = diaChi;
        this.namThanhLap = namThanhLap;
    }

    public HangSanXuat(HangSanXuat hsx1){
        maHang=hsx1.maHang;
        tenHang=hsx1.tenHang;
        diaChi=hsx1.diaChi;
        namThanhLap=hsx1.namThanhLap;
    }

    public void nhap(){
        System.out.print("Nhap ma hang: ");
        maHang = Keyboard.scanner.nextLine();
        System.out.print("Nhap ten hang: ");
        tenHang = Keyboard.scanner.nextLine();
        System.out.print("Nhap dia chi cua hang: ");
        diaChi = Keyboard.scanner.nextLine();
        System.out.print("Nhap nam thanh lap: ");
        namThanhLap = Keyboard.scanner.nextInt();
    }

    public void xuat(){
        System.out.printf("%-10s %-15s %-20s %-10s\n",
                this.maHang, this.tenHang, this.diaChi, this.namThanhLap);
    }

    public String getMaHang() {
        return maHang;
    }

    public void setMaHang(String maHang) {
        this.maHang = maHang;
    }

    public String getTenHang() {
        return tenHang;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public int getNamThanhLap() {
        return namThanhLap;
    }

    public void setNamThanhLap(int namThanhLap) {
        this.namThanhLap = namThanhLap;
    }

    @Override
    public String toString() {
        return maHang + "," + tenHang + "," + diaChi + ","
                + namThanhLap;
    }
    
}
