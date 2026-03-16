package PhieuNhapHang;
import input.Keyboard;
import main.Menuchinh;
public class MenuDSPNH extends Menuchinh {
    public void Menu(){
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
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    getDspnh().nhapDSPNH(getDsnv(), getDsncc());
                    break;
                case 2:
                    getDspnh().xuatDSPNH();
                    break;
                case 3:
                    getDspnh().themPNH(getDsnv(), getDsncc(), getDsctpnh(), getDsdienthoai());
                    break;
                case 4:
                    System.out.print("Nhap ma phieu nhap hang muon xoa: ");
                    String m = Keyboard.scanner.nextLine();
                    getDspnh().xoaPNH(m);
                    break;
                case 5:
                    System.out.print("Nhap ma phieu nhap hang muon cap nhat: ");
                    String mapnh = Keyboard.scanner.nextLine();
                    getDspnh().suaPNH(mapnh);
                    break;
                case 6:
                    menuTimKiem(getDspnh());
                    break;
                case 0: break;
                default:
                    System.out.println("Nhap khong hop le.");
            }
        }while(value != 0);
    }
    //mrnu con_tìm kiếm
    public void menuTimKiem(DSPNH dspnh){
        int value;
        do{
            System.out.println("1. Tim kiem ma phieu nhap hang");
            System.out.println("2. Tim kiem nhan vien");
            System.out.println("3. Tim kiem nha cung cap");
            System.out.println("0. Quay lai");
            value = Keyboard.scanner.nextInt();
            switch (value){
                case 1:
                    Keyboard.scanner.nextLine(); // Dọn bộ đệm sau khi nhập số
                    System.out.print("Nhap ma phieu nhap hang can tim: ");
                    String maphieu = Keyboard.scanner.nextLine(); // Nhập mã phiếu

                    PNH pnh = dspnh.timKiemMaPNH(maphieu); // Trả về 1 phiếu cụ thể

                    if (pnh != null) { // Nếu tìm thấy
                        System.out.println("Da tim thay phieu nhap hang:");
                        pnh.xuat(); // Gọi hàm xuất để hiển thị
                    } else {
                        System.out.println("Khong tim thay phieu nhap hang co ma: " + maphieu);
                    }
                    break;

                case 2:
                    System.out.println("Nhap ma ");
                    String manv = Keyboard.scanner.nextLine();
                    DSPNH nhanvien = dspnh.timKiemMaNV(manv);
                    if(nhanvien != null){
                        System.out.println("Da tim thay");
                        nhanvien.xuatDSPNH();
                    }else {
                        System.out.println("Khong tim nhan vien co ma " + manv);
                    }
                    break;
                case 3:
                    System.out.println("Nhap ma ");
                    String mancc = Keyboard.scanner.nextLine();
                    DSPNH nhacc = dspnh.timKiemMaNCC(mancc);
                    if(nhacc != null){
                        System.out.println("Da tim thay ");
                        nhacc.xuatDSPNH();
                    }else{
                        System.out.println("Khong tim thay nha cung cap co ma " + mancc);
                    }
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