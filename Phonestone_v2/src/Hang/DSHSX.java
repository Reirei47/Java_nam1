package Hang;

import java.io.*;
import java.util.*;
import input.Keyboard;

public class DSHSX {
    private int n = 0;
    private HangSanXuat[] ds = new HangSanXuat[0];

    public DSHSX() {
        ds = new HangSanXuat[0];
        n = 0;
    }

    public DSHSX(DSHSX ds1) {
        ds = Arrays.copyOf(ds1.ds, ds1.ds.length);
        this.n = ds1.n;
    }

    public DSHSX(int n, HangSanXuat[] ds) {
        this.n = n;
        this.ds = ds;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public HangSanXuat[] getDs() {
        return ds;
    }

    public void setDs(HangSanXuat[] ds) {
        this.ds = ds;
    }

    public void xuat() {
        System.out.println("Danh sach hang san xuat:");
        // In tiêu đề cột
        System.out.println(
                "-------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-15s %-20s %-10s\n",
                "Ma hang san xuat", "Ten hang", "Dia chi", "Nam thanh lap");
        System.out.println(
                "-------------------------------------------------------------------------------------------------");
        for (HangSanXuat hsx : ds) {
            if (hsx != null) {
                hsx.xuat();
            }
        }
        System.out.println(
                "-------------------------------------------------------------------------------------------------");
        Keyboard.scanner.nextLine();
    }

    public void themHSX() {
        n = ds.length;
        ds = Arrays.copyOf(ds, ++n);
        ds[n - 1] = new HangSanXuat();
        ds[n - 1].nhap();
        System.out.println("Da them thanh cong.");
    }

    public void themHSX(HangSanXuat hsx1) {
        n = ds.length;
        ds = Arrays.copyOf(ds, ++n);
        ds[n - 1] = hsx1;
    }

    public void suaHangSanXuat() {
        System.out.print("Nhap ma hang san xuat muon sua: ");
        String p = Keyboard.scanner.nextLine();
        int index = timkiemHSX(p);
        if (index == -1)
            System.out.println("Khong tim thay hang san xuat");
        else {
            System.out.println("1. Thay doi ten hang san xuat");
            System.out.println("2. Thay doi dia chi");
            System.out.println("3. Thay doi nam thanh lap");
            int input = Keyboard.nextIntSafe();
            switch (input) {
                case 1:
                    System.out.print("Nhap ten hang san xuat: ");
                    String ho = Keyboard.scanner.nextLine();
                    ds[index].setTenHang(ho);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap dia chi: ");
                    String diachi = Keyboard.scanner.nextLine();
                    ds[index].setDiaChi(diachi);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.println("Nhap nam thanh lap:");
                    int nam = Keyboard.scanner.nextInt();
                    ds[index].setNamThanhLap(nam);
                    System.out.println("Da cap nhat thanh cong");
                    break;
                default:
                    System.out.println("Khong hop le.");
                    break;
            }
        }
    }

    public void suaNV(String mahang) {
        int index = timkiemHSX(mahang);
        if (index == -1)
            System.out.println("Khong tim thay hang san xuat");
        else {
            System.out.println("1. Thay doi ten hang san xuat");
            System.out.println("2. Thay doi dia chi");
            System.out.println("3. Thay doi nam thanh lap");
            int input = Keyboard.nextIntSafe();
            switch (input) {
                case 1:
                    System.out.print("Nhap ten hang san xuat: ");
                    String ho = Keyboard.scanner.nextLine();
                    ds[index].setTenHang(ho);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap dia chi: ");
                    String diachi = Keyboard.scanner.nextLine();
                    ds[index].setDiaChi(diachi);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.println("Nhap nam thanh lap:");
                    int nam = Keyboard.scanner.nextInt();
                    ds[index].setNamThanhLap(nam);
                    System.out.println("Da cap nhat thanh cong");
                    break;
                default:
                    System.out.println("Khong hop le.");
            }
        }
    }

    public void xoaHSX() {
        System.out.print("Nhap ma hang san xuat muon xoa: ");
        boolean found = false;
        String a = Keyboard.scanner.nextLine();
        for (int i = 0; i < n; i++) {
            if (ds[i].getMaHang().equals(a)) {
                found = true;
                for (int j = i; j < n - 1; j++) {
                    ds[j] = ds[j + 1];
                }
            }
            if (found == true) {
                ds = Arrays.copyOf(ds, --n);
                System.out.println("Da xoa hang san xuat co ma " + a);
                return;
            }
        }
        System.out.println("Khong tim thay hang san xuat co ma: " + a);
    }

    public void xoaHSX(String maHang) {
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (ds[i].getMaHang().equals(maHang)) {
                found = true;
                for (int j = i; j < n - 1; j++) {
                    ds[j] = ds[j + 1];
                }
            }
            if (found == true) {
                ds = Arrays.copyOf(ds, --n);
                System.out.println("Da xoa hang san xuat co ma " + maHang);
                return;
            }
        }
        System.out.println("Khong tim hang san xuat co ma: " + maHang);
    }

    public int timkiemHSX(String macantim) {
        for (int i = 0; i < n; i++) {
            if (macantim.equals(ds[i].getMaHang()))
                return i;// tra ve vi tri tim thay
        }
        return -1;
    }

    public HangSanXuat timkiemHSX2(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(ds[i].getMaHang()))
                return ds[i];
        return null;
    }

    public void timkiemTenHang() {
        System.out.print("Nhap ten can tim");
        String input = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for (int i = 0; i < n; i++)
            if (ds[i].getTenHang().toLowerCase().contains(input)) {
                ds[i].xuat();
                flag = true;
            }
        if (!flag)
            System.out.println("Khong tim thay.");
    }

    public DSHSX timKiemTenHang2(String ten) {
        DSHSX ds1 = new DSHSX();
        for (int i = 0; i < n; i++)
            if (ds[i].getTenHang().toLowerCase().contains(ten.toLowerCase()))
                ds1.themHSX(ds[i]);
        return ds1.getN() > 0 ? ds1 : null;
    }

    public void timkiemDiaChi() {
        System.out.print("Nhap dia chi can tim");
        String input = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for (int i = 0; i < n; i++)
            if (ds[i].getDiaChi().toLowerCase().contains(input)) {
                ds[i].xuat();
                flag = true;
            }
        if (!flag)
            System.out.println("Khong tim thay.");
    }

    public DSHSX timKiemDiaChi(String diachi) {
        DSHSX ds1 = new DSHSX();
        for (int i = 0; i < n; i++)
            if (ds[i].getDiaChi().toLowerCase().contains(diachi.toLowerCase()))
                ds1.themHSX(ds[i]);
        return ds1.getN() > 0 ? ds1 : null;
    }

    public void timkiemNTL() {
        System.out.print("Nhap nam can tim: ");
        int input = Keyboard.scanner.nextInt();
        Keyboard.scanner.nextLine();
        boolean flag = false;

        for (int i = 0; i < n; i++) {
            if (ds[i].getNamThanhLap() == input) {
                ds[i].xuat();
                System.out.println();
                flag = true;
            }
        }
        if (!flag)
            System.out.println("Khong tim thay.");
    }

    public void timkiemNTL(int namCanTim) {
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            if (ds[i].getNamThanhLap() == namCanTim) {
                ds[i].xuat();
                System.out.println();
                flag = true;
            }
        }
        if (!flag)
            System.out.println("Khong tim thay.");
    }

    public void ThongK() {
        n = ds.length;
        int x = 0, y = 0;
        for (int i = 0; i < n; i++) {
            if (ds[i].getNamThanhLap() > 2006)
                x++;
            if (ds[i].getNamThanhLap() < 2006)
                y++;
        }
        System.out.printf("%-15s %-15s %-15s", "Nam Thanh Lap", "Truoc 2006", "Sau 2006");
        System.out.printf("%-15s %-15s %-15s", "", x, y);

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

    public void ghiFile(String filename, HangSanXuat x) {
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
            ds = new HangSanXuat[0];
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                int a = Integer.parseInt(parts[3]);
                themHSX(new HangSanXuat(parts[0], parts[1], parts[2], a));
            }
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("Khong tim thay file:" + filename);
        }
    }

}
