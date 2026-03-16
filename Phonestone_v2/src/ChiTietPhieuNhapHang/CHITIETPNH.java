package ChiTietPhieuNhapHang;
import input.Keyboard;
public class CHITIETPNH {
    private String maPNH;
    private String maSP;
    private int soLuong;
    private double donGia;
    private double ThanhTien;
//
    public CHITIETPNH() {
        maPNH=null;
        maSP=null;
        soLuong=0;
        donGia=0.0;
        ThanhTien = soLuong*donGia;
    }
    public CHITIETPNH(String maPNH, String maSP, int soluong, double dongia, double ThanhTien) {
        this.maPNH = maPNH;
        this.maSP = maSP;
        this.soLuong = soluong;
        this.donGia = dongia;
        this.ThanhTien = ThanhTien;
    }
    public CHITIETPNH(CHITIETPNH a)
    {
        maPNH = a.maPNH;
        maSP = a.maSP;
        soLuong = a.soLuong;
        donGia = a.donGia;
        ThanhTien =a.ThanhTien;
    }
    //
    public void nhap() {
        System.out.print("nhap ma phieu nhap hang");
        maPNH = Keyboard.scanner.nextLine();
        System.out.print("Nhap ma san pham: ");
        maSP = Keyboard.scanner.nextLine();
        System.out.print("Nhap so luong: ");
        soLuong= Keyboard.scanner.nextInt();
        System.out.print("Nhap don gia:");
        donGia=Keyboard.nextDoubleSafe();
        ThanhTien = soLuong * donGia;
    }
    public void xuat() {
        System.out.printf("%-20s %-20s %-12d %-30.0f %-30.0f\n", maPNH, maSP, soLuong, donGia, ThanhTien);
    }
    //
    public String getMaPNH() {
        return maPNH;
    }
    public void setMaPNH(String maPNH) {
        this.maPNH=maPNH;
    }
    public String getMaSP() {
        return maSP;
    }
    public void setMaSP(String maSP) {
        this.maSP=maSP;
    }
    public int getSoLuong() {
        return soLuong;
    }
    public void setSoLuong(int soLuong) {
        this.soLuong=soLuong;
    }
    public double getDonGia() {
        return donGia;
    }
    public void setDonGia(double donGia) {
        this.donGia=donGia;
    }
    public double getThanhTien() {
        return ThanhTien;
    }
    public void setThanhTien(double thanhTien) {
        ThanhTien = thanhTien;
    }
    @Override
    public String toString() {
        return maPNH + "," + maSP + "," + soLuong + "," + String.format("%.0f", donGia)
                + "," + String.format("%.0f", ThanhTien);
    }
    
}

