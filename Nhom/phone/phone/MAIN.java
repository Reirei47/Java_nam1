import java.util.Scanner;

public class MAIN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSDIENTHOAI ds = new DSDIENTHOAI();
        int choice;

        do {
            System.out.println("\n===== MENU QUAN LY DIEN THOAI =====");
            System.out.println("1. Nhap danh sach dien thoai");
            System.out.println("2. Xuat danh sach");
            System.out.println("3. Tim kiem theo ma");
            System.out.println("4. Sua thong tin");
            System.out.println("5. Xoa san pham");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("Nhap so luong san pham: ");
                    int n = Integer.parseInt(sc.nextLine());
                    ds.nhapDSDIENTHOAI(sc, n);
                    break;
                case 2:
                    ds.xuatDanhSach();
                    break;
                case 3:
                    System.out.print("Nhap ma san pham can tim: ");
                    String maTim = sc.nextLine();
                    DIENTHOAI spTim = ds.timKiemDienThoaiTheoMa(maTim);
                    if (spTim != null) {
                        System.out.println("San pham tim thay:");
                        spTim.xuatDienThoai();
                    } else {
                        System.out.println("Khong tim thay san pham");
                    }
                    break;
                case 4:
                    System.out.print("Nhap ma san pham can sua: ");
                    String maSua = sc.nextLine();
                    ds.suaDienThoai(maSua, sc);
                    break;
                case 5:
                    System.out.print("Nhap ma san pham can xoa: ");
                    String maXoa = sc.nextLine();
                    ds.xoaDienThoaiTheoMa(maXoa);
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 0);

        sc.close();
    }
}