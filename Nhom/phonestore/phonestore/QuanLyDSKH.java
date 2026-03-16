package phonestore;
import java.util.*;
public class QuanLyDSKH
{
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args)
    {
        DSKH dskh = new DSKH();
        int value;
        do
        {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Nhap danh sach khach hang");
            System.out.println("2. Xem danh sach khach hang");
            System.out.println("3. Them thong tin khach hang");
            System.out.println("4. Xoa thong tin khach hang");
            System.out.println("5. Sua thong tin khach hang");
            System.out.println("6. Tim kiem khach hang theo mskh");
            System.out.println("7. Tim kiem khach hang theo ho");
            System.out.println("8. Tim kiem khach hang theo ho tra ve danh sach");
            System.out.println("9. Tim kiem khach hang theo ten");
            System.out.println("10.Tim kiem khach hang theo ten tra ve danh sach");
            System.out.println("11. Thoat chuong trinh");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            value = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (value)
            {
                case 1:
                    dskh.nhapDSKH();
                    break;
                case 2:
                    dskh.xuatDSKH();
                    break;
                case 3:   
                    dskh.themKH();
                    break;
                case 4:
                    System.out.print("Nhap ma khach hang muon xoa: ");
                    String m=Keyboard.scanner.nextLine();
                    dskh.xoaKH(m);
                    break;
                case 5:
                    System.out.print("Nhap ma khach hang muon cap nhat: ");
                    String makh = Keyboard.scanner.nextLine();
                    dskh.suaKH(makh);
                    break;
                case 6:
                    dskh.timKiemXuat();
                    break;
                case 7:
                    dskh.timKiemKHHo();
                    break;
                case 8:
                    System.out.print("Nhap ho can tim: ");
                    String input = Keyboard.scanner.nextLine();
                    DSKH ds2 = dskh.timKiemKHHo(input);
                    if (ds2 != null)
                        for (KhachHang kh: ds2.getDSKH())
                            kh.xuat();
                    else 
                        System.out.println("Khong tim thay");
                    break;
                case 9: 
                    dskh.timKiemKHTen();
                    break;
                case 10:
                    System.out.print("Nhap ten muon tim: ");
                    input = Keyboard.scanner.nextLine();
                    DSKH dskq = dskh.timKiemKHTen(input);
                    if (dskq != null)
                        for(KhachHang kh: dskq.getDSKH())
                            kh.xuat();
                    else
                        System.out.println("Khong tim thay.");
                    break;      
                case 11:
                    break;
                default: 
                    System.out.println("Nhap khong hop le.");
            } 
        }while (value != 11);
    }
}
   