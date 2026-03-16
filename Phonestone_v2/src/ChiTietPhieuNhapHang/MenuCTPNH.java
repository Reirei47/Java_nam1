package ChiTietPhieuNhapHang;
import input.Keyboard;
import main.MenuBase;
import main.Menuchinh;     
public class MenuCTPNH extends MenuBase {
    public MenuCTPNH(Menuchinh main){
        super(main);
    }
    public void Menu(){
        int value;
        do {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Xem danh sach chi tiet phieu nhap hanng      |");
            System.out.println("2. Them chi tiet cho phieu nhap hang            |");
            System.out.println("3. Them chi tiet phieu nhap hang                |");
            System.out.println("4. Xoa thong tin chi tiet phieu nhap hang       |");
            System.out.println("5. Sua thong tin chi tiet phieu nhap hang       |");
            System.out.println("6. Menu tim kiem                                |");
            System.out.println("0. Thoat                                        |");
            System.out.println("==================Menu========================");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            value = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (value) {
                case 1:
                    main.getDsctpnh().xuatDSCTPNH();
                    break;
                case 2:
                    System.out.println("Nhap ma phieu nhap hang: ");
                    String ma = Keyboard.scanner.nextLine();
                    do{
                        if(main.getDspnh().timKiemPNH(ma) == -1)
                            System.out.print("vui long nhap lai");
                            ma = Keyboard.scanner.nextLine();
                    }while(main.getDspnh().timKiemPNH(ma) == -1);
                    String masp = Keyboard.scanner.nextLine();
                        do{
                            if(main.getDsdienthoai().timKiemDienThoaiTheoMa(masp) == -1){
                                System.out.print("vui long nhap lai");
                                masp = Keyboard.scanner.nextLine();
                            }
                        }while(main.getDsdienthoai().timKiemDienThoaiTheoMa(masp) == -1);
                    System.out.print("Nhap so luong: ");
                        int solg = Keyboard.nextIntSafe();
                    System.out.print("Nhap don gia pnh: ");
                    double donGia = Keyboard.nextDoubleSafe();
                    main.getDsdienthoai().timKiemDienThoai(masp).setDonGia(donGia);
                    double TTien = donGia * solg;
                    main.getDsctpnh().themDSCTPNH(new CHITIETPNH(ma,masp,solg,donGia,TTien));
                    break;
                case 3:
                    main.getDsctpnh().themDSCTPNH();
                    break;
                case 4:
                    System.out.print("Nhap ma phieu nhap hang muon xoa: ");
                    String m = Keyboard.scanner.nextLine();
                    main.getDsctpnh().xoaCTPNH(m);
                    break;
                case 5:
                    System.out.print("Nhap ma phieu nhap hang muon cap nhat: ");
                     ma = Keyboard.scanner.nextLine();
                    System.out.print("Nhap ma san muon cap nhat: ");
                     masp = Keyboard.scanner.nextLine();
                    main.getDsctpnh().suaPNH(ma,masp);
                    break;
                case 6:
                    MenuTK(main.getDsctpnh());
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
