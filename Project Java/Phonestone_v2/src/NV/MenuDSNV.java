package NV;

import input.Keyboard;
import main.Menuchinh;
import main.MenuBase;
public class MenuDSNV extends MenuBase {
    public MenuDSNV(Menuchinh main){
        super(main);
    }
    @Override
    public void Menu() {
        int value;
        do {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Xem danh sach nhan vien                      |");
            System.out.println("2. Them thong tin nhan vien                     |");
            System.out.println("3. Sua thong tin nhan vien                      |");
            System.out.println("4. Xoa thong tin nhan vien                      |");
            System.out.println("5: Menu tim kiem                                |");
            System.out.println("6. Thong ke so luong nhan vien theo luong       |");
            System.out.println("0. Thoat chuong trinh                           |");
            System.out.println("\n==============================================");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            value = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (value) {
                case 1:
                    main.getDsnv().xuat();
                    Keyboard.scanner.nextLine();
                    break;
                case 2:
                    main.getDsnv().themNV();
                    break;
                case 3:
                    System.out.print("Nhap ma khach hang muon cap nhat: ");
                    String makh = Keyboard.scanner.nextLine();
                    main.getDsnv().suaNV(makh);
                    break;
                case 4:
                    System.out.print("Nhap ma khach hang muon xoa: ");
                    String m = Keyboard.scanner.nextLine();
                    main.getDsnv().xoaNV(m);
                    break;
                case 5:
                    MenuTK(main.getDsnv());
                    break;
                case 6:
                    main.getDsnv().thongkeL();
                    break;
                default:
                    System.out.println("Nhap khong hop le.");
                    break;
                case 0:
                    break;
            }
        } while (value != 0);
    }

    public void MenuTK(DSNV dsnv) {
        int value;
        do {
            System.out.println("1. Tim kiem khach hang theo mskh");
            System.out.println("2. Tim kiem khach hang theo ho tra ve danh sach");
            System.out.println("3.Tim kiem khach hang theo ten tra ve danh sach");
            System.out.println("0:Thoat");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    System.out.print("Nhap ma so khach hang can tim: ");
                    String input = Keyboard.scanner.nextLine();
                    dsnv.timkiemNV2(input).xuat();
                    break;
                case 2:
                    System.out.print("Nhap ho can tim: ");
                    input = Keyboard.scanner.nextLine();
                    DSNV ds2 = dsnv.timkiemNVHO(input);
                    if (ds2 != null)
                        for (NV kh : ds2.getDS())
                            kh.xuat();
                    else
                        System.out.println("Khong tim thay");
                    break;
                case 3:
                    System.out.print("Nhap ten muon tim: ");
                    input = Keyboard.scanner.nextLine();
                    DSNV dskq = dsnv.timKiemNVTen(input);
                    if (dskq != null)
                        for (NV kh : dskq.getDS())
                            kh.xuat();
                    else
                        System.out.println("Khong tim thay.");
                    break;

                default:
                    System.out.println("Nhap khong hop le.");
                    break;
                case 0:
                    break;
            }
        } while (value != 0);
    }
}
