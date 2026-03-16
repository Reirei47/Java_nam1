package KH;

import input.Keyboard;
import java.io.*;
import java.util.*;

public class DSKH {
    private int n;
    private KhachHang[] dskh = new KhachHang[0];

    public DSKH() {
        dskh = new KhachHang[0];
        n = 0;
    }

    public DSKH(int n, KhachHang[] dskh1) {
        this.n = n;
        this.dskh = Arrays.copyOf(dskh1, dskh1.length);
    }

    public DSKH(DSKH ds2) {
        this.n = ds2.n;
        this.dskh = Arrays.copyOf(ds2.dskh, ds2.dskh.length);
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public KhachHang[] getDSKH() {
        return dskh;
    }

    public void setDSKH(KhachHang[] ds3) {
        this.dskh = Arrays.copyOf(ds3, ds3.length);
    }

    // public void nhapDSKH() {
    // System.out.print("Nhap so luong khach hang muon nhap: ");
    // int temp = Keyboard.nextIntSafe();
    // dskh = Arrays.copyOf(dskh, n + temp);
    // System.out.println("Nhap danh sach khach hang");
    // for (int i = n; i < n + temp; i++) {
    // dskh[i] = new KhachHang();
    // System.out.println("-----------------------------");
    // System.out.printf("Nhap thong tin khach hang %d:\n", i + 1);
    // dskh[i].nhap();
    // }
    // n = n + temp;
    // Keyboard.scanner.nextLine();
    // }

    public void xuatDSKH() {
        System.out.println("Danh sach khach hang: ");
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-30s %-15s\n", "MAKH", "Ho", "Ten", "Dia chi", "SDT");
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
        for (int i = 0; i < n; i++)
            dskh[i].xuat();
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
    }

    public void themKH() {
        n = dskh.length;
        dskh = Arrays.copyOf(dskh, n + 1);
        dskh[n] = new KhachHang();
        dskh[n].nhap();
        n++;
        System.out.println("Da them thanh cong.");
    }

    public void themKH(KhachHang kh) {
        n = dskh.length;
        dskh = Arrays.copyOf(dskh, n + 1);
        dskh[n] = kh;
        n++;
    }

    public void suaKH() {
        System.out.print("Nhap ma khach hang muon sua: ");
        String p = Keyboard.scanner.nextLine();
        int index = timKiemKH(p);
        if (index == -1)
            System.out.println("Khong tim thay khach hang.");
        else {
            System.out.println("1. Thay doi ho");
            System.out.println("2. Thay doi ten");
            System.out.println("3. Thay doi dia chi");
            System.out.println("4. Thay doi so dien thoai");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            int input = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (input) {
                case 1:
                    System.out.print("Nhap ho: ");
                    String ho = Keyboard.scanner.nextLine();
                    dskh[index].setHo(ho);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap ten: ");
                    String ten = Keyboard.scanner.nextLine();
                    dskh[index].setTen(ten);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.print("Nhap dia chi: ");
                    String diachi = Keyboard.scanner.nextLine();
                    dskh[index].setDiaChi(diachi);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 4:
                    System.out.print("Nhap so dien thoai: ");
                    String sdt = Keyboard.scanner.nextLine();
                    dskh[index].setSDT(sdt);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                default:
                    System.out.println("Khong hop le.");
            }
        }
    }

    public void suaKH(String makh) {
        int index = timKiemKH(makh);
        if (index == -1)
            System.out.println("Khong tim thay");
        else {
            System.out.println("1. Thay doi ho");
            System.out.println("2. Thay doi ten");
            System.out.println("3. Thay doi dia chi");
            System.out.println("4. Thay doi so dien thoai");
            System.out.println("Nhap so tuong ung voi chuc nang");
            int input = Keyboard.nextIntSafe();
            switch (input) {
                case 1:
                    System.out.print("Nhap ho: ");
                    String ho = Keyboard.scanner.nextLine();
                    dskh[index].setHo(ho);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap ten: ");
                    String ten = Keyboard.scanner.nextLine();
                    dskh[index].setTen(ten);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.print("Nhap dia chi: ");
                    String diachi = Keyboard.scanner.nextLine();
                    dskh[index].setDiaChi(diachi);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 4:
                    System.out.print("Nhap so dien thoai: ");
                    String sdt = Keyboard.scanner.nextLine();
                    dskh[index].setSDT(sdt);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                default:
                    System.out.println("Khong hop le.");
                    break;
            }
        }
    }

    public void xoaKH() {
        System.out.print("Nhap ma khach hang muon xoa: ");
        String m = Keyboard.scanner.nextLine();
        int index = timKiemKH(m);
        if (index == -1)
            System.out.println("Khong tim thay khach hang.");
        else {
            for (int i = index; i < n - 1; i++)
                dskh[i] = dskh[i + 1];
            dskh = Arrays.copyOf(dskh, n - 1);
            n--;
            System.out.println("Da xoa thanh cong.");
        }
    }

    public void xoaKH(String makh) {
        int index = timKiemKH(makh);
        if (index == -1)
            System.out.println("Khong tim thay.");
        else {
            for (int i = index; i < n - 1; i++)
                dskh[i] = dskh[i + 1];
            dskh = Arrays.copyOf(dskh, n - 1);
            n--;
            System.out.println("Da xoa thanh cong.");
        }
    }

    public int timKiemKH(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(dskh[i].getMaKH()))
                return i;
        return -1;
    }

    public void timKiemXuat() {
        System.out.print("Nhap ma khach hang muon tim: ");
        String k = Keyboard.scanner.nextLine();
        int index = timKiemKH(k);
        if (index == -1)
            System.out.println("Khong tim thay khach hang.");
        else {
            System.out.println("Da tim thay");
            dskh[index].xuat();
        }
    }

    public KhachHang timKiemKHKH(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(dskh[i].getMaKH()))
                return dskh[i];
        return null;
    }

    public void timKiemKHHo() {
        System.out.print("Nhap ho can tim: ");
        String input = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for (int i = 0; i < n; i++)
            if (dskh[i].getHo().toLowerCase().contains(input)) {
                dskh[i].xuat();
                flag = true;
            }
        if (!flag)
            System.out.println("Khong tim thay.");
    }

    public DSKH timKiemKHHo(String ho) {
        DSKH ds1 = new DSKH();
        for (int i = 0; i < n; i++)
            if (dskh[i].getHo().toLowerCase().contains(ho.toLowerCase())) {
                ds1.themKH(dskh[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public void timKiemKHTen() {
        System.out.print("Nhap ten can tim: ");
        String input = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for (int i = 0; i < n; i++)
            if (dskh[i].getTen().toLowerCase().contains(input)) {
                dskh[i].xuat();
                flag = true;
            }
        if (!flag)
            System.out.println("Khong tim thay.");
    }

    public DSKH timKiemKHTen(String ten) {
        DSKH ds1 = new DSKH();
        for (int i = 0; i < n; i++)
            if (dskh[i].getTen().toLowerCase().contains(ten.toLowerCase()))
                ds1.themKH(dskh[i]);
        return ds1.getN() > 0 ? ds1 : null;
    }
    public void thongKeD(){
        n = dskh.length;
        int x = 0, y = 0;
        for(int i = 0;i<n;i++)
        {
            if(dskh[i].getDiaChi().toLowerCase().contains("TPHCM".toLowerCase()))
                x++;
            if(dskh[i].getDiaChi().toLowerCase().contains("Ha noi".toLowerCase()))
                y++;
        }
        System.out.printf("%-20s %-20s\n","TP-Ho Chi Minh","Ha noi");
        System.out.printf("%-20s %-20s\n",x,y);

    }
    // doc file
    public void ghiFile(String filename) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            for (int i = 0; i < n; i++) {
                pw.println(dskh[i].toString());
            }
            pw.close();
        } catch (IOException e) {
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }

    public void ghiFile(String filename, KhachHang x) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(filename, true));
            pw.println(x.toString());
            pw.close();
        } catch (IOException e) {
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }

    public void docFile(String filename) {
        try {
            Scanner sc = new Scanner(new File(filename));
            n = 0;
            dskh = new KhachHang[0];
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                themKH(new KhachHang(parts[0], parts[1], parts[2], parts[3], parts[4]));
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Khong tim thay file: " + filename);
        }
    }
    // public static void main(String[] args) {
    // DSKH ds = new DSKH();
    // ds.docFile("KH/kh.txt");
    // ds.xuatDSKH();
    // }
}