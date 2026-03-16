package HoaDon;

import CTHoaDon.CTHD;
import input.Keyboard;
import main.MenuBase;
import main.Menuchinh;

public class MenuHD extends MenuBase {
    public MenuHD(Menuchinh main) {
        super(main);
    }

    public void Menu() {
        {
            int value;
            do {
                System.out.println("\n==================Menu========================");
                System.out.println("1. Xem danh sach hoa don");
                System.out.println("2. Them thong hoa don");
                System.out.println("3. Sua thong tin hoa don");
                System.out.println("4. Xoa thong hoa don");
                System.out.println("5. Menu tim kiem");
                System.out.println("6. Thong ke");
                System.out.println("0. Thoat chuong trinh");
                System.out.print("Nhap so tuong ung voi chuc nang: ");
                value = Keyboard.scanner.nextInt();
                Keyboard.scanner.nextLine();
                switch (value) {
                    case 1:
                        main.getDshd().xuatDSHD();
                        Keyboard.scanner.nextLine();
                        break;
                    case 2:
                        System.out.print("Nhap ma phieu hoa don: ");
                        String mahd = Keyboard.scanner.nextLine();
                        System.out.print("Nhap ma nhan vien");
                        String nv = Keyboard.scanner.nextLine();
                        do {
                            if (main.getDsnv().timkiemNV(nv) == -1) {
                                System.out.print("Khong co du lieu,vui long nhap lai: ");
                                nv = Keyboard.scanner.nextLine();
                            }
                        } while (main.getDsnv().timkiemNV(nv) == -1);
                        System.out.print("Nhap ma khach hang: ");
                        String kh = Keyboard.scanner.nextLine();
                        do {
                            if (main.getDskh().timKiemKH(kh) == -1) {
                                System.out.print("khong co du lieu, vui long nhap lai: ");
                                kh = Keyboard.scanner.nextLine();
                            }
                        } while (main.getDskh().timKiemKH(kh) == -1);
                        System.out.print("Nhap ngay lap hoa don dd-mm-yyy: ");
                        String date = Keyboard.scanner.nextLine();
                        double tong = 0;
                        System.out.println("Vui long nhap so luong chi tiet hoa don");
                        int x = Keyboard.nextIntSafe();
                        for (int i = 0; i < x; i++) {
                            System.out.printf("Chi tiet hoa do so %d\n", i + 1);
                            System.out.print("Nhap ma san pham: ");
                            String masp = Keyboard.scanner.nextLine();
                            do {
                                if (main.getDsdienthoai().timKiemDienThoaiTheoMa(masp) == -1) {
                                    System.out.println("Khong co du lieu truy xuat, vui long nhap lai");
                                    masp = Keyboard.scanner.nextLine();
                                }
                            } while (main.getDsdienthoai().timKiemDienThoaiTheoMa(masp) == -1);
                            System.out.print("Nhap so luong: ");
                            int soluong = Keyboard.nextIntSafe();
                            main.getDsdienthoai().capNhapSL(masp, -soluong);
                            double donGia = main.getDsdienthoai().timKiemDienThoai(masp).getDonGia();
                            double ThanhTien = donGia * soluong;
                            tong += ThanhTien;
                            main.getDscthd().themCTHD(new CTHD(mahd, masp, soluong, donGia, ThanhTien));
                        }
                        main.getDshd().themHD(new HD(mahd, nv, kh, date, tong));
                        break;
                    case 3:
                        main.getDshd().themHD();
                        System.out.print("Nhap ma khach hang muon cap nhat: ");
                        String makh = Keyboard.scanner.nextLine();
                        main.getDshd().suaHD(makh);
                        break;
                    case 4:
                        System.out.print("Nhap ma hoa don muon xoa: ");
                        String m = Keyboard.scanner.nextLine();
                        main.getDshd().xoaHD(m);
                        break;
                    case 5:
                        MenuTK(main.getDshd());
                        break;
                    case 6:
                        main.getDshd().thongKeT();
                        break;
                    case 0:
                        break;
                    default:
                        System.out.println("Nhap khong hop le.");
                }
            } while (value != 0);
        }
    }

    public void MenuTK(DSHD dshd) {
        int a;
        do {
            System.out.println("1: Tim kiem theo ma hoa don");
            System.out.println("2: Tim kiem theo ma nhan vien");
            System.out.println("3: Tim kiem theo ma khach hang");
            System.out.println("0: Thoat");
            System.out.print("Nhap chuc nang: ");
            a = Keyboard.nextIntSafe();
            switch (a) {
                case 1:
                    System.out.print("Nhap ma muon tim: ");
                    String mahd = Keyboard.scanner.nextLine();
                    HD hd1 = dshd.timKiemHDHD(mahd);
                    hd1.xuat();
                    break;
                case 2:
                    System.out.println("Nhap ma nhan vien muon tim: ");
                    String manv = Keyboard.scanner.nextLine();
                    DSHD ds2 = dshd.timKiemHDNV(manv);
                    if (ds2 != null)
                        for (HD nv : ds2.getDs())
                            nv.xuat();
                    else
                        System.out.println("Khong tim thay");
                    break;
                case 3:
                    System.out.println("Nhap ma khach hang muon tim: ");
                    String ma = Keyboard.scanner.nextLine();
                    DSHD ds3 = dshd.timKiemHDKH(ma);
                    if (ds3 != null)
                        for (HD hd : ds3.getDs())
                            hd.xuat();
                    else
                        System.out.println("Khong tim thay");
                    break;
                case 0:
                    break;
                default:
                    break;

            }
        } while (a != 0);
    }
}
