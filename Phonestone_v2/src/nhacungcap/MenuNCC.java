package nhacungcap;
import input.Keyboard;
import main.Menuchinh;
import main.MenuBase;
public class MenuNCC extends MenuBase {
    
    public MenuNCC(Menuchinh main){
        super(main);
    }
    @Override
    public void Menu()
    {
        int value;
        do
        {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Xem danh sach nha cung cap                   |");
            System.out.println("2. Them thong tin nha cung cap                  |");
            System.out.println("3. Sua thong tin nha cung cap                   |");
            System.out.println("4. Xoa thong tin nha cung cap                   |");
            System.out.println("5. Menu tim kiem                                |");
            System.out.println("6. Thong ke dia chi                             |");
            System.out.println("0. Thoat chuong trinh                           |");
            System.out.println("\n==================Menu========================");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            value = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (value)
            {
                case 1:
                    main.getDsncc().xuatDSNCC();
                    Keyboard.scanner.nextLine();
                    break;
                case 2:
                    main.getDsncc().themNCC();
                    break;
                case 3:
                    System.out.print("Nhap ma nha cung cap muon cap nhat: ");
                    String mancc = Keyboard.scanner.nextLine();
                    main.getDsncc().suaNCC(mancc);
                    break;
                case 4:
                    System.out.print("Nhap ma nha cung cap muon xoa: ");
                    String m=Keyboard.scanner.nextLine();
                    main.getDsncc().xoaNCC(m);
                    break;
                case 5:
                    MenuTK(main.getDsncc());
                    break;
                case 6:
                    main.getDsncc().ThongKesl();
                    Keyboard.scanner.nextLine();
                    break;
                case 0:
                    break;
                default: 
                    System.out.println("Nhap khong hop le.");
            } 
        }while (value != 0);
    }
    public void MenuTK(DSNCC dsncc){
        int value;
        do
        {
            System.out.println("\n==================Menu========================");
            System.out.println("1. Tim kiem nha cung cap theo ma");
            System.out.println("2. Tim kiem nha cung cap theo ten");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    String input = Keyboard.scanner.nextLine();
                    dsncc.timkiemNV2(input).xuat();
                    break;
                case 2:
                    System.out.print("Nhap ten can tim: ");
                    input = Keyboard.scanner.nextLine();
                    DSNCC ds2 = dsncc.timkiemNCCTen(input);
                    if (ds2 != null)
                        for (NCC kh: ds2.getDs())
                            kh.xuat();
                    else 
                        System.out.println("Khong tim thay");
                    break;  
                default:
                    System.out.println("Nhap khong hop le.");
                    break;
                case 0:
                    break;
            }
        }while(value !=0);

    }
}
