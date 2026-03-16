package NV;

import input.Keyboard;

public class NV {
    private String MaNV;
    private String Ho;
    private String Ten;
    private String NgaySinh;
    private double Luong;
    private String Chucvu;

    public NV() {
    }

    public NV(String MaNV, String Ho, String Ten, String NgaySinh, double Luong, String Chucvu) {
        this.MaNV = MaNV;
        this.Ho = Ho;
        this.Ten = Ten;
        this.NgaySinh = NgaySinh;
        this.Luong = Luong;
        this.Chucvu = Chucvu;
    }

    public NV(NV nv1) {
        MaNV = nv1.MaNV;
        Ho = nv1.Ho;
        Ten = nv1.Ten;
        NgaySinh = nv1.NgaySinh;
        Luong = nv1.Luong;
        Chucvu = nv1.Chucvu;
    }

    public void nhap() {
        System.out.print("nhap Ma nhan vien: ");
        MaNV = Keyboard.scanner.nextLine();
        System.out.print("Nhap Ho: ");
        Ho = Keyboard.scanner.nextLine();
        System.out.print("Nhap Ten: ");
        Ten = Keyboard.scanner.nextLine();
        System.out.print("Nhap Ngay sinh: ");
        NgaySinh = Keyboard.scanner.nextLine();
        System.out.print("Nhap Luong: ");
        Luong = Keyboard.scanner.nextDouble();
        Keyboard.scanner.nextLine();
        System.out.print("Nhap Chuc vu: ");
        Chucvu = Keyboard.scanner.nextLine();
    }

    public void xuat() {
        System.out.printf("%-10s %-10s %-10s %-25s %-15s %-25s\n",
                this.MaNV, this.Ho, this.Ten, this.NgaySinh, this.Luong, this.Chucvu);
    }

    public void setMaNV(String maNV) {
        MaNV = maNV;
    }

    public void setHo(String ho) {
        Ho = ho;
    }

    public void setTen(String ten) {
        Ten = ten;
    }

    public void setNgaySinh(String ngaySinh) {
        NgaySinh = ngaySinh;
    }

    public void setLuong(Double luong) {
        Luong = luong;
    }

    public void setChucvu(String chucvu) {
        Chucvu = chucvu;
    }

    public String getMaNV() {
        return MaNV;
    }

    public String getHo() {
        return Ho;
    }

    public String getTen() {
        return Ten;
    }

    public String getNgaySinh() {
        return NgaySinh;
    }

    public Double getLuong() {
        return Luong;
    }

    public String getChucvu() {
        return Chucvu;
    }

    @Override
    public String toString() {
        return MaNV + "," + Ho + "," + Ten + "," + NgaySinh + "," + Luong
                + "," + Chucvu;
    }

}