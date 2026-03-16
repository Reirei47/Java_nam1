package ChiTietPhieuNhapHang;
import input.Keyboard;
import main.Menuchinh;     
public class MenuCTPNH extends Menuchinh {
    public void Menu(){
        int value;
        do {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Nhap danh sach chi tiet phieu nhap hang");
            System.out.println("2. Xem danh sach chi tiet phieu nhap hang");
            System.out.println("3. Them chi tiet phieu nhap hang");
            System.out.println("4. Xoa thong tin chi tiet phieu nhap hang");
            System.out.println("5. Sua thong tin chi tiet phieu nhap hang");
            System.out.println("6. Menu tim kiem");
            System.out.println("0. Thoat");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            value = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (value) {
                case 1:
                    getDsctpnh().nhapDSCTPNH(getDsdienthoai());
                    break;
                case 2:
                    getDsctpnh().xuatDSCTPNH();
                    break;
                case 3:
                    getDsctpnh().themDSCTPNH();
                    break;
                case 4:
                    System.out.print("Nhap ma phieu nhap hang muon xoa: ");
                    String m = Keyboard.scanner.nextLine();
                    getDsctpnh().xoaCTPNH(m);
                    break;
                case 5:
                    System.out.print("Nhap ma phieu nhap hang muon cap nhat: ");
                    String ma = Keyboard.scanner.nextLine();
                    System.out.print("Nhap ma san muon cap nhat: ");
                    String masp = Keyboard.scanner.nextLine();
                    getDsctpnh().suaPNH(ma,masp);
                    break;
                case 6:
                    MenuTK(getDsctpnh());
                    break;
                default:
                    System.out.println("Nhap khong hop le.");
            }
        }while(value != 0);
    }
    public void MenuTK(DSCHITIETPNH dsctpnh) {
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
                    DSCHITIETPNH hd1 = dsctpnh.timKiemMaPNH(mahd1);
                    if (hd1 != null)
                        hd1.xuatDSCTPNH();
                    else
                        System.out.println("Khong tim thay");
                    break;
                case 2:
                    System.out.println("Nhap ma san pham muon tim: ");
                    String masp1 = Keyboard.scanner.nextLine();
                    DSCHITIETPNH ds2 = dsctpnh.timkiemPNHMSP(masp1);
                    if (ds2 != null)
                        ds2.xuatDSCTPNH();
                    else
                        System.out.println("Khong tim thay");
                    break;
                case 3:
                    System.out.println("Nhap so luong muon tim: ");
                    int slg = Keyboard.nextIntSafe();
                    DSCHITIETPNH ds1 = dsctpnh.timkiemPNHMSP(slg);
                    if (ds1 != null)
                        ds1.xuatDSCTPNH();
                    else
                        System.out.println("Khong tim thay");
                    break;
                default:
                    break;
            }
        } while (a != 0);
    }
}
