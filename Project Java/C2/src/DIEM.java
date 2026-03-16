import java.util.Scanner;
class DIEM {
    Scanner sc = new Scanner(System.in);
    private int x;
    private int y;
    public DIEM()
    {
        x = 0;
        y = 0;
    }
    public DIEM(int x,int y)
    {
        this.x = x;
        this.y = y;
    }
    public DIEM(DIEM d)
    {
        x =d.x; y = d.y;
    }
    public void nhap()
    {
        System.out.print("Nhap X: ");
        x = sc.nextInt();
        System.out.print("Nhap y: ");
        y = sc.nextInt();

    }
    public void xuat()
    {
        System.out.print(x + "\n");
        System.out.print(y + "\n");
    }
    public void dichuyen(int dx,int dy)
    {
        x+=dx;
        y+=dy;
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        DIEM d1 = new DIEM(); d1.xuat();
        DIEM d2 = new DIEM(7,9); d2.xuat();
        DIEM d3 = new DIEM(d2); d3.xuat();
        int u = sc.nextInt();
        int v = sc.nextInt();
        DIEM d4 = new DIEM(u,v); d4.xuat();
        sc.close();
        
    }
}
