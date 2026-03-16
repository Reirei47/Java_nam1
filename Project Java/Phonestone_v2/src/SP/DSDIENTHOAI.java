package SP;
import input.Keyboard;
import java.util.*;
import java.io.*;
import java.util.Arrays;

import CTSP.CTSP;

public class DSDIENTHOAI {
    private DIENTHOAI[] ds;
    private int n;

    public DSDIENTHOAI() {
        ds = new DIENTHOAI[0];
        n = 0;
    }

    public DSDIENTHOAI(DIENTHOAI[] ds1, int n) {
        this.ds = Arrays.copyOf(ds1, n);
        this.n = n;
    }

    public DSDIENTHOAI(DSDIENTHOAI ds2) {
        this.ds = Arrays.copyOf(ds2.ds, ds2.n);
        this.n = ds2.n;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public DIENTHOAI[] getDs() {
        return ds;
    }

    public void setDs(DIENTHOAI[] ds) {
        this.ds = ds;
        this.n = ds.length;
    }

    // public void nhapDSDIENTHOAI() {
    //     System.out.print("Nhap so luong dien thoai muon nhap: ");
    //     int temp = Keyboard.nextIntSafe();
    //     ds = Arrays.copyOf(ds, n + temp);
    //     System.out.println("Nhap thong tin dien thoai: ");
    //     for (int i = n; i < n + temp; i++) {
    //         System.out.printf("Nhap thong tin dien thoai %d:\n", i + 1);
    //         DIENTHOAI sp = null;
    //         int loai;
    //         do {
    //             System.out.println("Chon loai dien thoai(1: Dang gap, 2:Dang thanh)");
    //             loai = Keyboard.nextIntSafe();
    //             switch (loai) {
    //                 case 1:
    //                     System.out.println("Nhap dien thoai dang gap:");
    //                     sp = new DIENTHOAIGAP();
    //                     break;
    //                 case 2:
    //                     System.out.println("Nhap dien thoai dang thanh:");
    //                     sp = new DIENTHOAITHANH();
    //                     break;
    //                 default:
    //                     System.out.println("Vui long chon lai");
    //                     break;
    //             }
    //         } while (sp == null);
    //         ds[i] = sp;
    //         ds[i].nhapDienThoai();
    //     }
    //     n = n + temp;
    // }
    public void xuatDanhSach() {
        System.out.println("\nDanh sach san pham:");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------");
        for (int i = 0; i < n; i++) {
            ds[i].xuatDienThoai();
        }
        System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
    public void xuatDSCTSP(){
        System.out.println("Danh sach san pham:");
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("%-18s %-18s %-18s %-18s %-18s %-18s %-18s\n","Ma san pham","Thuong hieu"
        ,"Chip","Loai Man hinh","Kich thuoc MH","Dung luong","Ram");
        for(int i = 0;i<n;i++){
            ds[i].getCtsp().xuat();
        }
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
    public void themDT() {
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        System.out.println("Chon loai dien thoai: (1: Dang gap, 2: Dang thanh)");
        int loai = Keyboard.nextIntSafe();
        if (loai == 1) {
            ds[n] = new DIENTHOAIGAP();
        } else {
            ds[n] = new DIENTHOAITHANH();
        }
        ds[n].nhapDienThoai();
        n++;
        System.out.println("Da them thanh cong");
    }

    public void themDT(DIENTHOAI dt) {
        n = ds.length;
        ds = Arrays.copyOf(ds, n + 1);
        ds[n] = dt;
        n++;
    }
    public void suaDienThoai() {
        System.out.print("Nhap ma dien thoai muon sua: ");
        String m = Keyboard.scanner.nextLine();
        int index = timKiemDienThoaiTheoMa(m);
        if (index == -1) {
            System.out.println("Khong tim thay ma");
        } else {
            if(ds[index] instanceof DIENTHOAITHANH)
            {
            System.out.println("====Chon chuc nang=====");
            System.out.println("1:Thay doi ten dien thoai");
            System.out.println("2:Thay doi so luong");
            System.out.println("3:Thay doi don gia");
            System.out.println("4:Thay doi don vi tinh");
            System.out.println("5:Thay doi dang dien thoai");
            System.out.println("6:Thay doi do mong");
            System.out.println("7:Chat lieu");
            System.out.println("8:Vo may");
            System.out.println("Chon chuc nang: ");
            int choose = Keyboard.nextIntSafe();
            switch (choose) {
                case 1:
                    System.out.print("Nhap ten moi: ");
                    String ten = Keyboard.scanner.nextLine();
                    ds[index].setTenDT(ten);
                    System.out.print("Da cap nhat");
                    break;
                case 2:
                    System.out.print("Nhap so luong: ");
                    int soLuong = Keyboard.nextIntSafe();
                    ds[index].setSoLuong(soLuong);
                    System.out.print("Da cap nhat");
                    break;
                case 3:
                    System.out.print("Nhap don gia moi: ");
                    double dongia = Keyboard.nextDoubleSafe();
                    ds[index].setDonGia(dongia);
                    System.out.print("Da cap nhat");
                    break;
                case 4:
                    System.out.print("Nhap don vi tinh: ");
                    String dvt = Keyboard.scanner.nextLine();
                    ds[index].setDonViTinh(dvt);
                    System.out.print("Da cap nhat");
                    break;
                case 5:
                    System.out.print("Nhap dang dien thoai: ");
                    String ddt = Keyboard.scanner.nextLine();
                    ((DIENTHOAITHANH) ds[index]).setDangDT(ddt);
                    System.out.print("Da cap nhat");
                    break;
                case 6:
                    System.out.print("Nhap do mong dien thoai ");
                    Double dm = Keyboard.nextDoubleSafe();
                    ((DIENTHOAITHANH) ds[index]).setDoMong(dm);
                    System.out.print("Da cap nhat");
                    break;
                case 7:
                    System.out.print("Nhap chat lieu: ");
                    String clvm = Keyboard.scanner.nextLine();
                    ((DIENTHOAITHANH) ds[index]).setChatLieu(clvm);
                    System.out.print("Da cap nhat");
                    break;
                case 8:
                    System.out.print("Nhap vo may");
                    String vomay = Keyboard.scanner.nextLine();
                    ((DIENTHOAITHANH) ds[index]).setVoMay(vomay);
                    System.out.print("Da cap nhat");
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
            }
            if(ds[index] instanceof DIENTHOAIGAP){
            System.out.println("====Chon chuc nang=====");
            System.out.println("1:Thay doi ten dien thoai");
            System.out.println("2:Thay doi so luong");
            System.out.println("3:Thay doi don gia");
            System.out.println("4:Thay doi don vi tinh");
            System.out.println("5:Thay doi co che gap");
            System.out.println("6:Thay doi do ben ban le");
            System.out.println("Chon chuc nang: ");
            int choose = Keyboard.nextIntSafe();
            switch (choose) {
                case 1:
                    System.out.print("Nhap ten moi: ");
                    String ten = Keyboard.scanner.nextLine();
                    ds[index].setTenDT(ten);
                    System.out.print("Da cap nhat");
                    break;
                case 2:
                    System.out.print("Nhap so luong: ");
                    int soLuong = Keyboard.nextIntSafe();
                    ds[index].setSoLuong(soLuong);
                    System.out.print("Da cap nhat");
                    break;
                case 3:
                    System.out.print("Nhap don gia moi: ");
                    double dongia = Keyboard.nextDoubleSafe();
                    ds[index].setDonGia(dongia);
                    System.out.print("Da cap nhat");
                    break;
                case 4:
                    System.out.print("Nhap don vi tinh: ");
                    String dvt = Keyboard.scanner.nextLine();
                    ds[index].setDonViTinh(dvt);
                    System.out.print("Da cap nhat");
                    break;
                case 5:
                    System.out.print("Nhap co che gap: ");
                    String ccg = Keyboard.scanner.nextLine();
                    ((DIENTHOAIGAP) ds[index]).setCoCheGap(ccg);
                    System.out.print("Da cap nhat");
                    break;
                case 6:
                    System.out.print("Nhap do ben ban le: ");
                    int dbbl = Keyboard.nextIntSafe();
                    ((DIENTHOAIGAP) ds[index]).setDoBenBanLe(dbbl);
                    System.out.print("Da cap nhat");
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
        }
     }
}

    public void suaDienThoai(String maDT) {
        int index = timKiemDienThoaiTheoMa(maDT);
        if (index == -1) {
            System.out.println("Khong tim thay ma");
        } else {
            if(ds[index] instanceof DIENTHOAITHANH)
            {
            System.out.println("====Chon chuc nang=====");
            System.out.println("1:Thay doi ten dien thoai");
            System.out.println("2:Thay doi so luong");
            System.out.println("3:Thay doi don gia");
            System.out.println("4:Thay doi don vi tinh");
            System.out.println("5:Thay doi dang dien thoai");
            System.out.println("6:Thay doi do mong");
            System.out.println("7:Chat lieu");
            System.out.println("8:Vo may");
            System.out.println("Chon chuc nang: ");
            int choose = Keyboard.nextIntSafe();
            switch (choose) {
                case 1:
                    System.out.print("Nhap ten moi: ");
                    String ten = Keyboard.scanner.nextLine();
                    ds[index].setTenDT(ten);
                    System.out.print("Da cap nhat");
                    break;
                case 2:
                    System.out.print("Nhap so luong: ");
                    int soLuong = Keyboard.nextIntSafe();
                    ds[index].setSoLuong(soLuong);
                    System.out.print("Da cap nhat");
                    break;
                case 3:
                    System.out.print("Nhap don gia moi: ");
                    double dongia = Keyboard.nextDoubleSafe();
                    ds[index].setDonGia(dongia);
                    System.out.print("Da cap nhat");
                    break;
                case 4:
                    System.out.print("Nhap don vi tinh: ");
                    String dvt = Keyboard.scanner.nextLine();
                    ds[index].setDonViTinh(dvt);
                    System.out.print("Da cap nhat");
                    break;
                case 5:
                    System.out.print("Nhap dang dien thoai: ");
                    String ddt = Keyboard.scanner.nextLine();
                    ((DIENTHOAITHANH) ds[index]).setDangDT(ddt);
                    System.out.print("Da cap nhat");
                    break;
                case 6:
                    System.out.print("Nhap do mong dien thoai ");
                    Double dm = Keyboard.nextDoubleSafe();
                    ((DIENTHOAITHANH) ds[index]).setDoMong(dm);
                    System.out.print("Da cap nhat");
                    break;
                case 7:
                    System.out.print("Nhap chat lieu: ");
                    String clvm = Keyboard.scanner.nextLine();
                    ((DIENTHOAITHANH) ds[index]).setChatLieu(clvm);
                    System.out.print("Da cap nhat");
                    break;
                case 8:
                    System.out.print("Nhap vo may");
                    String vomay = Keyboard.scanner.nextLine();
                    ((DIENTHOAITHANH) ds[index]).setVoMay(vomay);
                    System.out.print("Da cap nhat");
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
            }
            if(ds[index] instanceof DIENTHOAIGAP){
            System.out.println("====Chon chuc nang=====");
            System.out.println("1:Thay doi ten dien thoai");
            System.out.println("2:Thay doi so luong");
            System.out.println("3:Thay doi don gia");
            System.out.println("4:Thay doi don vi tinh");
            System.out.println("5:Thay doi co che gap");
            System.out.println("6:Thay doi do ben ban le");
            System.out.println("Chon chuc nang: ");
            int choose = Keyboard.nextIntSafe();
            switch (choose) {
                case 1:
                    System.out.print("Nhap ten moi: ");
                    String ten = Keyboard.scanner.nextLine();
                    ds[index].setTenDT(ten);
                    System.out.print("Da cap nhat");
                    break;
                case 2:
                    System.out.print("Nhap so luong: ");
                    int soLuong = Keyboard.nextIntSafe();
                    ds[index].setSoLuong(soLuong);
                    System.out.print("Da cap nhat");
                    break;
                case 3:
                    System.out.print("Nhap don gia moi: ");
                    double dongia = Keyboard.nextDoubleSafe();
                    ds[index].setDonGia(dongia);
                    System.out.print("Da cap nhat");
                    break;
                case 4:
                    System.out.print("Nhap don vi tinh: ");
                    String dvt = Keyboard.scanner.nextLine();
                    ds[index].setDonViTinh(dvt);
                    System.out.print("Da cap nhat");
                    break;
                case 5:
                    System.out.print("Nhap co che gap: ");
                    String ccg = Keyboard.scanner.nextLine();
                    ((DIENTHOAIGAP) ds[index]).setCoCheGap(ccg);
                    System.out.print("Da cap nhat");
                    break;
                case 6:
                    System.out.print("Nhap do ben ban le: ");
                    int dbbl = Keyboard.nextIntSafe();
                    ((DIENTHOAIGAP) ds[index]).setDoBenBanLe(dbbl);
                    System.out.print("Da cap nhat");
                    break;
                default:
                    System.out.println("Khong hop le");
                    break;
            }
        }
      }
    }
    public void suaCtsp(String ma){
        int index = timKiemDienThoaiTheoMa(ma);
        if (index == -1) {
            System.out.println("Khong tim thay ma");
        } else {
            System.out.println("====Chon chuc nang=====");
            System.out.println("1:Thay doi thuong hieu");
            System.out.println("2:Thay doi chip");
            System.out.println("3:Thay doi loai man hinh");
            System.out.println("4:Thay doi kich thuoc man hinh");
            System.out.println("5:Thay doi dung luong dien thoai");
            System.out.println("6:Thay doi ram");
            System.out.println("Chon chuc nang: ");
            int choose = Keyboard.nextIntSafe();
            switch(choose){
                case 1:
                    System.out.print("nhap thuong hieu moi: ");
                    String temp = Keyboard.scanner.nextLine();
                    ds[index].getCtsp().setTHieu(temp);
                    System.out.println("Da cap nhat");
                    break;
                case 2:
                    System.out.print("Thay doi chip");
                    temp = Keyboard.scanner.nextLine();
                    ds[index].getCtsp().setChip(temp);
                    System.out.println("Da cap nhap");
                    break;
                case 3:
                    System.out.print("Thay doi man hinh: ");
                    temp = Keyboard.scanner.nextLine();
                    ds[index].getCtsp().setLoaiMH(temp);
                    System.out.println("Da cap nhap");
                    break;
                case 4:
                    System.out.print("Thay doi kich thuoc man hinh: ");
                    temp = Keyboard.scanner.nextLine();
                    ds[index].getCtsp().setKTMH(temp);
                    System.out.println("Da cap nhap");
                    break;
                case 5:
                    System.out.print("Thay doi dung luong dien thoai: ");
                    temp = Keyboard.scanner.nextLine();
                    ds[index].getCtsp().setDungluong(temp);
                    System.out.println("Da cap nhap");
                    break;
                case 6:
                    System.out.print("Thay doi kich thuoc ram: ");
                    temp = Keyboard.scanner.nextLine();
                    ds[index].getCtsp().setRam(temp);
                    System.out.println("Da cap nhap");
                    break;
                default:
                    System.out.println("Vui long thu lai");
                    break;
            }
            }
    }
    
    public void xoaDT() {
        System.out.print("Nhap ma dien thoai muon xoa: ");
        String m = Keyboard.scanner.nextLine();
        int index = timKiemDienThoaiTheoMa(m);
        if (index == -1) {
            System.out.println("Khong tim thay ma");
        } else {
            for (int i = index; i < n - 1; i++) {
                ds[i] = ds[i + 1];
            }
            ds = Arrays.copyOf(ds, n - 1);
            n--;
            System.out.print("Da xoa thanh cong");
        }
    }
    
    public void xoaDT(String maDT) {
        int index = -1;
        for (int i = 0; i < n; i++) {
            if (ds[i].getMaDT().equalsIgnoreCase(maDT)) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            System.out.println("Khong tim thay ma dien thoai");
        } else {
            for (int j = index; j < n - 1; j++) {
                ds[j] = ds[j + 1];
            }
            ds = Arrays.copyOf(ds, --n);
            System.out.println("Da xoa san pham co ma:" + maDT);
        }
    }
    public int timKiemDienThoaiTheoMa(String maDT) {
        for (int i = 0; i < n; i++) {
            if (maDT.equalsIgnoreCase(ds[i].getMaDT()))
                return i;
        }
        return -1;
    }

    public void timKiemXuat() {
        System.out.print("Nhap ma dien thoai muon tim: ");
        String k = Keyboard.scanner.nextLine();
        int index = timKiemDienThoaiTheoMa(k);
        if (index == -1) {
            System.out.println("Khong tim thay ma dien thoai");
        } else {
            System.out.println("Da tim thay");
            ds[index].xuatDienThoai();
        }
    }

    public DIENTHOAI timKiemDienThoai(String maDT) {
        for (int i = 0; i < n; i++) {
            if (ds[i].getMaDT().equalsIgnoreCase(maDT)) {
                return ds[i];
            }
        }
        return null;
    }

    public void timKiemDienThoaiTen() {
        System.out.print("Nhap ten dien thoai can tim:");
        String input = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            if (ds[i].getTenDT().toLowerCase().contains(input)) {
                ds[i].xuatDienThoai();
                flag = true;
            }
        }
        if (!flag)
            System.out.println("Khong tim thay");
    }

    public DSDIENTHOAI timKiemDienThoaiTheoTen(String ten) {
        DSDIENTHOAI ds1 = new DSDIENTHOAI();
        for (int i = 0; i < n; i++) {
            if (ds[i].getTenDT().toLowerCase().contains(ten.toLowerCase())) {
                ds1.themDT(ds[i]);
            }
        }
        return ds1.getN() > 0 ? ds1 : null;
    }

    public void ThongKSlg(){
        System.out.println("Thong ke so luong dien thoai thanh va dien thoai gap:");
        System.out.printf("%-20s %-20s\n", "Dien thoai thanh","Dien thoai gap");
        int a = 0,b = 0;
        for(DIENTHOAI dt : ds){
            if(dt instanceof DIENTHOAIGAP){a++;}
            else{b++;}
        }
        System.out.printf("%-20s %-20s\n",b,a);
    }
    public void capNhapSL(String masp,int lg)
    {
        n = ds.length;
        for(int i = 0;i<n;i++)
        {
            if(ds[i].getMaDT().equalsIgnoreCase(masp)){
                ds[i].setSoLuong(ds[i].getSoLuong() + lg);
                return;
            }
        }
    }
    //file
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
    public void ghiFile(String filename,DIENTHOAI x){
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
                ds = new DIENTHOAI[0];
                while(sc.hasNextLine()){
                    String line = sc.nextLine();
                    String[] parts = line.split(",");
                    if(parts[0].equals("DT")){
                        int soluong = Integer.parseInt(parts[3]);
                        double dongia = Double.parseDouble(parts[4]);
                        double domong = Double.parseDouble(parts[7]);
                        CTSP ct = new CTSP(parts[1], parts[10], parts[11], parts[12], parts[13], parts[14], parts[15]);
                        themDT(new DIENTHOAITHANH(parts[1],parts[2],soluong,dongia,parts[5],ct,parts[6],domong,parts[8],parts[9]));
                    } else {
                        int soluong = Integer.parseInt(parts[3]);
                        double dongia = Double.parseDouble(parts[4]);
                        int dble = Integer.parseInt(parts[7]);
                        CTSP ct = new CTSP(parts[1],parts[8],parts[9],parts[10],parts[11],parts[12],parts[13]);
                        themDT(new DIENTHOAIGAP(parts[1],parts[2],soluong,dongia,parts[5],ct,parts[6],dble));
                    }
                }
                sc.close();
            }catch (FileNotFoundException e){
                System.out.println("Loi ghi file" + e.getMessage());
            }
        }
        // public static void main(String[] args) {
        //     DSDIENTHOAI ds = new DSDIENTHOAI();
        //     ds.docFile("SP/dt.txt");
        //     ds.xuatDanhSach();
        //     ds.xuatDSCTSP();
        //     ds.themDT();
        // }
}