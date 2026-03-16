package CTSP;

import input.Keyboard;
import main.Menuchinh;

public class MenuCTSP extends Menuchinh {
    public void Menu() {
        int value;
        do {
            System.out.println("\n==========MENU==========");
            // System.out.println("1:Nhap danh sach dien thoai");
            System.out.println("1:Xem danh sach chi tiet san pham");
            // System.out.println("3:Them dien thoai");
            // System.out.println("4:Xoa dien thoai");
            System.out.println("2:Sua chi tiet hoa don");
            System.out.println("3:Tim kiem");
            System.out.println("0:Thoat");
            System.out.print("Nhap lua chon: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    getDsctsp().xuatDSCTSP();
                    break;
                case 2:
                    getDsctsp().suaCTSP();
                    break;
                case 3:
                    MenuTK(getDsctsp());
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
        } while (value != 0);
    }

    public void MenuTK(DSCTSP dsctsp) {
        int value;
        do {
            System.out.println("\n==========MENU==========");
            System.out.println("1:Tim kiem theo ma");
            System.out.println("2:Tim kiem theo thuong hieu");
            // System.out.println("3:Tim kiem dien thoai theo ten tra ve danh sach");
            System.out.println("0: thoat");
            System.out.print("Nhap lua chon: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    String ma = Keyboard.scanner.nextLine();
                    dsctsp.timKiemCTSP2(ma).xuat();
                    break;
                case 2:
                    System.out.print("Nhap ten thuong hieu muon tim");
                    String nhieu = Keyboard.scanner.nextLine();
                    DSCTSP ds1 = dsctsp.timKiemNhieu(nhieu);
                    if (ds1 != null) {
                        for (CTSP dt : ds1.getDs()) {
                            dt.xuat();
                        }
                    } else {
                        System.out.println("Khong tim thay dien thoai thuoc " + nhieu);
                    }
                    break;
                case 0:
                    break;
                default:
                    break;
            }

        } while (value != 0);

    }

}
