package Loai;

import input.Keyboard;
import main.MenuBase;
import main.Menuchinh;

public class MenuLoai extends MenuBase {
    public MenuLoai(Menuchinh main) {
        super(main);
    }

    public void Menu() {
        int value;
        do {
            System.out.println("========MENU=========================");
            System.out.println("1: Xem danh sach loai hang          |");
            System.out.println("2: Them loai hang                   |");
            System.out.println("3: Sua loai hang                    |");
            System.out.println("4: Xoa loai hang                    |");
            System.out.println("5: Menu tim kiem                    |");
            System.out.println("6: Thong ke so loai                 |");
            System.out.println("0: Thoat                            |");
            System.out.println("====================================");
            System.out.print("Nhap lua chon ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    main.getDsl().xuatDSLoai();
                    break;
                case 2:
                    main.getDsl().themLoai();
                    break;
                case 3:
                    System.out.println("Nhap ma loai hang can sua: ");
                    String masua = Keyboard.scanner.nextLine();
                    main.getDsl().suaLoai(masua);
                    break;
                case 4:
                    System.out.println("Nhap ma loai hang muon xoa: ");
                    String x = Keyboard.scanner.nextLine();
                    main.getDsl().xoaL(x);
                    break;
                case 5:
                    MenuTK();
                    break;
                case 6:
                    main.getDsl().thongkeSlg();
                    break;
                case 0:
                    break;
                    
            }
        } while (value != 0);

    }
    public void MenuTK(){
        int value;
        do{
            System.out.println("\n==================Menu========================");
            System.out.println("1: Tim kiem loai hang theo ma");
            System.out.println("2: Tim kiem loai hang theo ten");
            System.out.println("0: Thoat");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    main.getDsl().timKiemXuat();
                    break;
                case 2:
                    System.out.println("Nhap ten loai hang muon tim: ");
                    String tenl = Keyboard.scanner.nextLine();
                    DSLOAI dskq = main.getDsl().timKiemLHTheoTen(tenl);
                    if (dskq != null)
                        for (Loai l : dskq.getDs())
                            l.xuatLoai();
                    else {
                        System.out.println("Khong tim thay");
                    }
                    break;            
                default:
                    break;
                }
            }while(value!=0);
    }
}
