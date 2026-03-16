package CTHoaDon;
import SP.DSDIENTHOAI;
import input.Keyboard;
public class CTHD {
    private String maHD;
    private String maSP;
    private int Solg;
    private double DonGia;
    private double TTien;
    public CTHD(){
        maHD = null;
        maSP = null;
        Solg = 0;
        DonGia = 0;
        TTien = Solg * DonGia;
    }
    public CTHD(String maHD, String maSP, int solg, double donGia, double tTien) {
        this.maHD = maHD;
        this.maSP = maSP;
        Solg = solg;
        DonGia = donGia;
        TTien = tTien;
    } 
    public CTHD(CTHD b){
        maHD = b.maHD;
        maSP = b.maSP;
        Solg = b.Solg;
        DonGia = b.DonGia;
        TTien = b.TTien;
    }
    public void nhap(DSDIENTHOAI dsdt){
        do {
            System.out.print("Nhap ma san pham: ");
            maSP = Keyboard.scanner.nextLine();
            if (dsdt.timKiemDienThoaiTheoMa(maSP) == -1) {
                System.out.println(" Ma dien thoai khong ton tai. Nhap lai!");
            }
        } while (dsdt.timKiemDienThoaiTheoMa(maSP) == -1);
        System.out.print("Nhap so luong");
        Solg = Keyboard.nextIntSafe();
        dsdt.capNhapSL(maSP, -Solg);
        TTien = DonGia * Solg;
    }
    public void xuat(){
        System.out.printf("%-20s %-20s %-12s %-30s %-30s",maHD,maSP,Solg,DonGia,TTien);
    }
    public String getMaHD() {
        return maHD;
    }
    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }
    public String getMaSP() {
        return maSP;
    }
    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }
    public int getSolg() {
        return Solg;
    }
    public void setSolg(int solg) {
        Solg = solg;
    }
    public double getDonGia() {
        return DonGia;
    }
    public void setDonGia(double donGia) {
        DonGia = donGia;
    }
    public double getTTien() {
        return TTien;
    }
    public void setTTien(double tTien) {
        TTien = tTien;
    }
}
