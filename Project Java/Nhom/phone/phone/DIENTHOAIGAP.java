import java.util.Scanner;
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
    public void nhapDienThoai(Scanner sc)
    {
        super.nhapDienThoai(sc);
        System.out.print("Nhap co che gap: ");
        coCheGap=sc.nextLine();
        System.out.print("Nhap do ben ban le: ");
        doBenBanLe=Integer.parseInt(sc.nextLine());
    }
        @Override
    public void xuatDienThoai()
    {
        super.xuatDienThoai();
        System.out.println("Co che gap cua dien thoai: " + coCheGap);
        System.out.println("Do ben ban le: " + doBenBanLe + "lan");
    }
    public String getCoCheGap() {return coCheGap;}
    public void setCoCheGap(String coCheGap) {this.coCheGap=coCheGap;}
    public int getDoBenBanLe() {return doBenBanLe;}
    public void setDoBenBanLe(int doBenBanLe) {this.doBenBanLe=doBenBanLe;}
}
