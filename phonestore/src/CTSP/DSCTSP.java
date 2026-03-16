package CTSP;
import java.util.Arrays;
import input.Keyboard;
public class DSCTSP {
    private CTSP[] ds = new CTSP[0];
    private int n = 0;
    public DSCTSP(){
        ds = new CTSP[0];
        n = 0;
    }
    public DSCTSP(CTSP[] ds, int n) {
        this.ds = ds;
        this.n = n;
    }
    public DSCTSP(DSCTSP ds2){
        n = ds2.n;
        ds = Arrays.copyOf(ds2.ds, ds2.ds.length);
    }
    public CTSP[] getDs() {
        return ds;
    }
    public void setDs(CTSP[] ds) {
        this.ds = ds;
    }
    public int getN() {
        return n;
    }
    public void setN(int n) {
        this.n = n;
    }
    public void xuatDSCTSP() {
        System.out.println("Danh sach chi tiet san pham: ");
        System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s %-15s\n", "Ma dien thoai", "Thuong hieu", "Chip", "Loai man hinh", "Dung luong","Ram");
        for (int i = 0; i < n; i++)
            ds[i].xuat();
    }
    public void themCTSP(String masp){
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new CTSP();
        ds[n].nhap(masp);
        n++;
        System.out.println("Da them thanh cong.");
    }
    public void themCTSP(CTSP ct){
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = new CTSP(ct);
        n++;
    }
    public int timKiemCTSP(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(ds[i].getMaSP()))
                return i;
        return -1;
    }
    public CTSP timKiemCTSP2(String macantim) {
        for (int i = 0; i < n; i++)
            if (macantim.equals(ds[i].getMaSP()))
                return ds[i];
        return null;
    }
    public DSCTSP timKiemNhieu(String nhieu) {
        DSCTSP ds1 = new DSCTSP();
        for (int i = 0; i < n; i++)
            if (ds[i].getTHieu().toLowerCase().contains(nhieu.toLowerCase())) {
                ds1.themCTSP(ds[i]);
            }
        return ds1.getN() > 0 ? ds1 : null;
    }
    public void xoaCTSP() {
        System.out.print("Nhap chi tiet san pham muon xoa: ");
        String m = Keyboard.scanner.nextLine();
        int index = timKiemCTSP(m);
        if (index == -1)
            System.out.println("Khong tim thay.");
        else {
            for (int i = index; i < n - 1; i++)
                ds[i] = ds[i + 1];
            ds = Arrays.copyOf(ds, n - 1);
            n--;
            System.out.println("Da xoa thanh cong.");
        }
    }
    public void xoaCTSP(String mct) {
        int index = timKiemCTSP(mct);
        if (index == -1)
            System.out.println("Khong tim thay.");
        else {
            for (int i = index; i < n - 1; i++)
                ds[i] = ds[i + 1];
            ds = Arrays.copyOf(ds, n - 1);
            n--;
            System.out.println("Da xoa thanh cong.");
        }
    }
    public void suaCTSP() {
        System.out.print("Nhap ma ma ban muon sua: ");
        String p = Keyboard.scanner.nextLine();
        int index = timKiemCTSP(p);
        if (index == -1)
            System.out.println("Khong tim thay.");
        else {
            System.out.println("1. Thay doi thuong hieu");
            System.out.println("2. Thay doi chip");
            System.out.println("3. Thay doi loai man hinh");
            System.out.println("4. Thay doi kich thuoc man hinh");
            System.out.println("5. Thay doi dung luong dien thoai");
            System.out.println("6. Thay doi dung luong ram");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            int input = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (input) {
                case 1:
                    System.out.print("Nhap thuong hieu: ");
                    String th = Keyboard.scanner.nextLine();
                    ds[index].setTHieu(th);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap chip: ");
                    String ch = Keyboard.scanner.nextLine();
                    ds[index].setChip(ch);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.print("Nhap loai man hinh: ");
                    String lmm = Keyboard.scanner.nextLine();
                    ds[index].setLoaiMH(lmm);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 4:
                    System.out.print("Nhap kich thuoc man hinh: ");
                    String kt = Keyboard.scanner.nextLine();
                    ds[index].setKTMH(kt);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 5:
                    System.out.print("Nhap dung luong dien thoai: ");
                    String dlg = Keyboard.scanner.nextLine();
                    ds[index].setDungluong(dlg);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 6:  
                    System.out.print("Nhap kich thuoc ram ");
                    String r = Keyboard.scanner.nextLine();
                    ds[index].setRam(r);
                    System.out.println("Da cap nhat thanh cong.");
                    break;  
                default:
                    System.out.println("Khong hop le.");
            }
        }
    }
    public void suaCTSP(String ma) {
        int index = timKiemCTSP(ma);
        if (index == -1)
            System.out.println("Khong tim thay.");
        else {
            System.out.println("1. Thay doi thuong hieu");
            System.out.println("2. Thay doi chip");
            System.out.println("3. Thay doi loai man hinh");
            System.out.println("4. Thay doi kich thuoc man hinh");
            System.out.println("5. Thay doi dung luong dien thoai");
            System.out.println("6. Thay doi dung luong ram");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            int input = Keyboard.scanner.nextInt();
            Keyboard.scanner.nextLine();
            switch (input) {
                case 1:
                    System.out.print("Nhap thuong hieu: ");
                    String th = Keyboard.scanner.nextLine();
                    ds[index].setTHieu(th);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap chip: ");
                    String ch = Keyboard.scanner.nextLine();
                    ds[index].setChip(ch);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.print("Nhap loai man hinh: ");
                    String lmm = Keyboard.scanner.nextLine();
                    ds[index].setLoaiMH(lmm);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 4:
                    System.out.print("Nhap kich thuoc man hinh: ");
                    String kt = Keyboard.scanner.nextLine();
                    ds[index].setKTMH(kt);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 5:
                    System.out.print("Nhap dung luong dien thoai: ");
                    String dlg = Keyboard.scanner.nextLine();
                    ds[index].setDungluong(dlg);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 6:  
                    System.out.print("Nhap kich thuoc ram ");
                    String r = Keyboard.scanner.nextLine();
                    ds[index].setRam(r);
                    System.out.println("Da cap nhat thanh cong.");
                    break;  
                default:
                    System.out.println("Khong hop le.");
            }
        }
    }
}
