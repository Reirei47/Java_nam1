package CTHoaDon;

import input.Keyboard;
import main.MenuBase;
import main.Menuchinh;

public class MenuCTHD extends MenuBase {
    public MenuCTHD(Menuchinh main) {
        super(main);
    }

    public void Menu() {
        {
            int value;
            do {
                System.out.println("\n==================Menu========================");
                System.out.println("1. Xem danh sach chi tiet hoa don               |");
                System.out.println("2. Them thong tin chi tiet hoa don              |");
                System.out.println("3. Sua thong tin chi tiet hoa don               |");
                System.out.println("4. Xoa thong chi tiet hoa don                   |");
                System.out.println("5. Tim kiem khach hang                          |");
                System.out.println("6. Thong ke                                     |");
                System.out.println("0. Thoat chuong trinh                           |");
                System.out.println("=====================Menu========================");
                System.out.print("Nhap so tuong ung voi chuc nang: ");
                value = Keyboard.scanner.nextInt();
                Keyboard.scanner.nextLine();
                switch (value) {
                    case 1:
                        main.getDscthd().xuatDSCTHD();
                        break;
                    case 2:
                        System.out.print("Nhap ma hoa hoa don: ");
                        String mahd = Keyboard.scanner.nextLine();
                        do {
                            if (main.getDshd().timKiemHD(mahd) == -1) {
                                System.out.print("vui long nhap lai: ");
                                mahd = Keyboard.scanner.nextLine();
                            }
                        } while (main.getDshd().timKiemHD(mahd) == -1);
                        System.out.print("Nhap ma san pham: ");
                        String masp = Keyboard.scanner.nextLine();
                        do {
                            if (main.getDsdienthoai().timKiemDienThoaiTheoMa(masp) == -1) {
                                System.out.print("vui long nhap lai: ");
                                masp = Keyboard.scanner.nextLine();
                            }
                        } while (main.getDsdienthoai().timKiemDienThoaiTheoMa(masp) == -1);
                        System.out.print("Nhap so luong: ");
                        int solg = Keyboard.nextIntSafe();
                        do {
                            if(main.getDsdienthoai().timKiemDienThoai(masp).getSoLuong() < solg)
                            {
                                System.err.println("So luong vuot qua so luong cho phep, vui long nhap lai:");
                                System.out.print("Hien co: " + main.getDsdienthoai().timKiemDienThoai(masp).getSoLuong() + " Nhap lai: ");
                                solg = Keyboard.nextIntSafe();
                            }
                        }while(main.getDsdienthoai().timKiemDienThoai(masp).getSoLuong() < solg);
                        main.getDsdienthoai().capNhapSL(masp, -solg);
                        double DonGia = main.getDsdienthoai().timKiemDienThoai(masp).getDonGia();
                        double TTien = DonGia * solg;
                        main.getDscthd().themCTHD(new CTHD(mahd, masp, solg, DonGia, TTien));
                        break;
                    case 3:
                        System.out.print("Nhap ma chi tiet hoa don ma ban muon cap nhat: ");
                        mahd = Keyboard.scanner.nextLine();
                        System.out.print("Nhap ma san pham: ");
                        masp = Keyboard.scanner.nextLine();
                        main.getDscthd().suaCTHD(mahd, masp);
                        break;
                    case 4:
                        System.out.print("Nhap ma hoa don muon xoa: ");
                        String m = Keyboard.scanner.nextLine();
                        main.getDscthd().xoaCTHD(m);
                        break;
                    case 5:
                        MenuTK(main.getDscthd());
                        break;
                    case 6:
                        main.getDscthd().thongke();
                        Keyboard.scanner.nextLine();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Nhap khong hop le.");
                }
            } while (value != 0);
        }
    }

    public void MenuTK(DSCTHD dscthd) {
        int a;
        do {
            System.out.println("1: Tim kiem theo ma hoa don");
            System.out.println("2: Tim kiem theo ma san pham");
            System.out.println("3: Tim kiem theo so luong");
            System.out.print("Nhap chuc nang: ");
            a = Keyboard.nextIntSafe();
            switch (a) {
                case 1:
                    System.out.print("Nhap ma muon tim: ");
                    String mahd1 = Keyboard.scanner.nextLine();
                    DSCTHD hd1 = dscthd.timKiemCTHDMA(mahd1);
                    if (hd1 != null)
                        hd1.xuatDSCTHD();
                    else
                        System.out.println("Khong tim thay");
                    break;
                case 2:
                    System.out.println("Nhap ma san pham muon tim: ");
                    String masp1 = Keyboard.scanner.nextLine();
                    DSCTHD ds2 = dscthd.timKiemCTHDMSP(masp1);
                    if (ds2 != null)
                        ds2.xuatDSCTHD();
                    else
                        System.out.println("Khong tim thay");
                    break;
                case 3:
                    System.out.println("Nhap so luong muon tim: ");
                    int slg = Keyboard.nextIntSafe();
                    DSCTHD ds1 = dscthd.timKiemCTHDSLG(slg);
                    if (ds1 != null)
                        ds1.xuatDSCTHD();
                    else
                        System.out.println("Khong tim thay");
                    break;
                default:
                    break;
            }
        } while (a != 0);
    }
}
