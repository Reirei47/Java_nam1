package ChiTietPhieuNhapHang;
import SP.DSDIENTHOAI;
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
    public void nhap(DSDIENTHOAI dsdt) {
        do {
            System.out.print("Nhap ma san pham: ");
            maSP = Keyboard.scanner.nextLine();
            if (dsdt.timKiemDienThoaiTheoMa(maSP) == -1) {
                System.out.println(" Ma dien thoai khong ton tai. Nhap lai!");
            }
        } while (dsdt.timKiemDienThoaiTheoMa(maSP) == -1);
        System.out.print("Nhap so luong: ");
        soLuong= Keyboard.scanner.nextInt();
        dsdt.capNhapSL(maSP,soLuong);
        System.out.print("Nhap don gia:");
        donGia=Keyboard.nextDoubleSafe();
        ThanhTien = soLuong * donGia;
    }
    public void xuat() {
        System.out.printf("%-20s %-20s %-12d %-30f %-30f\n", maPNH, maSP, soLuong, donGia, ThanhTien);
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
}

