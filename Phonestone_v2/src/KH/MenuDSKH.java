package KH;

import input.Keyboard;
import main.MenuBase;
import main.Menuchinh;

public class MenuDSKH extends MenuBase{
    public MenuDSKH(Menuchinh main){
        super(main);
    }
    public void Menu() {
        int value;
        do {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Xem danh sach khach hang                     |");
            System.out.println("2. Them thong tin khach hang                    |");
            System.out.println("3. Sua thong tin khach hang                     |");
            System.out.println("4. Xoa thong tin khach hang                     |");
            System.out.println("5. Menu tim kiem                                |");
            System.out.println("6. Thong ke KH                                  |");
            System.out.println("0. Thoat chuong trinh                           |");
             System.out.println("==================Menu========================");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    main.getDskh().xuatDSKH();
                    Keyboard.scanner.nextLine();
                    break;
                case 2:
                    main.getDskh().themKH();
                    break;
                case 3:
                    System.out.print("Nhap ma khach hang muon cap nhat: ");
                    String makh = Keyboard.scanner.nextLine();
                    main.getDskh().suaKH(makh);
                    break;
                case 4:
                    System.out.print("Nhap ma khach hang muon xoa: ");
                    String m = Keyboard.scanner.nextLine();
                    main.getDskh().xoaKH(m);
                    break;
                case 5:
                    MenuTK(main.getDskh());
                    break;
                case 6:
                    main.getDskh().thongKeD();
                    break;  
                case 0:
                    break;
                default:
                    System.out.println("Nhap khong hop le.");
            }
        } while (value != 0);
    }

    public void MenuTK(DSKH dskh) {
        int value;
        do {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Tim kiem khach hang theo ma khach hang       |");
            System.out.println("2. Tim kiem khach hang theo ten                 |");
            System.out.println("3. Tim kiem khach hang theo ho                  |");
            System.out.println("0. Thoat                                        |");
            System.out.println("\n==================Menu========================");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    System.out.print("Nhap ma: ");
                    String input = Keyboard.scanner.nextLine();
                    dskh.timKiemKHKH(input).xuat();
                    break;
                case 2:
                    System.out.print("Nhap ho can tim: ");
                    input = Keyboard.scanner.nextLine();
                    DSKH ds2 = dskh.timKiemKHHo(input);
                    if (ds2 != null)
                        for (KhachHang kh : ds2.getDSKH())
                            kh.xuat();
                    else
                        System.out.println("Khong tim thay");
                    break;
                case 3:
                    System.out.print("Nhap ten muon tim: ");
                    input = Keyboard.scanner.nextLine();
                    DSKH dskq = dskh.timKiemKHTen(input);
                    if (dskq != null)
                        for (KhachHang kh : dskq.getDSKH())
                            kh.xuat();
                    else
                        System.out.println("Khong tim thay.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }

        } while (value != 0);
    }
}
