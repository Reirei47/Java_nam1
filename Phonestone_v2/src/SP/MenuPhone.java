package SP;
import input.Keyboard;
import main.Menuchinh;
import main.MenuBase;
public class MenuPhone extends MenuBase   {
    public MenuPhone(Menuchinh main){
        super(main);
    }
    @Override
    public void Menu() {
        int value;
        do {
            System.out.println("\n==========MENU==========+++=======++======");
            System.out.println("1:Xem danh sach dien thoai                  |");
            System.out.println("2:Xem danh sach chi tiet dien thoai         |");
            System.out.println("3:Them dien thoai                           |");
            System.out.println("4:Sua dien thoai                            |");
            System.out.println("5:Xoa dien thoai                            |");
            System.out.println("6:Tim kiem                                  |");
            System.out.println("7:Thong ke loai hang                        |");
            System.out.println("0:Thoat                                     |");
            System.out.println("========================+++=======++======**");
            System.out.print("Nhap lua chon: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    main.getDsdienthoai().xuatDanhSach();
                    Keyboard.scanner.nextLine();
                    break;
                case 2:
                    main.getDsdienthoai().xuatDSCTSP();
                    Keyboard.scanner.nextLine();
                    break;
                case 3:
                    main.getDsdienthoai().themDT();
                    break;
                case 4:
                    Menufix(main.getDsdienthoai());
                case 5:
                    System.out.println("Nhap ma dien thoai xoa");
                    String maxoa = Keyboard.scanner.nextLine();
                    main.getDsdienthoai().xoaDT(maxoa);
                    break;
                case 6:
                    MenuTK(main.getDsdienthoai());
                    break;
                case 7:
                    main.getDsdienthoai().ThongKSlg();
                default:
                    System.out.println("Khong hop le");
                    break;
                case 0:
                    break;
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
    public void Menufix(DSDIENTHOAI dsdt){
        int value;
        do{
            System.out.println("\n=======MENU+++++++");
            System.out.println("1:Sua thong tin dien thoai");
            System.out.println("2:Sua thong tin chi tiet cua dien thoai");
            System.out.println("0:thoat");
            System.out.print("Nhap lua chon: ");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    System.out.print("Nhap ma dien thoai can sua");
                    String ma = Keyboard.scanner.nextLine();
                    dsdt.suaDienThoai(ma);
                    break;
                case 2:
                    System.out.print("Nhap ma dien thoai can sua");
                    ma = Keyboard.scanner.nextLine();
                    dsdt.suaCtsp(ma);
                    break;
                default:
                    System.out.println("khong hop le");
                    break;
            }
        }while(value!=0);
    }
}
