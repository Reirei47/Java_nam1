package PhieuNhapHang;
import input.Keyboard;

import java.security.Key;
import java.util.Scanner;

public class MenuDSPNH {
    public static void main(String[] args) {
        DSPNH dspnh = new DSPNH();
        int value;
        do {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Nhap danh sach phieu nhap hang");
            System.out.println("2. Xem danh sach phieu nhap hang");
            System.out.println("3. Them phieu nhap hang");
            System.out.println("4. Xoa thong tin phieu nhap hang");
            System.out.println("5. Sua thong tin phieu nhap hang");
            System.out.println("6. Menu tim kiem");
            System.out.println("0. De thoat");
            value = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (value) {
                case 1:
                    dspnh.nhapDSPNH();
                    break;
                case 2:
                    dspnh.xuatDSPNH();
                    break;
                case 3:
                    dspnh.themPNH();
                    break;
                case 4:
                    System.out.print("Nhap ma phieu nhap hang muon xoa: ");
                    String m = Keyboard.scanner.nextLine();
                    dspnh.xoaPNH(m);
                    break;
                case 5:
                    System.out.print("Nhap ma phieu nhap hang muon cap nhat: ");
                    String mapnh = Keyboard.scanner.nextLine();
                    dspnh.suaPNH(mapnh);
                    break;
                case 6:
                    menuTimKiem(dspnh);
                    break;
                default:
                    System.out.println("Nhap khong hop le.");
            }
        }while(value != 0);
    }

    //mrnu con_tìm kiếm
    public static void menuTimKiem(DSPNH ds){
        int value;
        do{
            System.out.println("1. Tim kiem ma phieu nhap hang");
            System.out.println("2. Tim kiem nhan vien");
            System.out.println("3. Tim kiem nha cung cap");
            System.out.println("0. Quay lai");
            value = Keyboard.scanner.nextInt();
            switch (value){
                case 1:
                    System.out.println("Nhap ma ");
                    String maphieu = Keyboard.scanner.nextLine();
                    DSPNH pnh= ds.timKiemMaPNH(maphieu);
                    break;
                case 2:
                    System.out.println("Nhap ma ");
                    String manv = Keyboard.scanner.nextLine();
                    DSPNH nv = ds.timKiemMaNV(manv);
                    break;
                case 3:
                    System.out.println("Nhap ma ");
                    String mancc = Keyboard.scanner.nextLine();
                    DSPNH nhacc = ds.timKiemMaNCC(mancc);
                    break;
                case 0:
                    System.out.println("Quay lai menu chinh");
                    break;
                default:
                    System.out.println("Nhap so khong hop le");
            }
        }while(value != 0);
    }
}