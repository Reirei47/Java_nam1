import java.util.Scanner;
class HinhTron
{
    Scanner sc = new Scanner(System.in);
    float R;
    public HinhTron()
    {
        R = 0;
    }
    public HinhTron(int R)
    {
        this.R = R;
    }
    public HinhTron(HinhTron d2)
    {
        R = d2.R;
    }
    public void nhap()
    {
        R = sc.nextFloat();
    }
    public void xuat()
    {
        System.out.println("Ban kinh: " + R + " Chu vi: " + chuvi() + " Dien tich: " + dientich());
    }
    public float chuvi()
    {
        return R*2*3.14f;
    }
    public float dientich()
    {
        return R*R*3.14f;
    }
}
public class TestHT
{
    public static void main(String[] args)
    {
        HinhTron ht1 = new HinhTron(); ht1.xuat();
        HinhTron ht2 = new HinhTron(6); ht2.xuat();
        HinhTron ht3 = new HinhTron(ht2); ht3.xuat();
    }
}


