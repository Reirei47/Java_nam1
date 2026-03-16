package main;
import Hang.DSHSX;
import Hang.MenuDSHSX;
import ChiTietPhieuNhapHang.DSCHITIETPNH;
import ChiTietPhieuNhapHang.MenuCTPNH;
import CTHoaDon.DSCTHD;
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
import Loai.DSLOAI;
import Loai.MenuLoai;
public class Menuchinh {
    private DSCHITIETPNH dsctpnh = new DSCHITIETPNH();
    private DSCTHD dscthd = new DSCTHD();
    private DSHD dshd = new DSHD();
    private DSKH dskh = new DSKH();
    private DSNCC dsncc = new DSNCC();
    private DSNV dsnv = new DSNV();
    private DSLOAI dsl = new DSLOAI();
    private DSPNH dspnh = new DSPNH();
    private DSHSX dshsx = new DSHSX();
    private DSDIENTHOAI dsdienthoai = new DSDIENTHOAI();
    private MenuDSHSX menuDSHSX;
    private MenuPhone menuPhone;
    private MenuDSKH menuDSKH;
    private MenuNCC menuNCC;
    private MenuDSNV menuDSNV;
    private MenuHD menuHD;
    private MenuDSPNH menuDSPNH;
    private MenuCTHD menuCTHD;
    private MenuCTPNH menuCTPNH;
    private MenuLoai menuLoai;

    // public Menuchinh(){
    // menuPhone = new MenuPhone();
    // menuDSKH = new MenuDSKH();
    // menuNCC = new MenuNCC();
    // menuDSNV = new MenuDSNV();
    // menuHD = new MenuHD();
    // menuDSPNH = new MenuDSPNH();
    // menuCTHD = new MenuCTHD();
    // menuCTPNH = new MenuCTPNH();
    // }

    public void MenuMain() {
        int value;
        docFile();
        do {
            System.out.println("\n************************************");
            System.out.println("|      SHOP BAN DIEN THOAI         |");
            System.out.println("|----------------------------------|");
            System.out.println("| 1. Quan ly Dien thoai            |");
            System.out.println("| 2. Quan ly Khach hang            |");
            System.out.println("| 3. Quan ly Nha cung cap          |");
            System.out.println("| 4. Quan ly Nhan vien             |");
            System.out.println("| 5. Quan ly Hoa don               |");
            System.out.println("| 6. Quan ly Chi tiet hoa don      |");
            System.out.println("| 7. Trang ke tiep                 |");
            System.out.println("|  .                               |");
            System.out.println("|  .                               |");
            System.out.println("|0. Thoat                          |");
            System.out.println("====================================");
            System.out.print("→ Chon chuc nang: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    if (menuPhone == null) {
                        menuPhone = new MenuPhone(this);
                    }
                    menuPhone.Menu();
                    break;
                case 2:
                    if (menuDSKH == null) {
                        menuDSKH = new MenuDSKH(this); 
                    }
                    menuDSKH.Menu();
                    break;
                case 3:
                    if(menuNCC == null){

                        menuNCC = new MenuNCC(this);
                    }
                    menuNCC.Menu();
                    break;
                case 4:
                    if(menuDSNV==null){
                    menuDSNV = new MenuDSNV(this);
                    }
                    menuDSNV.Menu();
                    break;
                case 5:
                    if(menuHD == null){
                        menuHD = new MenuHD(this);
                    }
                    menuHD.Menu();
                    break;
                case 6:
                    if(menuCTHD == null){
                        menuCTHD = new MenuCTHD(this);
                    }
                    menuCTHD.Menu();
                    break;
                case 7:
                    Menu2();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Nhap sai du lieu");
            }

        } while (value != 0);
        ghiFile();
    }
    public void Menu2(){
        int value;
        do{
            System.out.println("\n************************************");
            System.out.println("|      SHOP BAN DIEN THOAI         |");
            System.out.println("|----------------------------------|");
            System.out.println("| 1. Quan ly Hang                  |");
            System.out.println("| 2. Quan ly Loai hang             |");
            System.out.println("| 3. Quan ly Phieu nhap hang       |");
            System.out.println("| 4. Quan ly ctiet phieu nhap hang |");
            System.out.println("|                                  |");
            System.out.println("|                                  |");
            System.out.println("|                                  |");
            System.out.println("| 0. Quay lai                      |");
            System.out.println("====================================");
            System.out.print("→ Chon chuc nang: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    if(menuDSHSX == null){
                        menuDSHSX = new MenuDSHSX(this);
                    }
                    menuDSHSX.Menu();
                    break;
                case 2:
                    if(menuLoai == null){
                        menuLoai = new MenuLoai(this);
                    }
                    menuLoai.Menu();
                    break;
                case 3:
                    if(menuDSPNH == null){
                        menuDSPNH = new MenuDSPNH(this);
                    }
                    menuDSPNH.Menu();
                    break;
                case 4:
                    if(menuCTPNH == null){
                        menuCTPNH = new MenuCTPNH(this);
                    }
                    menuCTPNH.Menu();
                    break;
                case 0:
                    break;
                default: 
                    System.out.println("Khong dung yeu cau!!");
                    break;
            }
        }while(value !=0);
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

    public DSLOAI getDsl() {
        return dsl;
    }

    public DSHSX getDshsx() {
        return dshsx;
    }

    public void setDshsx(DSHSX dshsx) {
        this.dshsx = dshsx;
    }

    public MenuDSHSX getMenuDSHSX() {
        return menuDSHSX;
    }

    public void setMenuDSHSX(MenuDSHSX menuDSHSX) {
        this.menuDSHSX = menuDSHSX;
    }
    public void docFile(){
        getDscthd().docFile("src/CTHoaDon/cthd.txt");
            getDsctpnh().docFile("src/ChiTietPhieuNhapHang/ctpnh.txt");
            getDsdienthoai().docFile("src/SP/dt.txt");
            getDshd().docFILE("src/HoaDon/hd.txt");
            getDskh().docFile("src/KH/kh.txt");
            getDsncc().docFILE("src/nhacungcap/ncc.txt");
            getDsnv().docFile("src/NV/nv.txt");
            getDspnh().docFile("src/PhieuNhapHang/pnh.txt");
            getDshsx().docFile("src/Hang/h.txt");
            getDsl().docFILE("src/Loai/loai.txt");
    }
    public void ghiFile(){
        getDscthd().ghiFile("src/CTHoaDon/cthd.txt");
            getDsctpnh().ghiFile("src/ChiTietPhieuNhapHang/ctpnh.txt");
            getDsdienthoai().ghiFile("src/SP/dt.txt");
            getDshd().ghiFile("src/HoaDon/hd.txt");
            getDskh().ghiFile("src/KH/kh.txt");
            getDsncc().ghiFile("src/nhacungcap/ncc.txt");
            getDsnv().ghiFile("src/NV/nv.txt");
            getDspnh().ghiFile("src/PhieuNhapHang/pnh.txt");
            getDshsx().ghiFile("src/Hang/h.txt");
            getDsl().ghiFile("src/Loai/loai.txt");
    }
}
