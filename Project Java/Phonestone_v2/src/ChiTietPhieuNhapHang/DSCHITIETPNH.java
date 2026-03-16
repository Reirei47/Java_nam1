package ChiTietPhieuNhapHang;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Scanner;
import input.Keyboard;
public class DSCHITIETPNH {
    private CHITIETPNH[] ds = new CHITIETPNH[0];
    private int n = 0;
    public DSCHITIETPNH() {
        ds = new CHITIETPNH[0];
    }

    public DSCHITIETPNH(int n, CHITIETPNH[] ds){
        this.ds=Arrays.copyOf(ds, ds.length);
        this.n=n;
    }

    public CHITIETPNH[] getDs(){
        return ds;
    }

    public void setDs(CHITIETPNH[] ds){
        this.ds=ds;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public DSCHITIETPNH(DSCHITIETPNH ct1){
        ds = ct1.ds;
    }

    // Thêm chi tiết phiếu nhập
    // public void nhapDSCTPNH()
    // {
    //     System.out.print("Nhap so luong danh sach can nhap: ");
    //     int temp = Keyboard.scanner.nextInt();
    //     ds = Arrays.copyOf(ds, n + temp);
    //     for(int i = n;i<n+temp;i++)
    //     {
    //         ds[i] = new CHITIETPNH();
    //         ds[i].nhap();
    //     }
    //     n = n + temp;
    // }

    public void xuatDSCTPNH(){
         System.out.println(
                "--------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-12s %-30s %-30s\n",
        "Ma phieu nhap hang", "Ma sp", "So luong", "Don gia","Thanh tien");
         System.out.println(
                "--------------------------------------------------------------------------------------------------------------------------------------------");
        for(CHITIETPNH ct : ds){
            if(ct != null) ct.xuat();
        }
         System.out.println(
                "--------------------------------------------------------------------------------------------------------------------------------------------");
        Keyboard.scanner.nextLine();
    }
    public void themDSCTPNH(){
        n = ds.length;
        ds = Arrays.copyOf(ds, ++n);
        ds[n-1] = new CHITIETPNH();
        System.out.println("Da them thanh cong");
    }
    public void themDSCTPNH(String ma) {
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new CHITIETPNH();
        ds[n].setMaPNH(ma);
        ds[n].nhap();
        n++;
    }
    
    public void themDSCTPNH(CHITIETPNH ct1){
        n = ds.length;
        ds = Arrays.copyOf(ds, ++n);
        ds[n-1] =  ct1;
    }
    
    public void suaPNH() {
        System.out.print("Nhap ma phieu nhap hang can sua: ");
        String ma = Keyboard.scanner.nextLine();
        int index = timKiemCHITIETPNH(ma);
        if(index == -1) {
            System.out.println("Khong tim thay ma phieu nhap hang");
        }else {
            System.out.println("Nhap so tuong ung voi tung chuc nang");
            System.out.println("1. Thay doi ma san pham");
            System.out.println("2. Thay doi so luong");
            System.out.println("3. Thay doi don gia");
            int input = Keyboard.nextIntSafe();
            switch(input){
                case 1:
                    System.out.println("Nhap ma san pham");
                    String maSP = Keyboard.scanner.nextLine();
                    ds[index].setMaSP(maSP);
                    System.out.println("Da cap nhat");
                    break;
                case 2:
                    System.out.println("Nhap so luong");
                    int soluong = Keyboard.scanner.nextInt();
                    ds[index].setSoLuong(soluong);
                    System.out.println("Da cap nhat");
                    break;
                case 3:
                    System.out.println("Nhap don gia");
                    double gia = Keyboard.scanner.nextDouble();
                    ds[index].setDonGia(gia);
                    System.out.println("Da cap nhat");
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
        }
    }

    public void suaPNH(String ma, String massp){
        for(int i = 0;i<n;i++){
            if(ds[i].getMaPNH().equalsIgnoreCase(ma)&& ds[i].getMaSP().equalsIgnoreCase(massp)){
            System.out.println("Nhap so tuong ung voi tung chuc nang");
            System.out.println("1. Thay doi ma san pham");
            System.out.println("2. Thay doi so luong");
            System.out.println("3. Thay doi don gia");
            int input = Keyboard.nextIntSafe();
            switch(input){
                case 1:
                    System.out.println("Nhap ma san pham");
                    String maSP = Keyboard.scanner.nextLine();
                    ds[i].setMaSP(maSP);
                    System.out.println("Da cap nhat");
                    break;
                case 2:
                    System.out.println("Nhap so luong");
                    int soluong = Keyboard.scanner.nextInt();
                    ds[i].setSoLuong(soluong);
                    System.out.println("Da cap nhat");
                    break;
                case 3:
                    System.out.println("Nhap ngay");
                    double gia = Keyboard.scanner.nextDouble();
                    ds[i].setDonGia(gia);
                    System.out.println("Da cap nhat");
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
        }
        }
            
        }
    public void xoaCTPNH(String ma) {
        int i = 0;
        while (i < n)
            if (ds[i].getMaPNH().equals(ma)) {
                for (int j = i; j < n - 1; j++) {
                    ds[j] = ds[j + 1];
                }
                n--;
            } else {
                i++;
            }
        
    }

    public void xoaCTPNH(String ma, String masp){
        int i = 0;
        while (i < n)
            if (ds[i].getMaPNH().equals(ma) && (ds[i].getMaSP().equals(masp))) {
                for (int j = i; j < n - 1; j++) {
                    ds[j] = ds[j + 1];
                }
                n--;
            } else {
                i++;
            }
    }

    public int timKiemCHITIETPNH(String macantim) {
        for(int i = 0; i < n; i++){
            if(macantim.equals(ds[i].getMaPNH())) return i;
        }
        return -1;
    }

    public void timKiemMaPNH(){
        System.out.println("Nhap ma phieu can tim: ");
        String macantim = Keyboard.scanner.nextLine();
        for(int i = 0; i < n; i++){
            if(ds[i].getMaPNH().equals(macantim)){
                ds[i].xuat();
                return;
            }
        }
        System.out.println("Khong tim thay ma");
    }

    public DSCHITIETPNH timKiemMaPNH(String macantim){
        DSCHITIETPNH ds1 = new DSCHITIETPNH();
        for(int i = 0; i < n; i++){
            if(ds[i].getMaPNH().equals(macantim)){
                ds1.themDSCTPNH(ds[i]);
            }
        }
        return ds1.getN() > 0 ? ds1 : null;
    }
    public DSCHITIETPNH timkiemPNHMSP(String masp){
        DSCHITIETPNH ds1 = new DSCHITIETPNH();
        for(int i = 0;i< n;i++){
            if(masp.equalsIgnoreCase(ds[i].getMaSP())){
                ds1.themDSCTPNH(ds[i]);
            }
        }
        return ds1.getN()>0? ds1:null;
    }
    public DSCHITIETPNH timkiemPNHMSP(int slg){
        DSCHITIETPNH ds1 = new DSCHITIETPNH();
        for(int i = 0;i< n;i++){
            if(slg == ds[i].getSoLuong()){
                ds1.themDSCTPNH(ds[i]);
            }
        }
        return ds1.getN()>0? ds1:null;
    }

    public void ghiFile(String filename){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            for(int i = 0;i<n;i++){
                pw.println(ds[i].toString());
            }
            pw.close();
        }catch (IOException e){
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }
    public void ghiFile(String filename,CHITIETPNH x){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(filename,true));
                pw.println(x.toString());
            pw.close();
            System.out.println("Da ghi file thanh cong");
        }catch (IOException e){
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }
    public void docFile(String filename){
        try{
            Scanner sc  = new Scanner(new File(filename));
            n = 0;
            ds = new CHITIETPNH[0];
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] parts = line.split(",");
                int solg = Integer.parseInt(parts[2]);
                double dongia = Double.parseDouble(parts[3]);
                double Ttien = Double.parseDouble(parts[4]);
                themDSCTPNH(new CHITIETPNH(parts[0],parts[1],solg,dongia,Ttien));
            }
            sc.close();
        }catch(FileNotFoundException e){
            System.out.println("khong tim thay file: " + filename);
        }
    }
    // public static void main(String[] args) {
    //     DSCHITIETPNH ds = new DSCHITIETPNH();
    //     ds.docFile("ChiTietPhieuNhapHang/ctpnh.txt");
    //     ds.xuatDSCTPNH();
    // }
}
