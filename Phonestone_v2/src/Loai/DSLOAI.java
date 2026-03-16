package Loai;
import input.Keyboard;
import java.util.*;
import java.io.*;
public class DSLOAI {
    private Loai[] ds;
    private int n;
    private static int slg = 0;
    public DSLOAI()
    {
        ds = new Loai[0];
        n = 0;
    }
    public DSLOAI(Loai[] ds1, int n)
    {
        this.ds=Arrays.copyOf(ds1, n);
        this.n=n;
    }
    public DSLOAI(DSLOAI ds2)
    {
        this.ds=Arrays.copyOf(ds2.ds,ds2.n);
        this.n=ds2.n;
    }
    public int getN() {return n;}
    public void setN(int n) {this.n=n;}
    public Loai[] getDs() {return ds;}
    public void setDs(Loai[] ds) 
    {
        this.ds=ds;
        this.n=ds.length;
    }
    public void nhapDs()
    {
        System.out.println("Nhap so luong loai hang muon nhap: ");
        int temp = Keyboard.nextIntSafe();
        ds = Arrays.copyOf(ds,n + temp);
        System.out.println("Nhap danh sanh loai hang: ");
        for (int i = 0; i < n + temp; i++) 
        {
            ds[i] = new Loai();
            System.out.println("--------------------------");
            System.out.printf("Nhap loai hang:%d:\n ", i + 1);
            ds[i].nhapLoai();
        }
        n = n+ temp;
    }   
    public void xuatDSLoai()
    {
        System.out.println("Danh sach loai hang: ");
        System.out.println("--------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-25s %-25s\n", "Ma loai", "Ten loai", "Ghi chu");
        System.out.println("--------------------------------------------------------------------------------------------------------");
        for (int i =0; i< n; i++)
        ds[i].xuatLoai();
        System.out.println("----------------------------------------------------------------------------------------------------------");
        System.out.println("Tong so luong: " + slg);
    }
    public void themLoai()
    {
        slg++;
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new Loai();
        ds[n].nhapLoai();
        n++;
        System.out.println("Da them thanh cong");
    }
    public void themLoai(Loai l)
    {
        slg++;
        n= ds.length;
        ds = Arrays.copyOf(ds,n + 1);
        ds[n] = l;
        n++;
    }
    public void suaLoai()
    {
        System.out.println("Nhap ma loai hang muon sua: ");
        String m = Keyboard.scanner.nextLine();
        int index = timKiemLoaiTheoMa(m);
        if(index==-1)
        {
            System.out.print("Khong tim thay");
        }
        else {
        System.out.println("1:Thay doi ten ");
        System.out.println("2:Thay doi ghi chu");
        System.out.println("Nhap chuc nang");
        int choose = Keyboard.nextIntSafe();
        switch (choose) {
            case 1 :
                System.out.println("Nhap ten loai hang: ");
                String ten = Keyboard.scanner.nextLine();
                ds[index].setTenL(ten);
                System.out.println("Da cap nhat");
                break;
            case 2:
                System.out.println("Nhap ghi chu: ");
                String gc = Keyboard.scanner.nextLine();
                ds[index].setGCL(gc);
                System.out.println("Da cap nhat");
                break;
            default:
                System.out.print("Khong hop le");
                break;
        }
        }
    } 
    public void suaLoai(String ma)
    {
        int index = timKiemLoaiTheoMa(ma);
        if(index==-1)
        {
            System.out.println("Khong tim thay");
        }
        else{
            System.out.println("1:Thay doi ten ");
            System.out.println("2:Thay doi ghi chu");
            System.out.println("Nhap chuc nang");
            int choose = Keyboard.nextIntSafe();
            switch (choose) {
            case 1 :
                System.out.println("Nhap ten loai hang: ");
                String ten = Keyboard.scanner.nextLine();
                ds[index].setTenL(ten);
                System.out.println("Da cap nhat");
                break;
            case 2:
                System.out.println("Nhap ghi chu: ");
                String gc = Keyboard.scanner.nextLine();
                ds[index].setGCL(gc);
                System.out.println("Da cap nhat");
                break;
            default:
                System.out.print("Khong hop le");
                break;
            }
        }
    }
    public void xoaL()
    {
        slg--;
        System.out.println("Nhap ma loai hang muon xoa");
        String ma = Keyboard.scanner.nextLine();
        int index = timKiemLoaiTheoMa(ma);
        if(index == -1)
        {
            System.out.println("Khong tim thay");
        }
        else{
            for(int i = index; i< n-1;i++)
            {
                ds[i]=ds[i+1];
            }
            ds = Arrays.copyOf(ds,n-1);
            n--;
            System.out.print("Da xoa thanh cong");
        }
    }
    public void xoaL(String ma)
    {
        slg--;
        int index = timKiemLoaiTheoMa(ma);
        if(index==-1)
        {
            System.out.println("Khong tim thay");
        }
        else{
            for(int i = index; i < n -1;i++)
                ds[i]=ds[i+1];
            ds = Arrays.copyOf(ds, n-1);
            n--;
            System.out.println("Da xoa thanh cong");
        }
    }
    public int timKiemLoaiTheoMa(String ma)
    {
        for(int i = 0; i < n;i++)
        {
            if(ma.equalsIgnoreCase(ds[i].getMaL()))
            return i;
        }
        return -1;
    }
    public void timKiemXuat()
    {
        System.out.println("Nhap ma loai muon tim: ");
        String t = Keyboard.scanner.nextLine();
        int index = timKiemLoaiTheoMa(t);
        if(index==-1)
        {
            System.out.println("Khong tim thay ma loai hang");
        }
        else{
            System.out.println("Da tim thay");
            ds[index].xuatLoai();
        }
    }
    public Loai timKiemLoaiHang(String ma)
    {
        for(int i = 0; i < n; i++)
        {
            if(ds[i].getMaL().equalsIgnoreCase(ma))
            return ds[i];
        }
        return null;
    }
    public void timKiemLHTheoTen()
    {
        System.out.println("Nhap ten loai hang muon tim: ");
        String h = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for(int i = 0; i < n; i++)
        {
            if(ds[i].getTenL().toLowerCase().contains(h))
            {
                ds[i].xuatLoai();
                flag = true;
            }
            if(!flag)
            System.out.println("Khong tim thay ten loai hang");
        }
    }
    public DSLOAI timKiemLHTheoTen(String ten)
    {
        DSLOAI ds1 = new DSLOAI();
        for(int i = 0; i<n;i++)
        {
            if(ds[i].getTenL().toLowerCase().contains(ten.toLowerCase()))
            {
                ds1.themLoai(ds[i]);
            }
        }
        return ds1.getN() > 0 ? ds1:null;
    }
    public void thongkeSlg()
    {
        System.out.println("==THONG KE SO LUONG LOAI HANG==");
        System.out.println("Tong so loai hang hien co: " + n);
    }
    public void ghiFile(String filename) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            for (int i = 0; i < n; i++) {
                pw.println(ds[i].toString());
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }

    public void ghiFile(String filename, Loai x) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(filename, true));
            pw.println(x.toString());
            pw.close();
            System.out.println("Da ghi file thanh cong");
        } catch (IOException e) {
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }
    public void docFILE(String filename){
        try{
            Scanner sc = new Scanner(new File(filename));
            n = 0;
            ds = new Loai[0];
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] parts = line.split(",");
                themLoai(new Loai(parts[0],parts[1],parts[2]));
            }
            sc.close();
        }catch(FileNotFoundException e){
            System.out.println("Khong tim thay file:" + filename);
        }
    }

}