import java.util.Scanner;
class Nguoi
{
    Scanner sc = new Scanner(System.in);
    String CCCD;
    String Ho;
    String Ten;
    int CanNang;
    String DanToc;
    public Nguoi(){}
    public Nguoi(String cCCD, String ho, String ten, int canNang, String danToc) {
        CCCD = cCCD;
        Ho = ho;
        Ten = ten;
        CanNang = canNang;
        DanToc = danToc;
    }
    public void add()
    {
        CCCD = sc.nextLine();
        Ho = sc.nextLine();
        Ten = sc.nextLine();
        CanNang = sc.nextInt();
        DanToc = sc.nextLine();
    }
    public void print()
    {
        System.out.println("CCCD:" + CCCD + " Ho:" + Ho + " Ten:" + Ten + " Can nang:" + CanNang + " Dan toc:" + DanToc);
    }
}
class Sinhvien extends Nguoi
{
    private String MSV;
    public Sinhvien(){}
    public Sinhvien(String cCCD, String ho, String ten, int canNang, String danToc, String Msv ){
        super(cCCD,ho,ten,canNang,danToc);
        MSV = Msv;
    }
    public void add()
    {
        super.add();
        MSV = sc.nextLine();
    }
    public void print()
    {
        super.print();
        System.out.println("MSV:" + MSV);
    }
}
public class TestSV {
    public static void main(String[] args) {
        Sinhvien sv1 = new Sinhvien();
        sv1.add();
        sv1.print();
    }
}
