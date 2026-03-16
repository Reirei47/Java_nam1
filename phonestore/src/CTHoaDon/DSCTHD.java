package CTHoaDon;

import java.util.Arrays;
import SP.DSDIENTHOAI;
import input.Keyboard;

public class DSCTHD {
    private CTHD[] ds = new CTHD[0];
    private int n;

    public DSCTHD() {
        ds = new CTHD[0];
        n = 0;
    }

    public DSCTHD(CTHD[] ds, int n) {
        this.ds = ds;
        this.n = n;
    }

    public DSCTHD(DSCTHD a) {
        ds = a.ds;
        n = a.n;
    }

    public CTHD[] getDs() {
        return ds;
    }

    public void setDs(CTHD[] ds) {
        this.ds = ds;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    /* Phần này chỉ test cho vui */
    public void nhapDSCTHD(DSDIENTHOAI dsdt) {
        System.out.print("Nhap so luong chi tiet hoa don muon nhap: ");
        int temp = Keyboard.nextIntSafe();
        ds = Arrays.copyOf(ds, n + temp);
        System.out.println("Nhap danh sach hoa don");
        for (int i = n; i < n + temp; i++) {
            ds[i] = new CTHD();
            System.out.println("-----------------------------");
            System.out.printf("Nhap thong tin hoa don %d:\n", i + 1);
            ds[i].nhap(dsdt);
        }
        n = n + temp;
        Keyboard.scanner.nextLine();
    }

    public void xuatDSCTHD() {
        System.out.println("Danh sach chi tiet hoa don: ");
        System.out.printf("%-15s %-15s %-15s %-15s %-20s\n", "Ma HD", "Ma SP", "So luong", "Don gia", "Thanh tien");
        for (int i = 0; i < n; i++)
            ds[i].xuat();
        Keyboard.scanner.nextLine();
    }

    public void themCTHD(DSDIENTHOAI dsdt) {
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new CTHD();
        ds[n].nhap(dsdt);
        n++;
        System.out.println("Da them thanh cong.");
    }

    public void themCTHD(String ma, DSDIENTHOAI dsdt) {
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new CTHD();
        ds[n].setMaHD(ma);
        ds[n].nhap(dsdt);
        ds[n].setDonGia(dsdt.timKiemDienThoai(ma).getDonGia());
        n++;
        System.out.println("Da them thanh cong.");
    }

    public void themCTHD(CTHD a) {
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new CTHD(a);
        n++;
    }

    public int timKiemCTHD(String Mahoadon) {
        for (int i = 0; i < n; i++)
            if (Mahoadon.equals(ds[i].getMaHD()))
                return i;
        return -1;
    }

    public DSCTHD timKiemCTHDMA(String Mahoadon) {
        DSCTHD ds1 = new DSCTHD();
        for (int i = 0; i < n; i++)
            if (Mahoadon.equals(ds[i].getMaHD())) {
                ds1.themCTHD(ds[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public DSCTHD timKiemCTHDMSP(String masp) {
        DSCTHD ds1 = new DSCTHD();
        for (int i = 0; i < n; i++)
            if (masp.equals(ds[i].getMaSP())) {
                ds1.themCTHD(ds[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public DSCTHD timKiemCTHDSLG(int slg) {
        DSCTHD ds1 = new DSCTHD();
        for (int i = 0; i < n; i++)
            if (slg == ds[i].getSolg()) {
                ds1.themCTHD(ds[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public void xoaCTHD(String mahd) {
        int i = 0;
        while (i < n)
            if (ds[i].getMaHD().equals(mahd)) {
                for (int j = i; j < n - 1; j++) {
                    ds[j] = ds[j + 1];
                }
                n--;
            } else {
                i++;
            }
    }

    public void xoaCTHD(String mahd, String masp) {
        int i = 0;
        while (i < n)
            if (ds[i].getMaHD().equals(mahd) || (ds[i].getMaSP().equals(masp))) {
                for (int j = i; j < n - 1; j++) {
                    ds[j] = ds[j + 1];
                }
                n--;
            } else {
                i++;
            }
    }

    public void suaCTHD(String mahd, String masp) {
        for (int i = 0; i < n; i++) {
            if (ds[i].getMaHD().equals(mahd) && (ds[i].getMaSP().equals(masp))) {
                System.out.println("1.Thay doi so luong");
                System.out.println("2.Thay doi thanh tien hoa don");
                System.out.println("Nhap so tuong ung voi chuc nang");
                int input = Keyboard.nextIntSafe();
                switch (input) {
                    case 1:
                        System.out.print("Nhap so luong: ");
                        int slg = Keyboard.nextIntSafe();
                        ds[i].setSolg(slg);
                        System.out.println("Da cap nhat thanh cong.");
                        break;
                    case 2:
                        System.out.print("Nhap tien hoa don: ");
                        double dg = Keyboard.nextDoubleSafe();
                        ds[i].setDonGia(dg);
                        System.out.println("Da cap nhat thanh cong.");
                        break;
                }
            }
        }
    }
}
