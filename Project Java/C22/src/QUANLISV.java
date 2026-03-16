import java.util.Scanner;
class QUANLISV
{
    Scanner sc = new Scanner(System.in);
    boolean turn = true;
    public void start()
    {
        DSSV a = new DSSV();
        a.nhapN();
        a.nhapSV_N();
        while(turn == true)
        {
            System.out.println("\n==========================MENU:=======================");
            System.out.println("1: Xuat tat ca danh sach sinh vien hien co ");
            System.out.println("2: Them sinh vien ");
            System.out.println("3: Tim kiem sinh vien theo ma ");
            System.out.println("4: Tim kiem sinh vien theo ho  ");
            System.out.println("5: Tim kiem sinh vien theo ten ");
            System.out.println("6: Xoa sinh vien theo ma ");
            System.out.println("7: Thong ke tong hop");
            int choose = sc.nextInt();
            sc.nextLine();
            switch (choose) {
                case 1:
                    System.out.println("Danh sach SV hien tai:");
                    a.xuatSV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("Them chi tiet sinh vien: ");
                    a.themSV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 3: 
                    System.out.println("Nhap ma sv can tim: ");
                    a.findSV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 4:
                    System.out.println("Nhap ho sv can tim: ");
                    System.out.println("Ket qua la: ");
                    a.findHO();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 5:
                    System.out.println("Nhap ten sv can tim: ");
                    System.out.println("Ket qua la: ");
                    a.findTEN();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 6:
                    System.out.println("Nhap ma sv can xoa: ");
                    a.xoaSV();
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
                case 7:
                    System.out.println("1: Thong ke theo gioi tinh: ");
                    System.out.println("2: Thong ke theo do tuoi: ");
                    int choose2 = sc.nextInt();
                    sc.nextLine();
                    switch (choose2) {
                        case 1:
                            a.thongkeGT();
                            System.out.println("An enter de tiep tuc");
                            sc.nextLine();
                            break;
                        case 2:
                            a.thongkeDOTUOI();
                            System.out.println("An enter de tiep tuc");
                            sc.nextLine();
                            break;
                        default:
                            sc.nextLine();
                            System.out.println("An enter de tiep tuc");
                            break;
                    }
                    break;
                default:
                    System.out.println("An enter de tiep tuc");
                    sc.nextLine();
                    break;
            }
        }
    }
}