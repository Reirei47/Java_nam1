import java.util.Scanner;
class HinhChuNhat {
    private float dai;
    private float rong;
    public HinhChuNhat()
    {
        dai = 0;
        rong = 0;
    }
    public HinhChuNhat(float x,float y)
    {
        dai = x;
        rong = y;
    }
    public HinhChuNhat(HinhChuNhat d2)
    {
        dai = d2.dai;
        rong = d2.rong;
    }
    public void nhap()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nNhap dai");
        dai = sc.nextInt();
        System.out.print("\nNhap rong");
        rong = sc.nextInt();
        sc.close();
    }
    public void xuat()
    {
        System.out.print("\n Hinh chu nhat dai: " + dai + " rong :" + rong + " chu vi :" + chuvi() + " dien tich :" + dientich());
    }
    public float chuvi()
    {
        return (dai+rong)*2;
    }
    public float dientich()
    {
        return dai*rong;
    }   
}
public class TestHCN
{
    public static void main(String[] args)
    {
        HinhChuNhat hcn1 = new HinhChuNhat(); hcn1.xuat();
        HinhChuNhat hcn2 = new HinhChuNhat(5, 4); hcn2.xuat();
        HinhChuNhat hcn3 = new HinhChuNhat(hcn2); hcn3.xuat();

    }
}
