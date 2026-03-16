package SP;
import input.Keyboard;
public class DIENTHOAIGAP extends DIENTHOAI{
    private String coCheGap;
    private int doBenBanLe;
    public DIENTHOAIGAP()
    {
        super();
        coCheGap="";
        doBenBanLe=0;
    }
    public DIENTHOAIGAP(String maDT, String tenDT, int soLuong, float donGia, String donViTinh, String coCheGap, int doBenBanLe)
    {
        super(maDT,tenDT,soLuong,donGia,donViTinh);
        this.coCheGap=coCheGap;
        this.doBenBanLe=doBenBanLe;
    }
    public DIENTHOAIGAP(DIENTHOAIGAP dtg)
    {
        super(dtg);
        this.coCheGap=dtg.coCheGap;
        this.doBenBanLe=dtg.doBenBanLe;
    }
        @Override
    public void nhapDienThoai()
    {
        super.nhapDienThoai();
        System.out.print("Nhap co che gap: ");
        coCheGap=Keyboard.scanner.nextLine();
        System.out.print("Nhap do ben ban le: ");
        doBenBanLe=Keyboard.nextIntSafe();
    }
        @Override
    public void xuatDienThoai()
    {
        System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s %-15s\n", "Ma Dien Thoai","Ten dien thoai","So luong","Don gia",
        "Don vi tinh","Co che gap","Do ben ban le");
        super.xuatDienThoai();
        System.out.printf("%-15s %-15s\n"," " + coCheGap," " + doBenBanLe);
        
    }
    public String getCoCheGap() {return coCheGap;}
    public void setCoCheGap(String coCheGap) {this.coCheGap=coCheGap;}
    public int getDoBenBanLe() {return doBenBanLe;}
    public void setDoBenBanLe(int doBenBanLe) {this.doBenBanLe=doBenBanLe;}
}
