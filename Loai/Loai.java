package loai;
import input.Keyboard;
public class Loai {
    private String ma;
    private String ten;
    private String ghichu;
    Loai() {
        this.ma="";
        this.ten="";
        this.ghichu="";
    }
    Loai(String ma, String ten, String ghichu)
    {
        this.ten=ten;
        this.ma=ma;
        this.ghichu=ghichu;
    }
    Loai(Loai l)
    {
        this.ma=l.ma;
        this.ten=l.ten;
        this.ghichu=l.ghichu;
    }
    void nhapLoai()
    {
        System.out.println("Nhap ma loai hang: ");
        ma = Keyboard.scanner.nextLine();
        System.out.println("Nhap ten loai: ");
        ten = Keyboard.scanner.nextLine();
        System.out.println("Nhap ghi chu: ");
        ghichu = Keyboard.scanner.nextLine();
    }
    void xuatLoai()
    {
        System.out.printf("%-10s %-25s %-25s\n",ma,ten,ghichu);
    }
    String getMaL() {return ma;}
    void setMaL(String ma) {this.ma=ma;}
    String getTenL() {return ten;}
    void setTenL(String ten) {this.ten=ten;}
    String getGCL() {return ghichu;}
    void setGCL(String ghichu) {this.ghichu=ghichu;}
    @Override
    public String toString()
    {
        return ma + "," + ten + "," + ghichu + ",";
    }
}
