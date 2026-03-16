package HoaDon;
import input.Keyboard;
import main.Menuchinh;

public class MenuHD extends Menuchinh {
    
    public void Menu() {
        {
            int value;
            do {
                System.out.println("\n==================Menu========================");
                System.out.println("1. Nhap danh sach hoa don");
                System.out.println("2. Xem danh sach hoa don");
                System.out.println("3. Them thong hoa don");
                System.out.println("4. Xoa thong hoa don");
                System.out.println("5. Sua thong tin hoa don");
                System.out.println("6. Menu tim kiem");
                System.out.println("7. Thoat chuong trinh");
                System.out.print("Nhap so tuong ung voi chuc nang: ");
                value = Keyboard.scanner.nextInt();
                Keyboard.scanner.nextLine();
                switch (value) {
                    case 1:
                        getDshd().nhapDSHD(getDsnv(), getDskh());
                        break;
                    case 2:
                        getDshd().xuatDSHD();
                        break;
                    case 3:
                        getDshd().themHD(getDsnv(), getDskh(), getDscthd(), getDsdienthoai());
                        break;
                    case 4:
                        System.out.print("Nhap ma hoa don muon xoa: ");
                        String m = Keyboard.scanner.nextLine();
                        getDshd().xoaHD(m);
                        break;
                    case 5:
                        System.out.print("Nhap ma khach hang muon cap nhat: ");
                        String makh = Keyboard.scanner.nextLine();
                        getDshd().suaHD(makh);
                        break;
                    case 6:
                        MenuTK(getDshd());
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
                case 0: break;
                default:
                    break;

            }
        } while (a != 0);
    }
}
