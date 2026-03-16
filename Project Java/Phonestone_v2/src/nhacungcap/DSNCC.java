package nhacungcap;

import input.Keyboard;
import java.util.*;
import java.io.*;

public class DSNCC {
    private int n = 0;
    private NCC[] ds = new NCC[0];

    public DSNCC() {
        ds = new NCC[0];
        n = 0;
    }

    public DSNCC(DSNCC ds1) {
        ds = ds1.ds;
    }

    public DSNCC(int n, NCC[] ds) {
        this.ds = Arrays.copyOf(ds, ds.length);
        this.n = n;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public NCC[] getDs() {
        return ds;
    }

    public void setDs(NCC[] ds) {
        this.ds = ds;
    }

    public void xuatDSNCC() {
        System.out.println("Danh sach nha cung cap");

        System.out.printf("%-18s %-30s %-20s %-25s\n",
                "Ma nha cung cap", "Ten", "Dia chi", "Sdt");
        System.out.println(
                "---------------------------------------------------------------------------------------------------");

        for (NCC ncc : ds) {
            if (ncc != null) {
                ncc.xuat();
            }
        }
        System.out.println(
                "---------------------------------------------------------------------------------------------------");
    }
    // public void nhapDSNCC() {
    // System.out.print("Nhap so luong danh sach can nhap: ");
    // int temp = Keyboard.nextIntSafe();
    // ds = Arrays.copyOf(ds, n + temp);
    // System.out.println("Nhap danh sach nha cung cap");
    // for (int i = n; i < n + temp; i++) {
    // ds[i] = new NCC();
    // System.out.println("-----------------------------");
    // System.out.printf("Nhap thong tin nha cung cap %d:\n", i + 1);
    // ds[i].nhap();
    // }
    // n = n + temp;
    // Keyboard.scanner.nextLine();
    // }

    public void themNCC() {
        n = ds.length;
        ds = Arrays.copyOf(ds, ++n);
        ds[n - 1] = new NCC();
        ds[n - 1].nhap();
        System.out.println("Da them thanh cong.");
    }

    public void themNCC(NCC ncc) {
        n = ds.length;
        ds = Arrays.copyOf(ds, ++n);
        ds[n - 1] = ncc;;
    }

    public void suaNCC(String ma) {
        int index = timkiemNCC(ma);
        if (index == -1)
            System.out.println("Khong tim thay nhan vien.");
        else {
            System.out.println("1. Thay doi ten");
            System.out.println("2. Thay doi dia chi");
            System.out.println("3. Thay doi so dien thoai");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            int input = Keyboard.nextIntSafe();
            switch (input) {
                case 1:
                    System.out.print("Nhap ten: ");
                    String ten = Keyboard.scanner.nextLine();
                    ds[index].setTen(ten);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap dia chi: ");
                    String dchi = Keyboard.scanner.nextLine();
                    ds[index].setDiachi(dchi);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.print("Nhap so dien thoai: ");
                    String sodt = Keyboard.scanner.nextLine();
                    ds[index].setSdt(sodt);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                default:
                    System.out.println("Khong hop le.");
                    break;
            }
        }
    }

    public void suaNCC() {
        System.out.print("Nhap ma nha cung cap muon sua: ");
        String p = Keyboard.scanner.nextLine();
        int index = timkiemNCC(p);
        if (index == -1)
            System.out.println("Khong tim thay nhan vien.");
        else {
            System.out.println("1. Thay doi ten");
            System.out.println("2. Thay doi dia chi");
            System.out.println("3. Thay doi so dien thoai");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            int input = Keyboard.nextIntSafe();
            switch (input) {
                case 1:
                    System.out.print("Nhap ten: ");
                    String ten = Keyboard.scanner.nextLine();
                    ds[index].setTen(ten);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap dia chi: ");
                    String dchi = Keyboard.scanner.nextLine();
                    ds[index].setDiachi(dchi);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                    case 3:
                    System.out.print("Nhap so dien thoai: ");
                    String sodt = Keyboard.scanner.nextLine();
                    ds[index].setSdt(sodt);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                    default:
                    System.out.println("Khong hop le.");
                    break;
                }
            }
        }
        public void xoaNCC() {
            System.out.print("Nhap ma nha cung cap: ");
            String ma = Keyboard.scanner.nextLine();
            boolean found = false;
            for (int i = 0; i < n; i++) {
                if (ds[i].getMaNCC().equals(ma)) {
                    found = true;
                    for (int j = i; j < n - 1; j++) {
                        ds[j] = ds[j + 1];
                    }
                }
                if (found == true) {
                    ds = Arrays.copyOf(ds, --n);
                    System.out.println("Da xoa nha cung cap co ma " + ma);
                    return;
                }
            }
            System.out.println("Khong tim thay ma nha cung cap.");
        }
    
        public void xoaNCC(String ma) {
            boolean found = false;
            for (int i = 0; i < n; i++) {
                if (ds[i].getMaNCC().equals(ma)) {
                    found = true;
                    for (int j = i; j < n - 1; j++) {
                        ds[j] = ds[j + 1];
                    }
                }
                if (found == true) {
                    ds = Arrays.copyOf(ds, --n);
                    System.out.println("Da xoa nha cung cap co ma " + ma);
                    return;
                }
            }
            System.out.println("Khong tim thay ma nha cung cap.");
        }

    public int timkiemNCC(String macantim) {
        for (int i = 0; i < n; i++) {
            if (macantim.equals(ds[i].getMaNCC()))
                return i;
        }
        return -1;
    }

    public NCC timkiemNV2(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(ds[i].getMaNCC()))
                return ds[i];
        return null;
    }

    public void timkiemXuat() {
        System.out.print("Nhap nha cung cap muon tim: ");
        String k = Keyboard.scanner.nextLine();
        int index = timkiemNCC(k);
        if (index == -1)
            System.out.println("Khong tim thay kha cung cap.");
        else {
            System.out.println("Da tim thay");
            ds[index].xuat();
        }
    }

    public void timkiemNCCTen() {
        System.out.print("Nhap ten can tim");
        String input = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for (int i = 0; i < n; i++)
            if (ds[i].getTen().toLowerCase().contains(input)) {
                ds[i].xuat();
                flag = true;
            }
        if (!flag)
            System.out.println("Khong tim thay.");
    }

    public DSNCC timkiemNCCTen(String ten) {
        DSNCC ds1 = new DSNCC();
        for (int i = 0; i < n; i++)
            if (ds[i].getTen().toLowerCase().contains(ten.toLowerCase())) {
                ds1.themNCC(ds[i]);
                ;
            }
        return ds1.getN() > 0 ? ds1 : null;
    }
    public void ThongKesl(){
        n = ds.length;
        int x = 0,y = 0;
        for(int i = 0;i<n;i++){
            if(ds[i].getDiachi().toLowerCase().contains("TPHCM".toLowerCase()));
                x++;
            if(ds[i].getDiachi().toLowerCase().contains("Ha Noi".toLowerCase()));
                y++;
        }   
        System.out.printf("%-20s %-20s\n","TP-Ho Chi Minh","Ha noi");
        System.out.printf("%-20s %-20s\n",x,y);
    }


    // Day la phan ghi file thu nghiem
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

    public void ghiFile(String filename, NCC x) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(filename, true));
            pw.println(x.toString());
            pw.close();
            System.out.println("Da ghi file thanh cong");
        } catch (IOException e) {
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }

    public void docFILE(String filename) {
        try {
            Scanner sc = new Scanner(new File(filename));
            n = 0;
            ds = new NCC[0];
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    themNCC(new NCC(parts[0], parts[1], parts[2], parts[3]));
                }
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("khong tim thay file: " + filename);
        }
    }
    // public static void main(String[] args) {
    // DSNCC ds = new DSNCC();
    // ds.docFILE("nhacungcap/ncc.txt");
    // ds.xuatDSNCC();
    // }

}