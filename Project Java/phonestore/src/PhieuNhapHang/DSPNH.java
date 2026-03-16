package PhieuNhapHang;
import input.Keyboard;
import java.io.*;
import java.util.*;
import nhacungcap.DSNCC;
import NV.DSNV;
import SP.DSDIENTHOAI;
import ChiTietPhieuNhapHang.CHITIETPNH;
import ChiTietPhieuNhapHang.DSCHITIETPNH;
public class DSPNH {
    private PNH[] ds = new PNH[0];
    private int n = 0;

    public DSPNH(){
        ds = new PNH[0];
        n = 0;
    }

    public DSPNH(int n, PNH[] ds){
        this.ds=Arrays.copyOf(ds, ds.length);
        this.n = n;
    }

    public PNH[] getDs() {
        return ds;
    }

    public void setDs(PNH[] ds) {
        this.ds = ds;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public DSPNH(DSPNH ds1){
        ds=ds1.ds;
    }

    public void nhapDSPNH(DSNV nv,DSNCC ncc){
        System.out.println("Nhap so luong DSPNH: ");
        int temp = Keyboard.nextIntSafe();
        ds = Arrays.copyOf(ds, n + temp);
        System.out.println("Nhap danh sach phieu nhap hang");
        for(int i = n; i < n + temp; i++){
            ds[i] = new PNH();
            System.out.println("-----------------------------");
            System.out.printf("Nhap thong tin phieu nhap hang %d:\n", i + 1);
            ds[i].nhap(nv,ncc); 
        }
        n+=temp;
        Keyboard.scanner.nextLine();
    }

    public void xuatDSPNH(){
        System.out.println("Danh sach phieu nhap hang");
        System.out.println("---------------------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-20s %-20s %-20s %-25s\n",
                "Ma phieu nhap hang", "Ma nhan vien", "Ma nha cung cap", "Ngay", "Tong tien");
        System.out.println("---------------------------------------------------------------------------------------------------------");

        for(PNH pnh : ds){
            if(pnh != null) pnh.xuat();
        }
        System.out.println("--------------------------------------------------------------------------------------------------------");
        Keyboard.scanner.nextLine();
    }

    public void themPNH(DSNV nv,DSNCC ncc, DSCHITIETPNH dsctpnh, DSDIENTHOAI dsdt){
        n = ds.length;
        ds = Arrays.copyOf(ds, ++n);
        ds[n - 1] = new PNH();
        ds[n - 1].nhap(nv,ncc);
        System.out.println("Da them thanh cong");
        System.out.println("Vui lap nhap so luong chi tiet phieu nhap hang: ");
        int i = Keyboard.nextIntSafe();
        for(int j = 0;j<i;j++){
            System.out.printf("Chi tiet phieu nhap hang so %d\n",j+1);
            taoChitietPNH(dsctpnh, ds[n-1],dsdt);
        }
        ds[n-1].setTongtien(capNhatTong(ds[n-1].getMaPNH(), dsctpnh));
    }

    public void themPNH(PNH pnh1){
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new PNH(pnh1);
        n++;
    }

    public void xoaPNH() {
        System.out.print("Nhap ma phieu nhap hang: ");
        String ma = Keyboard.scanner.nextLine();
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (ds[i].getMaPNH().equals(ma)) {
                found = true;
                for(int j = i;j<n-1;j++){
                    ds[j] = ds[j+1];
                }
            }
            if(found == true) {
                ds = Arrays.copyOf(ds, --n);
                System.out.println("Da xoa phieu nhap hang co " + ma);
                return;
            }
        }
        System.out.println("Khong tim thay ma.");
    }

    public void xoaPNH(String maPNH){
        boolean found = false;
        for(int i = 0; i < n; i++){
            if(ds[i].getMaPNH().equals(maPNH)){
                found = true;
                for(int j = i; j < n - 1; j++){
                    ds[j]=ds[j+1];
                }
            }
            if(found == true){
                ds = Arrays.copyOf(ds, --n);
                System.out.println("Da xoa phieu nhap hang co ma: "+maPNH);
            }
        }
        System.out.println("Khong tim thay ma phieu nhap hang");
    }

    public int timKiemPNH(String macantim){
        for(int i = 0; i<n; i++){
            if(macantim.equals(ds[i].getMaPNH())) return i;
        }
        return -1;
    }

    public void timKiemMaPNH(){
        System.out.println("Nhap ma phieu can tim: ");
        String ma = Keyboard.scanner.nextLine();
        for(int i = 0; i < n;i++){
            if(ds[i].getMaPNH().equals(ma)){
                ds[i].xuat();
                return;
            }
        }
        System.out.println("Khong tim thay ma");
    }

    public PNH timKiemMaPNH(String ma){
        PNH ds1 = new PNH();
        for(int i = 0; i < n; i++){
            if(ds[i].getMaPNH().equals(ma)){
                ds1 = ds[i];
                return ds1;
            }
        }
        return null;
        
    }

    public void timKiemMaNV(){
        System.out.println("Nhap ma nhan vien can tim:");
        String ma = Keyboard.scanner.nextLine();
        for(int i = 0; i < n; i++){
            if(ds[i].getMaNV().equals(ma)){
                ds[i].xuat();
                return;
            }
        }
        System.out.println("khong tim thay ma nhan vien: "+ma);
    }

    public DSPNH timKiemMaNV(String ma){
        DSPNH ds1 = new DSPNH();
        for(int i = 0; i < n; i++){
            if(ds[i].getMaNV().equals(ma)){
                ds1.themPNH(ds[i]);
            }
        }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public void timKiemMaNCC(){
        System.out.println("Nhap ma nha cung cap can tim: ");
        String maNCC = Keyboard.scanner.nextLine();
        for(int i=0; i<n; i++){
            if(ds[i].getMaNCC().equals(maNCC)){
                ds[i].xuat();
                return;
            }
        }
        System.out.println("Khong tim thay ma nha cung cap: "+maNCC);
    }

    public DSPNH timKiemMaNCC(String maNCC){
        DSPNH ds1 = new DSPNH();
        for(int i=0;i<n;i++){
            if(ds[i].getMaNCC().equals(maNCC)){
                ds1.themPNH(ds[i]);
            }
        }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public void suaPNH() {
        System.out.print("Nhap ma phieu nhap hang can sua: ");
        String ma = Keyboard.scanner.nextLine();
        int index = timKiemPNH(ma);
        if(index == -1) {
            System.out.println("Khong tim thay ma phieu nhap hang");
        }else {
            System.out.println("Nhap so tuong ung voi tung chuc nang");
            System.out.println("1. Thay doi ma nhan vien");
            System.out.println("2. Thay doi ma nha cung cap");
            System.out.println("3. Thay doi ngay");
            int input = Keyboard.nextIntSafe();
            switch(input){
                case 1:
                    System.out.println("Nhap ma nhan vien");
                    String maNV = Keyboard.scanner.nextLine();
                    ds[index].setMaNV(maNV);
                    System.out.println("Da cap nhat");
                    break;
                case 2:
                    System.out.println("Nhap ma nha cung cap");
                    String manhacc = Keyboard.scanner.nextLine();
                    ds[index].setMaNCC(manhacc);
                    System.out.println("Da cap nhat");
                    break;
                case 3:
                    System.out.println("Nhap ngay");
                    String ngay = Keyboard.scanner.nextLine();
                    ds[index].setNgay(ngay);
                    System.out.println("Da cap nhat");
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
        }
    }

    public void suaPNH(String ma){
        int index = timKiemPNH(ma);
        if(index == -1) {
            System.out.println("Khong tim thay ma phieu nhap hang");
        }else {
            System.out.println("Nhap so tuong ung voi tung chuc nang");
            System.out.println("1. Thay doi ma nhan vien");
            System.out.println("2. Thay doi ma nha cung cap");
            System.out.println("3. Thay doi ngay");
            int input = Keyboard.nextIntSafe();
            switch(input){
                case 1:
                    System.out.println("Nhap ma nhan vien");
                    String maNV = Keyboard.scanner.nextLine();
                    ds[index].setMaNV(maNV);
                    System.out.println("Da cap nhat");
                    break;
                case 2:
                    System.out.println("Nhap ma nha cung cap");
                    String manhacc = Keyboard.scanner.nextLine();
                    ds[index].setMaNCC(manhacc);
                    System.out.println("Da cap nhat");
                    break;
                case 3:
                    System.out.println("Nhap ngay");
                    String ngay = Keyboard.scanner.nextLine();
                    ds[index].setNgay(ngay);
                    System.out.println("Da cap nhat");
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
        }
    }
    public void taoChitietPNH(DSCHITIETPNH dsctpnh, PNH pnh, DSDIENTHOAI dsdt)
    {
        if(dsctpnh == null || pnh == null) return;

        dsctpnh.themDSCTPNH(pnh.getMaPNH(),dsdt);
    }
    public double capNhatTong(String Ma,DSCHITIETPNH dsctpnh){
        double tong = 0;
        for(CHITIETPNH ct : dsctpnh.getDs()){
            if(ct!=null && ct.getMaPNH().equalsIgnoreCase(Ma)){
                tong += ct.getThanhTien();
            }
        }
        return tong;
    }
    //file
    public void ghiFile(String filename){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            for(int i = 0;i<n;i++){
                pw.println(ds[i].toString());
            }
            pw.close();
            System.out.println("Da ghi file thanh cong");
        }catch (IOException e){
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }
    public void ghiFile(String filename,PNH x){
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
            Scanner sc = new Scanner(new File(filename));
            n = 0;
            ds = new PNH[0];
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] parts = line.split(",");
                double tong = Double.parseDouble(parts[4]);
                themPNH(new PNH(parts[0],parts[1],parts[2],parts[3],tong));
            }
            sc.close();
        }catch(FileNotFoundException e){
            System.out.println("khong tim thay file: " + filename);
        }
    }
    // public static void main(String[] args) {
    //     DSPNH ds = new DSPNH();
    //     ds.docFile("PhieuNhapHang/pnh.txt");
    //     ds.xuatDSPNH();
    // }
}



