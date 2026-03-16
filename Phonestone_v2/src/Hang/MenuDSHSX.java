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
            System.out.println("\n========== MENU HANG SAN XUAT ==========");
            System.out.println("1. Xem danh sach hang san xuat          |");
            System.out.println("2. Them ham san xuat                    |");
            System.out.println("3. Sua thong tin hang san xuat          |");
            System.out.println("4. Xoa hang san xuat                    |");
            System.out.println("5. Tim kiem                             |");
            System.out.println("6. Thong ke nam thanh lap               |");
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
                case 6:
                    main.getDshsx().ThongK();
                    Keyboard.scanner.nextLine();
                    break;

                case 0:
                    System.out.println("Thoat menu san xuat.");
                    break;

                default:
                    System.out.println("Lua chon khong hop le.");
                    break;
            }
        } while (chon != 0);
    }

    // Menu con để tìm kiếm
    public void menuTimKiem() {
        int chon;
        do {
            System.out.println("\n===== MENU tim kiem =====");
            System.out.println("1. Tim theo ma hang");
            System.out.println("2. Tim theo ten hang");
            System.out.println("3. Tim theo dia chi");
            System.out.println("4. Tim theo nam thanh lap");
            System.out.println("0. Quay lai");
            System.out.println("========================================");
            System.out.print("→ Nhap lua chon: ");
            chon = Keyboard.nextIntSafe();
            Keyboard.scanner.nextLine();

            switch (chon) {
                case 1:
                    System.out.print("Nhap ma can tim: ");
                    String ma = Keyboard.scanner.nextLine();
                    HangSanXuat hsx = main.getDshsx().timkiemHSX2(ma);
                    if (hsx != null)
                        hsx.xuat();
                    else
                        System.out.println("Khong tim thay ma " + ma);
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
                    System.out.println("Lua chon khong hop le");
                    break;
            }
        } while (chon != 0);
    }
}