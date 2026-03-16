package HoaDon;

import java.util.*;

import PhieuNhapHang.DSPNH;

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
        System.out.printf("%-15s %-15s %-15s %-15s %-20s\n", "Ma HD", "Ma NV", "Ma KH", "Date", "Tong tien");
        for (int i = 0; i < n; i++)
            ds[i].xuat();
        System.out.println(
                "----------------------------------------------------------------------------------------------------------------");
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

    public int timKiemMa(String maHD) {
        for (int i = 0; i < n; i++)
            if (ds[i].getMaHD().equals(maHD))
                return i;
        return -1;
    }

    public int timKiemHD(String macantim) {
        n = ds.length;
        for (int i = 0; i < n; i++)
            if (macantim.equals(ds[i].getMaHD()))
                return i;
        return -1;
    }

    public HD timKiemHDHD(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(ds[i].getMaHD()))
                return ds[i];
        return null;
    }

    public DSHD timKiemHDNV(String manv) {
        DSHD ds1 = new DSHD();
        for (int i = 0; i < n; i++)
            if (ds[i].getMaNV().equals(manv)) {
                ds1.themHD(ds[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public DSHD timKiemHDKH(String makh) {
        DSHD ds1 = new DSHD();
        for (int i = 0; i < n; i++)
            if (ds[i].getMaKH().equals(makh)) {
                ds1.themHD(ds[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public void thongKeT() {
        n = ds.length;
        int x = 0, y = 0;
        for (int i = 0; i < n; i++) {
            if (ds[i].getTongtien() > 10000000)
                x++;
            if (ds[i].getTongtien() <= 10000000)
                y++;
        }
        System.out.printf("%-20s %-20s %-20s\n", "Phieu nhap hang", "Hon 10 trieu", "Duoi 10 trieu");
        System.out.printf("%-20s %-20s %-20s\n", "", x, y);
    }

    // Doc file cho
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

    public void ghiFile(String filename, HD hd1) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            pw.println(hd1.toString());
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
            ds = new HD[0];
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                double tong = Double.parseDouble(parts[4]);
                themHD(new HD(parts[0], parts[1], parts[2], parts[3], tong));
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Khong tim thay file:" + filename);
        }
    }

    public void thongKeGop() {
        // Tim tat ca ma khach hang duy nhat
        String[] khList = new String[n];
        int khCount = 0;
        for (int i = 0; i < n; i++) {
            String maKH = ds[i].getMaKH();
            boolean exists = false;
            for (int j = 0; j < khCount; j++) {
                if (khList[j].equals(maKH)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                khList[khCount++] = maKH;
            }
        }
        Arrays.sort(khList, 0, khCount); // Sap xep ma tang dan
        // Tim tat ca nam duy nhat
        String[] namList = new String[n];
        int namCount = 0;
        for (int i = 0; i < n; i++) {
            String date = ds[i].getNgaylaphd();
            String nam = date.substring(date.lastIndexOf("-") + 1);
            boolean exists = false;
            for (int j = 0; j < namCount; j++) {
                if (namList[j].equals(nam)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) {
                namList[namCount++] = nam;
            }
        }
        Arrays.sort(namList, 0, namCount); // Sap xep nam tang dan

        // Mang luu tong tien theo kh va nam
        double[][] tong = new double[khCount][namCount];

        // Cong don
        for (int i = 0; i < n; i++) {
            String maKH = ds[i].getMaKH();
            String date = ds[i].getNgaylaphd();
            String nam = date.substring(date.lastIndexOf("-") + 1);
            double tien = ds[i].getTongtien();

            int khIndex = -1;
            for (int k = 0; k < khCount; k++) {
                if (khList[k].equals(maKH)) {
                    khIndex = k;
                    break;
                }
            }

            int namIndex = -1;
            for (int j = 0; j < namCount; j++) {
                if (namList[j].equals(nam)) {
                    namIndex = j;
                    break;
                }
            }

            if (khIndex != -1 && namIndex != -1) {
                tong[khIndex][namIndex] += tien;
            }
        }

        // In bang
        System.out.printf("%-12s", "");
        for (int j = 0; j < namCount; j++) {
            System.out.printf("%-12s", namList[j]);
        }
        System.out.printf("%-12s\n", "Tong tien");

        for (int k = 0; k < khCount; k++) {
            double sum = 0;
            System.out.printf("%-12s", khList[k]);
            for (int j = 0; j < namCount; j++) {
                System.out.printf("%-12.0f", tong[k][j]);
                sum += tong[k][j];
            }
            System.out.printf("%-12.0f\n", sum);
        }

        // Tong cong theo nam
        System.out.printf("%-12s", "Tong");
        double sumAll = 0;
        for (int j = 0; j < namCount; j++) {
            double sumNam = 0;
            for (int k = 0; k < khCount; k++) {
                sumNam += tong[k][j];
            }
            System.out.printf("%-12.0f", sumNam);
            sumAll += sumNam;
        }
        System.out.printf("%-12.0f\n", sumAll);
    }

    public void thongKeLN(DSPNH dspnh) {
        System.out.print("Nhap nam can thong ke: ");
        String namCanThongKe = Keyboard.scanner.nextLine().trim();

        double[] tongThu = new double[4]; // Q1–Q4
        double[] tongChi = new double[4]; // Q1–Q4
        double[] loiNhuan = new double[4];

        // Tinh tong thu tu hoa don
        for (int i = 0; i < n; i++) {
            String date = ds[i].getNgaylaphd(); // dd-MM-yyyy
            String[] parts = date.split("-");
            String thang = parts[1];
            String nam = parts[2];

            if (nam.equals(namCanThongKe)) {
                int quy = getQuy(Integer.parseInt(thang));
                if (quy != -1) {
                    tongThu[quy] += ds[i].getTongtien();
                }
            }
        }

        // Tính tong chi tu phieu nhap hang
        for (int i = 0; i < dspnh.getN(); i++) {
            String date = dspnh.getDs()[i].getNgay(); // dd-MM-yyyy
            String[] parts = date.split("-");
            String thang = parts[1];
            String nam = parts[2];

            if (nam.equals(namCanThongKe)) {
                int quy = getQuy(Integer.parseInt(thang));
                if (quy != -1) {
                    tongChi[quy] += dspnh.getDs()[i].getTongtien();
                }
            }
        }

        // Tinh loi nhuan
        for (int i = 0; i < 4; i++) {
            loiNhuan[i] = tongThu[i] - tongChi[i];
        }

        // In bang
        System.out.printf("%-15s%-15s%-15s%-15s%-15s\n", "", "Q1", "Q2", "Q3", "Q4");
        System.out.printf("%-15s", "Tong thu");
        for (int i = 0; i < 4; i++) {
            System.out.printf("%-15.0f", tongThu[i]);
        }
        System.out.println();

        System.out.printf("%-15s", "Tong chi");
        for (int i = 0; i < 4; i++) {
            System.out.printf("%-15.0f", tongChi[i]);
        }
        System.out.println();

        System.out.printf("%-15s", "Loi nhuan");
        for (int i = 0; i < 4; i++) {
            System.out.printf("%-15.0f", loiNhuan[i]);
        }
        System.out.println();
    }

    // Ham de xac dinh quy tu thang
    private int getQuy(int thang) {
        if (thang >= 1 && thang <= 3)
            return 0; // Q1
        if (thang >= 4 && thang <= 6)
            return 1; // Q2
        if (thang >= 7 && thang <= 9)
            return 2; // Q3
        if (thang >= 10 && thang <= 12)
            return 3; // Q4
        return -1;
    }

}
