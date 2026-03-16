package PhieuNhapHang;

import input.Keyboard;

public class PNH {
    private String maPNH;
    private String maNV;
    private String maNCC;
    private String ngay;
    private double tongtien;

    public PNH() {
        maPNH = null;
        maNV = null;
        maNCC = null;
        ngay = null;
        tongtien = 0;
    }

    public PNH(String maPNH, String maNV, String maNCC, String ngay, Double tongtien) {
        this.maPNH = maPNH;
        this.maNV = maNV;
        this.maNCC = maNCC;
        this.ngay = ngay;
        this.tongtien = tongtien;
    }

    public PNH(PNH ph2) {
        maPNH = ph2.maPNH;
        maNV = ph2.maNV;
        maNCC = ph2.maNCC;
        ngay = ph2.ngay;
        tongtien = ph2.tongtien;

    }

    public void nhap() {
        System.out.print("Nhap ma phieu nhap hang: ");
        maPNH = Keyboard.scanner.nextLine();
        System.out.print("Nhap ma nhan vien: ");
        maNV = Keyboard.scanner.nextLine();
        System.out.print("Nhap ma nha cung cap: ");
        maNCC = Keyboard.scanner.nextLine();
        System.out.print("Nhap ngay: ");
        ngay = Keyboard.scanner.nextLine();
    }

    public void xuat() {
        System.out.printf("%-20s %-20s %-20s %-20s %-25.0f\n", maPNH, maNV, maNCC, ngay, tongtien);
    }

    public String getMaPNH() {
        return maPNH;
    }

    public void setMaPNH(String maPNH) {
        this.maPNH = maPNH;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getMaNCC() {
        return maNCC;
    }

    public void setMaNCC(String maNCC) {
        this.maNCC = maNCC;
    }

    public String getNgay() {
        return ngay;
    }

    public void setNgay(String ngay) {
        this.ngay = ngay;
    }

    public double getTongtien() {
        return tongtien;
    }

    public void setTongtien(Double tongtien) {
        this.tongtien = tongtien;
    }

    @Override
    public String toString() {
        return maPNH + "," + maNV + "," + maNCC + "," + ngay + ","
                + String.format("%.0f", tongtien);
    }

}
