import java.util.Scanner;
public class NV
{
    Scanner sc = new Scanner(System.in);
    private String MaNV;
    private String Ho;
    private String Ten;
    private String NgaySinh;
    private String Luong;
    private String Chucvu;
    public NV(){}
    public NV(String MaNV,String Ho, String Ten, String NgaySinh, String Luong, String Chucvu)
    {
        this.MaNV = MaNV;
        this.Ho = Ho;
        this.Ten = Ten;
        this.NgaySinh = NgaySinh;
        this.Luong = Luong;
        this.Chucvu = Chucvu;
    }
    public NV(NV nv1)
    {
        MaNV =nv1.MaNV;
        Ho = nv1.Ho;
        Ten = nv1.Ten;
        NgaySinh = nv1.NgaySinh;
        Luong = nv1.Luong;
        Chucvu = nv1.Chucvu;
    }
    public void nhap()
    {
        System.out.print("Nhap Ma nhan vien: ");
        MaNV = sc.nextLine();
        System.out.print("Nhap Ho: ");
        Ho = sc.nextLine();
        System.out.print("Nhap Ten: ");
        Ten = sc.nextLine();
        System.out.print("Nhap Ngay sinh: ");
        NgaySinh = sc.nextLine();
        System.out.print("Nhap Luong: ");
        Luong = sc.nextLine();
        System.out.print("Nhap Chuc vu: ");
        Chucvu = sc.nextLine();
    }
    public void xuat()
    {
        System.out.println(MaNV +"        " + Ho+ "   " + Ten +"         " + NgaySinh + "    " + Luong +      "   " + Chucvu);;
    }
    public void setMaNV(String maNV) {
        MaNV = maNV;
    }
    public void setHo(String ho) {
        Ho = ho;
    }
    public void setTen(String ten) {
        Ten = ten;
    }
    public void setNgaySinh(String ngaySinh) {
        NgaySinh = ngaySinh;
    }
    public void setLuong(String luong) {
        Luong = luong;
    }
    public void setChucvu(String chucvu) {
        Chucvu = chucvu;
    }
    public String getMaNV() {
        return MaNV;
    }
    public String getHo() {
        return Ho;
    }
    public String getTen() {
        return Ten;
    }
    public String getNgaySinh() {
        return NgaySinh;
    }
    public String getLuong() {
        return Luong;
    }
    public String getChucvu() {
        return Chucvu;
    }
}