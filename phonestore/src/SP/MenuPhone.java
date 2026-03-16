package SP;
import input.Keyboard;
import main.Menuchinh;

public class MenuPhone extends Menuchinh {
    public void Menu() {
        int value;
        do {
            System.out.println("\n==========MENU==========");
            System.out.println("1:Nhap danh sach dien thoai");
            System.out.println("2:Xem danh sach dien thoai");
            System.out.println("3:Them dien thoai");
            System.out.println("4:Xoa dien thoai");
            System.out.println("5:Sua dien thoai");
            System.out.println("6:Tim kiem");
            System.out.println("0:Thoat");
            System.out.print("Nhap lua chon: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    break;
                case 2:
                    getDsdienthoai().xuatDanhSach();
                    Keyboard.scanner.nextLine();
                    break;
                case 3:
                    getDsdienthoai().themDT(getDsctsp());
                    break;
                case 4:
                    System.out.println("Nhap ma dien thoai xoa");
                    String maxoa = Keyboard.scanner.nextLine();
                    getDsdienthoai().xoaDT(maxoa);
                    break;
                case 5:
                    System.out.println("Nhap ma dien thoai can sua");
                    String suadt = Keyboard.scanner.nextLine();
                    getDsdienthoai().suaDienThoai(suadt);
                    break;
                case 6:
                    MenuTK(getDsdienthoai());
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
                case 0: break;
            }
        } while (value != 0);
    }

    public void MenuTK(DSDIENTHOAI dsdt) {
        int value;
        do {
            System.out.println("\n==========MENU==========");
            System.out.println("1:Tim kiem theo ma");
            System.out.println("2:Tim kiem dien thoai theo ten");
            System.out.println("3:Tim kiem dien thoai theo ten tra ve danh sach");
            System.out.println("0: thoat");
            System.out.print("Nhap lua chon: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    dsdt.timKiemXuat();
                    break;
                case 2:
                    dsdt.timKiemDienThoaiTen();
                    break;
                case 3:
                    System.out.print("Nhap ten dien thoai muon tim");
                    String tendt = Keyboard.scanner.nextLine();
                    DSDIENTHOAI dskq = dsdt.timKiemDienThoaiTheoTen(tendt);
                    if (dskq != null) {
                        for (DIENTHOAI dt : dskq.getDs()) {
                            dt.xuatDienThoai();
                        }
                    } else {
                        System.out.println("Khong tim thay ten dien thoai" + tendt);
                    }
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
                case 0:
                    break;
            }
        } while (value != 0);

    }
}
