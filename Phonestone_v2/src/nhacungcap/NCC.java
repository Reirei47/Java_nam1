package nhacungcap;
import input.*;
public class NCC implements IThongTin {
    private String maNCC;
    private String ten;
    private String diachi;
    private String sdt;
//
    public NCC(){
        maNCC=null;
        ten=null;
        diachi=null;
        sdt=null;
    }

    public NCC(String maNCC, String ten, String diachi, String sdt){
        this.maNCC=maNCC;
        this.ten=ten;
        this.diachi=diachi;
        this.sdt=sdt;
    }

    public NCC(NCC ncc1){
        this.maNCC=ncc1.maNCC;
        this.ten=ncc1.ten;
        this.diachi=ncc1.diachi;
        this.sdt=ncc1.sdt;
    }
    @Override
    public void nhap(){
        System.out.println("Nhap thong tin nha cung cap: ");
        System.out.print("Nhap ma nha cung cap: ");
        maNCC=Keyboard.scanner.nextLine();
        System.out.print("Nhap ten nha cung cap: ");
        ten=Keyboard.scanner.nextLine();
        System.out.print("Nhap dia chi: ");
        diachi=Keyboard.scanner.nextLine();
        System.out.print("Nhap so dien thoai: ");
        sdt=Keyboard.scanner.nextLine();
    }
    @Override
    public void xuat(){
        System.out.printf("%-18s %-30s %-20s %-25s\n", maNCC,ten,diachi,sdt);
    }

    public String getMaNCC() {
        return maNCC;
    }
    public String getTen() {
        return ten;
    }
    public String getDiachi() {
        return diachi;
    }
    public String getSdt() {
        return sdt;
    }
    public void setMaNCC(String maNCC) {
        this.maNCC = maNCC;
    }
    public void setTen(String ten) {
        this.ten = ten;
    }
    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }
    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    @Override
    public String toString() {
        return maNCC + "," + ten + "," + diachi + "," + sdt;
    }
    
}



