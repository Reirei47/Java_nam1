package SP;

import CTSP.CTSP;
import input.Keyboard;

public class DIENTHOAI {
    private String maDT;
    private String tenDT;
    private int soLuong;
    private double donGia;
    private String donViTinh;
    private CTSP ctsp = new CTSP();

    public DIENTHOAI() {
        this.maDT = "";
        this.tenDT = "";
        this.soLuong = 0;
        this.donGia = 0;
        this.donViTinh = "";
        this.ctsp = new CTSP();
    }

    public DIENTHOAI(String maDT, String tenDT, int soLuong, double donGia, String donViTinh,CTSP ctsp) {
        this.maDT = maDT;
        this.tenDT = tenDT;
        this.soLuong = soLuong;
        this.donGia = donGia;
        this.donViTinh = donViTinh;
        this.ctsp = ctsp;
    }

    public DIENTHOAI(DIENTHOAI dt) {
        this.maDT = dt.maDT;
        this.tenDT = dt.tenDT;
        this.soLuong = dt.soLuong;
        this.donGia = dt.donGia;
        this.donViTinh = dt.donViTinh;
        this.ctsp = dt.ctsp;
    }

    public void nhapDienThoai() {
        System.out.print("Nhap ma dien thoai: ");
        maDT = Keyboard.scanner.nextLine();
        System.out.print("Nhap ten dien thoai: ");
        tenDT = Keyboard.scanner.nextLine();
        System.out.print("Nhap so luong: ");
        soLuong = Keyboard.nextIntSafe();
        System.out.print("Nhap don gia dien thoai: ");
        donGia = Keyboard.nextDoubleSafe();
        System.out.print("Nhap don vi tinh: ");
        donViTinh = Keyboard.scanner.nextLine();
        System.out.println("Nhap chi tiet san pham: ");
        ctsp.nhap(maDT);

    }

    public void xuatDienThoai() {
        System.out.printf("%-15s %-15s %-15s %-20.0f %-15s", maDT, tenDT, soLuong, donGia, donViTinh);

    }

    public String getMaDT() {
        return maDT;
    }

    public void setMaDT(String maDT) {
        this.maDT = maDT;
    }

    public String getTenDT() {
        return tenDT;
    }

    public void setTenDT(String tenDT) {
        this.tenDT = tenDT;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }

    public CTSP getCtsp() {
        return ctsp;
    }

    public void setCtsp(CTSP ctsp) {
        this.ctsp = ctsp;
    }

    @Override
    public String toString() {
        return maDT + "," + tenDT + "," + soLuong + "," + String.format("%.0f", donGia)
                + "," + donViTinh;
    }

}