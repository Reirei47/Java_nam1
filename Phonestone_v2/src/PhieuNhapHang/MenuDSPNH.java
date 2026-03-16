package PhieuNhapHang;

import ChiTietPhieuNhapHang.CHITIETPNH;
import input.Keyboard;
import main.Menuchinh;
import main.MenuBase;

public class MenuDSPNH extends MenuBase {
    public MenuDSPNH(Menuchinh main) {
        super(main);
    }

    public void Menu() {
        int value;
        do {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Xem danh sach phieu nhap hang                |");
            System.out.println("2. Them phieu nhap hang                         |");
            System.out.println("3. Xoa thong tin phieu nhap hang                |");
            System.out.println("4. Sua thong tin phieu nhap hang                |");
            System.out.println("5. Menu tim kiem                                |");
            System.out.println("6. Thong ke                                     |");
            System.out.println("================================================");
            System.out.println("0. De thoat");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    main.getDspnh().xuatDSPNH();
                    Keyboard.scanner.nextLine();
                    break;
                case 2:
                    System.out.print("Nhap ma phieu nhap hang: ");
                    String mapnh = Keyboard.scanner.nextLine();
                    System.out.print("Nhap ma nhan vien: ");
                    String manv = Keyboard.scanner.nextLine();
                    do {
                        if (main.getDsnv().timkiemNV(manv) == -1) {
                            System.out.print("Vui long nhap lai: ");
                            manv = Keyboard.scanner.nextLine();
                        }
                    } while (main.getDsnv().timkiemNV(manv) == -1);
                    System.out.print("Nhap ma nha cung cap: ");
                    String mancc = Keyboard.scanner.nextLine();
                    do {
                        if (main.getDsncc().timkiemNCC(mancc) == -1) {
                            System.out.println("Khong co du lieu truy xuat, vui long nhap lai");
                            mancc = Keyboard.scanner.nextLine();
                        }
                    } while (main.getDsncc().timkiemNCC(mancc) == -1);
                    System.out.print("Nhap ngay: dd-mm-yyyy: ");
                    String ngay = Keyboard.scanner.nextLine();
                    double tong = 0;
                    System.out.println("vui long nhap so luong chi tiet phieu nhap hang");
                    int x = Keyboard.nextIntSafe();
                    for (int i = 0; i < x; i++) {
                        System.out.printf("Chi tiet phieu nhap hang so %d\n", i + 1);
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
                        main.getDsdienthoai().capNhapSL(masp, soluong);
                        System.out.print("Nhap don gia: ");
                        double donGia = Keyboard.nextDoubleSafe();
                        main.getDsdienthoai().timKiemDienThoai(masp).setDonGia(donGia);
                        double ThanhTien = donGia * soluong;
                        tong += ThanhTien;
                        main.getDsctpnh().themDSCTPNH(new CHITIETPNH(mapnh, masp, soluong, donGia, ThanhTien));
                    }
                    main.getDspnh().themPNH(new PNH(mapnh, manv, mancc, ngay, tong));
                    break;
                case 3:
                    System.out.print("Nhap ma phieu nhap hang can xoa: ");
                    mapnh = Keyboard.scanner.nextLine();
                    main.getDspnh().xoaPNH(mapnh);
                    main.getDsctpnh().xoaCTPNH(mapnh);
                    break;
                case 4:
                    System.out.print("Nhap ma phieu nhap hang muon sua: ");
                    mapnh = Keyboard.scanner.nextLine();
                    main.getDspnh().suaPNH(mapnh);
                    break;
                case 5:
                    menuTimKiem(main.getDspnh());
                    break;
                case 6:
                    main.getDspnh().thongKeT();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Nhap khong hop le.");
            }
        } while (value != 0);
    }

    // mrnu con_tìm kiếm
    public void menuTimKiem(DSPNH dspnh) {
        int value;
        do {
            System.out.println("1. Tim kiem ma phieu nhap hang");
            System.out.println("2. Tim kiem danh sach theo ma nhan vien");
            System.out.println("3. Tim kiem danh sach theo ma nha cung cap");
            System.out.println("0. Quay lai");
            value = Keyboard.scanner.nextInt();
            switch (value) {
                case 1:
                    System.out.print("Nhap ma phieu nhap hang can tim: ");
                    String maphieu = Keyboard.scanner.nextLine();
                    PNH pnh = dspnh.timKiemMaPNH(maphieu);
                    if (pnh != null) { // Nếu tìm thấy
                        System.out.println("Da tim thay phieu nhap hang:");
                        pnh.xuat(); // Gọi hàm xuất để hiển thị
                    } else {
                        System.out.println("Khong tim thay phieu nhap hang co ma: " + maphieu);
                    }
                    break;

                case 2:
                    System.out.println("Nhap ma ");
                    String manv = Keyboard.scanner.nextLine();
                    DSPNH nhanvien = dspnh.timKiemMaNV(manv);
                    if (nhanvien != null) {
                        System.out.println("Da tim thay");
                        nhanvien.xuatDSPNH();
                    } else {
                        System.out.println("Khong tim nhan vien co ma " + manv);
                    }
                    break;
                case 3:
                    System.out.println("Nhap ma ");
                    String mancc = Keyboard.scanner.nextLine();
                    DSPNH nhacc = dspnh.timKiemMaNCC(mancc);
                    if (nhacc != null) {
                        System.out.println("Da tim thay ");
                        nhacc.xuatDSPNH();
                    } else {
                        System.out.println("Khong tim thay nha cung cap co ma " + mancc);
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Nhap so khong hop le");
            }
        } while (value != 0);
    }
}