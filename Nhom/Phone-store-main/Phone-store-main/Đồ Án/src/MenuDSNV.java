import java.util.Scanner;

public class MenuDSNV {
    Scanner sc = new Scanner(System.in);
    boolean turn_on = true;
    public MenuDSNV(){};
    public MenuDSNV(boolean turn_on)
    {
        this.turn_on = turn_on;
    }
    public MenuDSNV(MenuDSNV mn)
    {
        turn_on = mn.turn_on;
    }
    public void start()
    {
        DSNV ds = new DSNV();
        while(turn_on == true)
        {
            System.out.println("\n#####################*Menu*#########################");
            System.out.println("1:Xuat tat ca danh sach nhan vien hien co");
            System.out.println("2:Them nhan vien");
            System.out.println("3:Xoa nhan vien theo ma");
            System.out.println("an ki tu khac de thoat");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    ds.xuat();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("Them chi tiet nhan vien");
                    ds.nhap();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 3:
                    System.out.print("Nhap ma nhan vien can xoa: ");
                    ds.xoaNV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                default:
                    turn_on = false;
                    break;
            }
        }
    }
}
