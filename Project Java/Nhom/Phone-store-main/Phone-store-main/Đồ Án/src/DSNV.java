import java.util.Scanner;
import java.util.Arrays;
public class DSNV {
    Scanner sc = new Scanner(System.in);
    private int N = 0;
    private NV[] DS = new NV[0];
    public DSNV(){}
    public DSNV(NV[] DS)
    {
        this.DS = DS;
    }
    public DSNV(DSNV ds1)
    {
        DS = ds1.DS;
    }
    public void nhap()
    {

        DS = Arrays.copyOf(DS, ++N);
        DS[N-1] = new NV();
        DS[N-1].nhap();
    }
    public void xuat()
    {
        System.out.println("Danh sach sinh vien:");
        System.out.println("Ma nhan vien  |  Ho       |  Ten      |  Ngay Sinh     |   Luong      |   Chuc vu |");
        for(NV nv: DS)
            if (nv != null) {
                nv.xuat();
            }
    }
    public void xoaNV()
    {
            boolean found = false;
            String a = sc.nextLine();
            for(int i = 0;i<N;i++)
            {
                if(DS[i].getMaNV().equals(a))
                {
                    found = true;
                    for(int j = i;j<N-1;j++)
                    {
                        DS[j] = DS[j+1];
                    }
                }
                if(found == true)
                {
                    DS = Arrays.copyOf(DS, --N);
                    System.out.println("Da xoa Nhan Vien co ma "  + a);
                    return;
                }
            }
            System.out.println("Khong tim thay sinh vien co ma: " + a );
    }
}
