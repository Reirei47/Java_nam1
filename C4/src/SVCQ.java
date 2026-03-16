public class SVCQ extends SV {
    private int DRL;

    public SVCQ() {
    }

    public SVCQ(String ma, String ho, String ten, String ngaysinh, String gT, int dRL) {
        super(ma, ho, ten, ngaysinh, gT);
        DRL = dRL;
    }

    public SVCQ(SVCQ b) {
        super(b.getMa(), b.getHo(), b.getTen(), b.getNgaysinh(), b.getGT());
        DRL = b.DRL;
    }

    public int getDRL() {
        return DRL;
    }

    public void setDRL(int dRL) {
        DRL = dRL;
    }

    @Override
    public void xuat() {
        xuat(false); // mặc định: không in phần mở rộng
    }
    public void xuat(boolean full) {
        super.xuat();
        if (full) {
            System.out.printf("%-15s\n", DRL);
        }else
        System.out.println();
    }
    @Override
    public void xuat1() {
        System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s\n",
                    "MASV", "Ho", "Ten", "Ngay sinh", "GT", "Diem ren luyen");
                    super.xuat();
                    System.out.printf("%-15s\n", DRL);
    }

    @Override
    public void nhap() {
        super.nhap();
        System.out.print("Nhap diem ren luyen: ");
        DRL = Keyboard.nextIntSafe();
    }

}
