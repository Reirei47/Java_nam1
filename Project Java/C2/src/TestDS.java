import java.util.Scanner;
class DS
{
    Scanner sc = new Scanner(System.in);
    private String MAHV;
    private String Ho;
    private String Ten;
    private String Lop;
    private int diem1;
    private int diem2;
    private int diem3;
    public DS(String x,String y,String z, String t, int a, int b, int c)
    {
        MAHV = x;
        Ho = y;
        Ten = z;
        Lop = t;
        diem1 = a;
        diem2 = b;
        diem3 = c;   
    }
    
    public DS()
    {
        diem1 = 0;
        diem2 = 0;
        diem3 = 0;
    }
    public DS(DS a)
    {
        MAHV = a.MAHV;
        Ho = a.Ho;
        Ten = a.Ten;
        Lop = a.Lop;
        diem1 = a.diem1;
        diem2 = a.diem2;
        diem3 = a.diem3;  
    }
    
    public void nhap()
    {
        System.out.print("Nhap MSHV: ");
        MAHV = sc.nextLine();
        System.out.print("Nhap Ho: ");
        Ho = sc.nextLine();
        System.out.print("Nhap Ten: ");
        Ten = sc.nextLine();
        System.out.print("Nhap Lop: ");
        Lop = sc.nextLine();
        System.out.print("Nhap diem mon 1, 2 va 3: ");
        diem1 = sc.nextInt();
        diem2 = sc.nextInt();
        diem3 = sc.nextInt();
    }
    public void xuat()
    {
        System.out.println(MAHV + "\n" + Ho +"\n" + Ten + "\n" + Lop);
        System.out.println("Diem mon 1: " + diem1);
        System.out.println("Diem mon 2: " + diem2);
        System.out.println("Diem mon 3: " + diem3);
        System.out.println("Diem TB " + TB());
    }
    public double TB()
    {
        return ((diem1 + diem2 + diem3) / 3 ) * 1.0;
    }
    public void xeploai()
    {
        double tb = TB();
        if(tb>=0 && tb<4)
        System.out.println("Xep loai kem");
        if(tb>=4&&tb<5.5) 
        System.out.println("Xep loai yeu");
        if(tb>=5.5&&tb<7)
        System.out.println("Xep loai trung binh");
        if(tb>=7&&tb<8.5)
        System.out.println("Xep loai kha");
        if(tb>=8.5)
        System.out.println("Xep loai gioi");
    }
    public String getMAHV()
    {
        return MAHV;
    }
    public String getHO()
    {
        return Ho;
    }
    public String getTEN()
    {   
        return Ten;
    }
    public String getLOP()
    {
        return Lop;
    }
    public int getDIEM1()
    {
        return diem1;
    }
    public int getDIEM2()
    {
        return diem2;
    }
    public int getDIEM3()
    {
        return diem3;
    }
    public void setMAHV(String temp)
    {
        MAHV = temp;
    }
    public void setHO(String temp)
    {
        Ho = temp;
    }
    public void setTEN(String temp)
    {
        Ten = temp;
    }
    public void setLOP(String temp)
    {
        Lop = temp;
    }
    public void setDIEM1(int x)
    {
        diem1 = x;
    }
    public void setDIEM2(int x)
    {
        diem2 = x;
    }
    public void setDIEM3(int x)
    {
        diem3 = x;
    }
}
public class TestDS
{
    public static void main(String[] args)
    {
        DS ds1 = new DS(); ds1.nhap(); ds1.xuat(); ds1.xeploai();
        DS ds2 = new DS("3213243","Truong Vo","Ki","DCT12",10,4,3);ds2.xuat(); ds2.xeploai();
        DS ds3 = new DS(ds2);ds3.xuat(); ds3.xeploai(); 
    }
}   