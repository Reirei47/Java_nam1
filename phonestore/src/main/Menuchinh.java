package main;

import ChiTietPhieuNhapHang.DSCHITIETPNH;
import ChiTietPhieuNhapHang.MenuCTPNH;
import CTHoaDon.DSCTHD;
import CTSP.DSCTSP;
import CTSP.MenuCTSP;
import HoaDon.DSHD;
import KH.DSKH;
import KH.MenuDSKH;
import nhacungcap.DSNCC;
import NV.DSNV;
import PhieuNhapHang.DSPNH;
import SP.DSDIENTHOAI;
import SP.MenuPhone;
import nhacungcap.MenuNCC;
import NV.MenuDSNV;
import HoaDon.MenuHD;
import PhieuNhapHang.MenuDSPNH;
import CTHoaDon.MenuCTHD;
import input.Keyboard;
public class Menuchinh {
    private DSCHITIETPNH dsctpnh = new DSCHITIETPNH();  
    private DSCTHD dscthd = new DSCTHD();
    private DSCTSP dsctsp = new DSCTSP();
    private DSHD dshd = new DSHD();
    private DSKH dskh = new DSKH();
    private DSNCC dsncc = new DSNCC();
    private DSNV dsnv = new DSNV();
    private DSPNH dspnh = new DSPNH();
    private DSDIENTHOAI dsdienthoai = new DSDIENTHOAI();
    private MenuPhone menuPhone = new MenuPhone();
    private MenuDSKH menuDSKH = new MenuDSKH();
    private MenuNCC menuNCC = new MenuNCC();
    private MenuDSNV menuDSNV = new MenuDSNV();
    private MenuCTSP menuCTSP = new MenuCTSP();
    private MenuHD menuHD = new MenuHD();
    private MenuDSPNH menuDSPNH = new MenuDSPNH();
    private MenuCTHD menuCTHD = new MenuCTHD();
    private MenuCTPNH menuCTPNH = new MenuCTPNH();
    
    public void MenuMain() {
        int value;
        do {
            System.out.println("************************************");
            System.out.println("|      SHOP BAN DIEN THOAI         |");
            System.out.println("|----------------------------------|");
            System.out.println("| 1. Quan ly Dien thoai            |");
            System.out.println("| 2. Quan ly Khach hang            |");
            System.out.println("| 3. Quan ly Nha cung cap          |");
            System.out.println("| 4. Quan ly Nhan vien             |");
            System.out.println("| 5. Quan ly Chi tiet san pham     |");
            System.out.println("| 6. Quan ly Hoa don               |");
            System.out.println("| 7. Quan ly Chi tiet hoa don      |");
            System.out.println("| 8. Quan ly Phieu nhap hang       |");
            System.out.println("| 9. Quan ly ctiet phieu nhap hang |");
            System.out.println("| 0. Thoat                         |");
            System.out.println("====================================");
            System.out.print("→ Chon chuc nang: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    menuPhone.Menu();
                    break;
                case 2:
                    menuDSKH.Menu();
                    break;
                case 3:
                    menuNCC.MENU();
                    break;
                case 4:
                    menuDSNV.Menu();
                    break;
                case 5:
                    menuCTSP.Menu();
                    break;
                case 6:
                    menuHD.Menu();
                    break;
                case 7:
                    menuCTHD.Menu();
                    break;
                case 8:
                    menuDSPNH.Menu();
                    break;
                case 9:
                    menuCTPNH.Menu();
                    break;
            }

        } while (value != 0);
    }

    public DSCHITIETPNH getDsctpnh() {
        return dsctpnh;
    }

    public void setDsctpnh(DSCHITIETPNH dsctpnh) {
        this.dsctpnh = dsctpnh;
    }

    public DSCTHD getDscthd() {
        return dscthd;
    }

    public void setDscthd(DSCTHD dscthd) {
        this.dscthd = dscthd;
    }

    public DSCTSP getDsctsp() {
        return dsctsp;
    }

    public void setDsctsp(DSCTSP dsctsp) {
        this.dsctsp = dsctsp;
    }

    public DSHD getDshd() {
        return dshd;
    }

    public void setDshd(DSHD dshd) {
        this.dshd = dshd;
    }

    public DSKH getDskh() {
        return dskh;
    }

    public void setDskh(DSKH dskh) {
        this.dskh = dskh;
    }

    public DSNCC getDsncc() {
        return dsncc;
    }

    public void setDsncc(DSNCC dsncc) {
        this.dsncc = dsncc;
    }

    public DSNV getDsnv() {
        return dsnv;
    }

    public void setDsnv(DSNV dsnv) {
        this.dsnv = dsnv;
    }

    public DSPNH getDspnh() {
        return dspnh;
    }

    public void setDspnh(DSPNH dspnh) {
        this.dspnh = dspnh;
    }

    public DSDIENTHOAI getDsdienthoai() {
        return dsdienthoai;
    }

    public void setDsdienthoai(DSDIENTHOAI dsdienthoai) {
        this.dsdienthoai = dsdienthoai;
    }

}
