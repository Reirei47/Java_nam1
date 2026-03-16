package HoaDon;
import input.Keyboard;

public class HD {
    private String maHD;
    private String maNV;
    private String maKH;
    private String Ngaylaphd;
    private double Tongtien;
    public HD(){
        maHD = null;
        maNV = null;
        maKH = null;
        Ngaylaphd = null;
        Tongtien = 0.0;
    }
    public HD(String maHD, String maNV, String maKH,String NGaylaphd ,double tongtien) {
        this.maHD = maHD;
        this.maNV = maNV;
        this.maKH = maKH;
        Ngaylaphd = NGaylaphd;
        Tongtien = tongtien;
    }
    public HD(HD a){
        maHD = a.maHD;
        maNV = a.maNV;
        maKH = a.maKH;
        Ngaylaphd = a.Ngaylaphd;
        Tongtien = a.Tongtien;
    }
    public void nhap(){
        System.out.print("Nhap ma hoa don: ");
        maHD = Keyboard.scanner.nextLine();
        System.out.print("Nhap ma khach hang");
        maNV = Keyboard.scanner.nextLine();
        System.out.print("Nhap ngay tao lap hoa don theo chuan (dd-mm-yyyy): ");
        Ngaylaphd = Keyboard.scanner.nextLine();
    }
    public void xuat(){
        System.out.printf("%-15s %-15s %-15s %-15s %-20.0f\n",maHD,maNV,maKH,Ngaylaphd,Tongtien);
    }
    public String getMaHD() {
        return maHD;
    }
    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }
    public String getMaNV() {
        return maNV;
    }
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }
    public String getMaKH() {
        return maKH;
    }
    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }
    public String getNgaylaphd() {
        return Ngaylaphd;
    }
    public void setNgaylaphd(String ngaylaphd) {
        Ngaylaphd = ngaylaphd;
    }
    public double getTongtien() {
        return Tongtien;
    }
    public void setTongtien(double tongtien) {
        Tongtien = tongtien;
    }
    @Override
    public String toString() {
        return maHD + "," + maNV + "," + maKH + "," + Ngaylaphd + ","
                + String.format("%.0f", Tongtien);
    }

}
