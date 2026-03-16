package Hang;

import input.Keyboard;
import main.MenuBase;
import main.Menuchinh;

public class MenuDSHSX extends MenuBase {
    public MenuDSHSX(Menuchinh main ){
        super(main);
    } 
    public void Menu() {
        int chon;
        do {
            System.out.println("\n========== MENU HÃNG SẢN XUẤT ==========");
            System.out.println("1. Xem danh sach hang san xuat          |");
            System.out.println("2. Them han san xuay                    |");
            System.out.println("3. Sua thong tin hang san xuat          |");
            System.out.println("4. Xoa hang san xuat                    |");
            System.out.println("5. Tim kiem                             |");
            System.out.println("0. Thoat                                |");
            System.out.println("========================================");
            System.out.print("→ Nhap lua chon: ");
            chon = Keyboard.nextIntSafe();
            Keyboard.scanner.nextLine(); // bỏ dòng thừa

            switch (chon) {
                case 1:
                    main.getDshsx().xuat(); 
                    break;

                case 2:
                    main.getDshsx().themHSX();
                    break;

                case 3:
                    main.getDshsx().suaHangSanXuat();
                    break;

                case 4:
                    main.getDshsx().xoaHSX();
                    break;

                case 5:
                    menuTimKiem();
                    break;

                case 0:
                    System.out.println("Thoát menu hãng sản xuất.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
                    break;
            }
        } while (chon != 0);
    }

    // Menu con để tìm kiếm
    public void menuTimKiem() {
        int chon;
        do {
            System.out.println("\n===== MENU TÌM KIẾM HÃNG SẢN XUẤT =====");
            System.out.println("1. Tìm theo mã hãng");
            System.out.println("2. Tìm theo tên hãng");
            System.out.println("3. Tìm theo địa chỉ");
            System.out.println("4. Tìm theo năm thành lập");
            System.out.println("0. Quay lại");
            System.out.println("========================================");
            System.out.print("→ Nhập lựa chọn: ");
            chon = Keyboard.nextIntSafe();
            Keyboard.scanner.nextLine();

            switch (chon) {
                case 1:
                    System.out.print("Nhập mã hãng cần tìm: ");
                    String ma = Keyboard.scanner.nextLine();
                    HangSanXuat hsx = main.getDshsx().timkiemHSX2(ma);
                    if (hsx != null)
                        hsx.xuat();
                    else
                        System.out.println("Không tìm thấy hãng có mã " + ma);
                    break;

                case 2:
                    main.getDshsx().timkiemTenHang();
                    break;

                case 3:
                    main.getDshsx().timkiemDiaChi();
                    break;

                case 4:
                    main.getDshsx().timkiemNTL();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
                    break;
            }
        } while (chon != 0);
    }
}