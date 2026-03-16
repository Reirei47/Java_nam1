import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
public class SV {
    private String Ma;
    private String Ho;
    private String Ten;
    private String Ngaysinh;
    private String GT;
    public SV(){}
    public SV(String ma, String ho, String ten, String ngaysinh, String gT) {
        Ma = ma;
        Ho = ho;
        Ten = ten;
        Ngaysinh = ngaysinh;
        GT = gT;
    }
    public SV(SV a) {
        Ma = a.getMa();
        Ho = a.getHo();
        Ten = a.getTen();
        Ngaysinh = a.getNgaysinh();
        GT = a.getGT();
    }
    
    public String getMa() {
        return Ma;
    }
    public void setMa(String ma) {
        Ma = ma;
    }
    public String getHo() {
        return Ho;
    }
    public void setHo(String ho) {
        Ho = ho;
    }
    public String getTen() {
        return Ten;
    }
    public void setTen(String ten) {
        Ten = ten;
    }
    public String getNgaysinh() {
        return Ngaysinh;
    }
    public void setNgaysinh(String ngaysinh) {
        Ngaysinh = ngaysinh;
    }
    public String getGT() {
        return GT;
    }
    public void setGT(String gT) {
        GT = gT;
    };
    public int getAGE() {
        DateTimeFormatter fm = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        // ep kieu NgaySinh theo Formatter dd/MM/yyyy
        LocalDate ngaySinh = LocalDate.parse(Ngaysinh, fm);

        // lay ngay hien tai
        LocalDate today = LocalDate.now();

        // lenh tinh khoang cach theo lich cua hai mot thoi gian, va chi lay nam
        int tuoi = Period.between(ngaySinh, today).getYears();
        return tuoi;
    }
    public void nhap(){
        System.out.print("Nhap Ma:");
        Ma = Keyboard.sc.nextLine();
        System.out.print("Nhap Ho:");
        Ho = Keyboard.sc.nextLine();
        System.out.print("Nhap Ten:");
        Ten = Keyboard.sc.nextLine();
        System.out.print("Nhap Ngay sinh:");
        Ngaysinh = Keyboard.sc.nextLine();
        System.out.print("Nhap GT:");
        GT = Keyboard.sc.nextLine();
    }
    public void xuat()
    {
        System.out.printf("%-15s %-15s %-15s %-15s %-15s", Ma,Ho,Ten,Ngaysinh,GT);
    }
    public void xuat(boolean full)
    {
        System.out.printf("%-15s %-15s %-15s %-15s %-15s", Ma,Ho,Ten,Ngaysinh,GT);
    }
    public void xuat1()
    {
        System.out.printf("%-15s %-15s %-15s %-15s %-15s\n",
                    "MASV", "Ho", "Ten", "Ngay sinh", "GT");
        System.out.printf("%-15s %-15s %-15s %-15s %-15s", Ma,Ho,Ten,Ngaysinh,GT);
    }

}
