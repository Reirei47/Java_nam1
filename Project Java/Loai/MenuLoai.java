package loai;
import input.Keyboard;
public class MenuLoai {
    public static void main(String args[])
    {
        DSLOAI dsl = new DSLOAI();
        int value;
        do{
            System.out.println("========MENU========");
            System.out.println("1: Nhap danh sach loai hang");
            System.out.println("2: Xem danh sach loai hang");
            System.out.println("3: Them loai hang");
            System.out.println("4: Xoa loai hang");
            System.out.println("5: Sua loai hang");
            System.out.println("6: Tim kiem loai hang theo ma");
            System.out.println("7: Tim kiem loai hang theo ten");
            System.out.println("8: Tim kiem loai hang theo ten tra ve danh sach");
            System.out.print("Nhap lua chon ");
            value = Keyboard.nextIntSafe();
            switch(value)
            {
                case 1:
                    dsl.nhapDs();
                    break;
                case 2:
                    dsl.xuatDSLoai();
                    break;
                case 3:
                    dsl.themLoai();
                    break;
                case 4:
                    System.out.println("Nhap ma loai hang muon xoa: ");
                    String x = Keyboard.scanner.nextLine();
                    dsl.xoaL(x);
                    break;
                case 5:
                    System.out.println("Nhap ma loai hang can sua: ");
                    String masua = Keyboard.scanner.nextLine();
                    dsl.suaLoai(masua);
                    break;
                case 6:
                    dsl.timKiemXuat();
                    break;
                case 7:
                    dsl.timKiemLHTheoTen();
                    break;
                case 8: 
                    System.out.println("Nhap ten loai hang muon tim: ");
                    String tenl = Keyboard.scanner.nextLine();
                    DSLOAI dskq = dsl.timKiemLHTheoTen(tenl);
                    if(dskq != null)
                    for(Loai l : dskq.getDs())
                    l.xuatLoai();
                    else{
                        System.out.println("Khong tim thay");
                    }
                    break;
            }
        } while(value != 0);

    }
}
