import java.util.Scanner;
public class DIENTHOAI
{
    private String maDT;
    private String tenDT;
    private int soLuong;
    private float donGia;
    private String donViTinh;
    public DIENTHOAI()
    {
        this.maDT="";
        this.tenDT="";
        this.soLuong=0;
        this.donGia=0;
        this.donViTinh="";
    }
    public DIENTHOAI(String maDT, String tenDT, int soLuong, float donGia, String donViTinh)
    {
        this.maDT=maDT;
        this.tenDT=tenDT;
        this.soLuong=soLuong;
        this.donGia=donGia;
        this.donViTinh=donViTinh;
    }
    public DIENTHOAI(DIENTHOAI dt)
    {
        this.maDT=dt.maDT;
        this.tenDT=dt.tenDT;
        this.soLuong=dt.soLuong;
        this.donGia=dt.donGia;
        this.donViTinh=dt.donViTinh;
    }
    public void nhapDienThoai(Scanner sc)
    {
        System.out.print("Nhap ma dien thoai:");
        maDT = sc.nextLine();
        System.out.print("Nhap ten dien thoai:");
        tenDT = sc.nextLine();
        System.out.print("Nhap so luong:");
        soLuong = sc.nextInt();
        System.out.print("Nhap don gia dien thoai:");
        donGia = sc.nextFloat();
        sc.nextLine();
        System.out.print("Nhap don vi tinh:");
        donViTinh = sc.nextLine();
    }
    public void xuatDienThoai()
    {
        System.out.println("Ma dien thoai: " + maDT);
        System.out.println("Ten dien thoai: " + tenDT);
        System.out.println("So luong: " + soLuong);
        System.out.println("Don gia dien thoai: " + donGia);
        System.out.println("Don vi tinh: " + donViTinh);
    }
    public String getMaDT() {return maDT;}
    public void setMaDT(String maDT) {this.maDT=maDT;}
    public String getTenDT() {return tenDT;}
    public void setTenDT(String tenDT) {this.tenDT=tenDT;}
    public int getSoLuong() {return soLuong;}
    public void setSoLuong(int soLuong) {this.soLuong=soLuong;}
    public float getDonGia() {return donGia;}
    public void setDonGia(float donGia) {this.donGia=donGia;}
    public String getDonViTinh() {return donViTinh;}
    public void setDonViTinh(String donViTinh) {this.donViTinh=donViTinh;}
}