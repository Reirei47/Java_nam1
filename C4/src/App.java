public class App {
    public static void main(String[] args) throws Exception {
        DSSV sv = new DSSV();
        int value;
        do{
            System.out.println("\n==========MENU==========");
            System.out.println("1:Nhap danh sach sinh vien ()");
            System.out.println("2:Xem danh sach sinh vien");
            System.out.println("3:Them sinh vien");
            System.out.println("4:Xuat sinh vien");
            System.out.print("Nhap lua chon");
            value = Keyboard.nextIntSafe();
            switch (value) {
                case 1:
                    sv.NhapNPT();
                    break;
                case 2:
                    sv.xuatSV();
                    break;
                case 3:
                    sv.themSV();
                    break;
                case 4:
                    sv.xuatSV1();
                    break;
                default: System.out.println("Khong hop le");
                    break;
            }
        } while(value != 9);;
    }
}
