package HoaDon;
import java.util.*;
import java.io.*;
import input.Keyboard;
public class DSHD {
    private HD[] ds = new HD[0];
    private int n = 0;

    public DSHD() {
        ds = new HD[0];
        n = 0;
    }

    public DSHD(HD[] ds, int n) {
        this.ds = ds;
        this.n = n;
    }

    public DSHD(DSHD b) {
        ds = b.ds;
        n = b.n;
    }

    public HD[] getDs() {
        return ds;
    }

    public void setDs(HD[] ds) {
        this.ds = ds;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public void nhapDSHD() {
        System.out.print("Nhap so luong HD muon nhap: ");
        int temp = Keyboard.nextIntSafe();
        ds = Arrays.copyOf(ds, n + temp);
        System.out.println("Nhap danh sach hoa don");
        for (int i = n; i < n + temp; i++) {
            ds[i] = new HD();
            System.out.println("-----------------------------");
            System.out.printf("Nhap thong tin hoa don %d:\n", i + 1);
            ds[i].nhap();
        }
        n = n + temp;
        Keyboard.scanner.nextLine();
    }

    public void xuatDSHD() {
        System.out.println("Danh sach hoa don: ");
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-15s %-15s %-15s %-15s %-20s\n", "Ma SP", "Ma NV", "Ma KH", "Date", "Tong tien");
        for (int i = 0; i < n; i++)
            ds[i].xuat();
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
        Keyboard.scanner.nextLine();
    }

    public void themHD() {
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new HD();
        ds[n].nhap();
        n++;
        System.out.println("Da them thanh cong.");
        System.out.println("Vui lap nhap so luong chi tiet hoa don: ");
        int i = Keyboard.nextIntSafe();
        for(int j = 0;j<i;j++){
            System.out.printf("Chi tiet hoa don so %d\n",j+1);
        }
    }
    
    public void themHD(HD a) {
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = a;
        n++;
    }
    
    public void suaHD(String mahd) {
        int index = timKiemHD(mahd);
        if (index == -1)
            System.out.println("Khong tim thay");
        else {
            System.out.println("1. Thay doi ma nv");
            System.out.println("2. Thay doi ma kh");
            System.out.println("3. Thay doi ngay");
            System.out.println("Nhap so tuong ung voi chuc nang");
            int input = Keyboard.nextIntSafe();
            switch (input) {
                case 1:
                    System.out.print("Nhap ma nv: ");
                    String manv = Keyboard.scanner.nextLine();
                    ds[index].setMaNV(manv);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                    case 2:
                    System.out.print("Nhap ma kh: ");
                    String makh = Keyboard.scanner.nextLine();
                    ds[index].setMaKH(makh);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                    case 3:
                    System.out.print("Nhap ngay: ");
                    String ngay = Keyboard.scanner.nextLine();
                    ds[index].setNgaylaphd(ngay);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                    default:
                    System.out.println("Khong hop le.");
                    break;
                }
        }
    }
    public void xoaHD() {
        System.out.print("Nhap ma hoa don muon xoa: ");
        String m = Keyboard.scanner.nextLine();
        int index = timKiemHD(m);
        if (index == -1)
            System.out.println("Khong tim thay hoa don.");
        else {
            for (int i = index; i < n - 1; i++)
                ds[i] = ds[i + 1];
            ds = Arrays.copyOf(ds, n - 1);
            n--;
            System.out.println("Da xoa thanh cong.");
        }
    }

    public void xoaHD(String mahd) {
        int index = timKiemHD(mahd);
        if (index == -1)
            System.out.println("Khong tim thay hoa don.");
        else {
            for (int i = index; i < n - 1; i++)
                ds[i] = ds[i + 1];
            ds = Arrays.copyOf(ds, n - 1);
            n--;
            System.out.println("Da xoa thanh cong.");
        }
    }
    public int timKiemHD(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(ds[i].getMaKH()))
                return i;
        return -1;
    }

    public HD timKiemHDHD(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(ds[i].getMaKH()))
                return ds[i];
        return null;
    }

    public DSHD timKiemHDNV(String manv) {
        DSHD ds1 = new DSHD();
        for (int i = 0; i < n; i++)
            if (ds[i].getMaNV().toLowerCase().contains(manv.toLowerCase())) {
                ds1.themHD(ds[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public DSHD timKiemHDKH(String makh) {
        DSHD ds1 = new DSHD();
        for (int i = 0; i < n; i++)
            if (ds[i].getMaKH().toLowerCase().contains(makh.toLowerCase())) {
                ds1.themHD(ds[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }
    public void thongKeT(){
        n = ds.length;
        int x = 0, y = 0;
        for(int i = 0;i<n;i++){
            if(ds[i].getTongtien() > 10000000)
                x++;
            if(ds[i].getTongtien() <= 10000000)
                y++;
        }
        System.out.printf("%-20s %-20s %-20s\n","Phieu nhap hang","Hon 10 trieu","Duoi 10 trieu");
        System.out.printf("%-20s %-20s %-20s\n","",x,y);
        }

    //Doc file cho 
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
    public void ghiFile(String filename,HD hd1){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            pw.println(hd1.toString());
            pw.close();
            System.out.println("Da ghi file thanh cong");
        }catch (IOException e){
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }
    public void docFILE(String filename){
        try{
            Scanner sc = new Scanner(new File(filename));
            n = 0;
            ds = new HD[0];
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] parts = line.split(",");
                double tong = Double.parseDouble(parts[4]);
                themHD(new HD(parts[0],parts[1],parts[2],parts[3],tong));
            }
            sc.close();
        }catch (FileNotFoundException e){
            System.out.println("Khong tim thay file:" + filename);
        }
    }
    public static void main(String[] args) {
        DSHD ds = new DSHD();
        ds.docFILE("HoaDon/hd.txt");
        ds.xuatDSHD();
    }
}
