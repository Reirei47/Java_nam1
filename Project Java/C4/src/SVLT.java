public class SVLT extends SV {
    private String Ttinh;
    private String NamTN;
    private String NganhCD;

    public SVLT() {
    }

    public SVLT(String ma, String ho, String ten, String ngaysinh, String gT, String ttinh, String namTN,
            String nganhCD) {
        super(ma, ho, ten, ngaysinh, gT);
        Ttinh = ttinh;
        NamTN = namTN;
        NganhCD = nganhCD;
    }

    public SVLT(SVLT b) {
        super(b.getMa(), b.getHo(), b.getTen(), b.getNgaysinh(), b.getGT());
        Ttinh = b.Ttinh;
        NamTN = b.NamTN;
        NganhCD = b.NganhCD;
    }

    public String getTtinh() {
        return Ttinh;
    }

    public void setTtinh(String ttinh) {
        Ttinh = ttinh;
    }

    public String getNamTN() {
        return NamTN;
    }

    public void setNamTN(String namTN) {
        NamTN = namTN;
    }

    public String getNganhCD() {
        return NganhCD;
    }

    public void setNganhCD(String nganhCD) {
        NganhCD = nganhCD;
    }

    @Override
    public void nhap() {
        super.nhap();
        System.out.print("Nhap thuoc tinh cho sinh vien: ");
        Ttinh = Keyboard.sc.nextLine();
        System.out.print("Nhap nam tot nghiep cao dang: ");
        NamTN = Keyboard.sc.nextLine();
        System.out.print("Nhap nganh hoc cao dang: ");
        NganhCD = Keyboard.sc.nextLine();
    }

    @Override
    public void xuat() {
        xuat(false);
    }

    public void xuat(boolean full) {
        super.xuat();
        if (full) {
            System.out.printf("%-15s %-15s %-15s\n", Ttinh, NamTN, NganhCD);
        } else
            System.out.println();
    }
    @Override
    public void xuat1(){
        System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s %-15s %-15s \n",
                    "MASV", "Ho", "Ten", "Ngay sinh", "GT", "Thuoc Tinh", "Nam tot nghiep", "Nganh CD"); 
                    super.xuat();
                    System.out.printf("%-15s %-15s %-15s\n", Ttinh, NamTN, NganhCD);
    }

}
