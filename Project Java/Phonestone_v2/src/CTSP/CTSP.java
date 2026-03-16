package CTSP;

import input.Keyboard;

public class CTSP {
    private String MaSP;
    private String THieu;
    private String Chip;
    private String LoaiMH;
    private String KTMH;
    private String Dungluong;
    private String Ram;

    public CTSP() {
    }

    public CTSP(String maSP, String tHieu, String chip, String loaiMH, String kTMH, String dungluong, String ram) {
        MaSP = maSP;
        THieu = tHieu;
        Chip = chip;
        LoaiMH = loaiMH;
        KTMH = kTMH;
        Dungluong = dungluong;
        Ram = ram;
    }
    
    public CTSP(CTSP a) {
        MaSP = a.MaSP;
        THieu = a.THieu;
        Chip = a.Chip;
        LoaiMH = a.LoaiMH;
        KTMH = a.KTMH;
        Dungluong = a.Dungluong;
        Ram = a.Ram;
    }

    public void nhap(String masp) {
        MaSP = masp;
        System.out.print("Nhap thuong hieu: ");
        THieu = Keyboard.scanner.nextLine();
        System.out.print("Nhap chip: ");
        Chip = Keyboard.scanner.nextLine();
        System.out.print("Nhap loai man hinh: ");
        LoaiMH = Keyboard.scanner.nextLine();
        System.out.print("Nhap kich thuoc man hinh: ");
        KTMH = Keyboard.scanner.nextLine();
        System.out.print("Nhap dung luong dien thoai: ");
        Dungluong = Keyboard.scanner.nextLine();
        System.out.print("Nhap dung luong Ram: ");
        Ram = Keyboard.scanner.nextLine();
    }

    public void xuat(){
        System.out.printf("%-18s %-18s %-18s %-18s %-18s %-18s %-18s\n",MaSP,THieu,Chip,LoaiMH,KTMH,Dungluong,Ram);
    }

    public String getMaSP() {
        return MaSP;
    }

    public void setMaSP(String maSP) {
        MaSP = maSP;
    }

    public String getTHieu() {
        return THieu;
    }

    public void setTHieu(String tHieu) {
        THieu = tHieu;
    }

    public String getChip() {
        return Chip;
    }

    public void setChip(String chip) {
        Chip = chip;
    }

    public String getLoaiMH() {
        return LoaiMH;
    }

    public void setLoaiMH(String loaiMH) {
        LoaiMH = loaiMH;
    }

    public String getKTMH() {
        return KTMH;
    }

    public void setKTMH(String kTMH) {
        KTMH = kTMH;
    }

    public String getDungluong() {
        return Dungluong;
    }

    public void setDungluong(String dungluong) {
        Dungluong = dungluong;
    }

    public String getRam() {
        return Ram;
    }

    public void setRam(String ram) {
        Ram = ram;
    }

    @Override
    public String toString() {
        return THieu + "," + Chip + "," + LoaiMH + "," + KTMH
                + "," + Dungluong + "," + Ram;
    }
}
