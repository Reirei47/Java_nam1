package NV;

import input.Keyboard;
import main.Menuchinh;

public class MenuDSNV extends Menuchinh {
    public void Menu() {
        int value;
        do {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Nhap danh sach khach hang");
            System.out.println("2. Xem danh sach khach hang");
            System.out.println("3. Them thong tin khach hang");
            System.out.println("4. Xoa thong tin khach hang");
            System.out.println("5. Sua thong tin khach hang");
            System.out.println("6: Menu tim kiem");
            System.out.println("0. Thoat chuong trinh");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            value = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (value) {
                case 1:
                    getDsnv().nhapDSNV();
                    break;
                case 2:
                    getDsnv().xuat();
                    break;
                case 3:
                    getDsnv().themNV();
                    break;
                case 4:
                    System.out.print("Nhap ma khach hang muon xoa: ");
                    String m = Keyboard.scanner.nextLine();
                    getDsnv().xoaNV(m);
                    break;
                case 5:
                    System.out.print("Nhap ma khach hang muon cap nhat: ");
                    String makh = Keyboard.scanner.nextLine();
                    getDsnv().suaNV(makh);
                    break;
                case 6:
                    MenuTK(getDsnv());
                    break;
                default:
                    System.out.println("Nhap khong hop le.");
                    break;
                case 0: break;
            }
        } while (value != 0);
    }

    public void MenuTK(DSNV dsnv){
        int value;
        do
        {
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
                        for (NV kh: ds2.getDS())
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
                case 0: break;
            }
        }while (value !=0);
    }
}
