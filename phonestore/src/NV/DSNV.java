package NV;

import input.Keyboard;
import java.util.*;
import java.io.*;

public class DSNV {
    private int N = 0;
    private NV[] DS = new NV[0];

    public int getN() {
        return N;
    }

    public void setN(int n) {
        N = n;
    }

    public NV[] getDS() {
        return DS;
    }

    public void setDS(NV[] dS) {
        DS = dS;
    }
    public DSNV() {
        DS = new NV[0];
        N = 0;
    }
    public DSNV(int n,NV[] DS) {
        this.DS = Arrays.copyOf(DS, DS.length);
        this.N = n;
    }

    public DSNV(DSNV ds1) {
        DS = Arrays.copyOf(ds1.DS, ds1.DS.length);
        this.N = ds1.N;
    }

    public void nhapDSNV() {
        System.out.print("Nhap so luong danh sach can nhap: ");
        int temp = Keyboard.nextIntSafe();
        DS = Arrays.copyOf(DS, N + temp);
        System.out.println("Nhap danh sach nhan vien");
        for (int i = N; i < N + temp; i++) {
            DS[i] = new NV();
            System.out.println("-----------------------------");
            System.out.printf("Nhap thong tin nhan vien %d:\n", i+1);
            DS[i].nhap();
        }
        N = N + temp;
        Keyboard.scanner.nextLine();
    }
    public void themNV() {
        N = DS.length;
        DS = Arrays.copyOf(DS, ++N);
        DS[N - 1] = new NV();
        DS[N - 1].nhap();
        System.out.println("Da them thanh cong.");
    }
    public void themNV(NV nv) {
        N = DS.length;
        DS = Arrays.copyOf(DS, ++N);
        DS[N - 1] = new NV(nv);
        System.out.println("Da them thanh cong.");
    }
    public int timkiemNV(String macantim){
        for(int i = 0;i<N;i++)
        {if (macantim.equals(DS[i].getMaNV()))
                return i;
            }
            return -1;
    }
    public NV timkiemNV2(String macantim){
        for(int i = 0;i<N;i++)
        if(macantim.equals(DS[i].getMaNV()))
            return DS[i];
        return null;
    }
    public void timkiemXuat(){
        System.out.print("Nhap nhan vien muon tim: ");
        String k = Keyboard.scanner.nextLine();
        int index = timkiemNV(k);
        if (index == -1)
            System.out.println("Khong tim thay khach hang.");
        else {
            System.out.println("Da tim thay");
            DS[index].xuat();
        } 
    }
    public void xuat() {
        System.out.println("Danh sach sinh vien:");
        // In tiêu đề cột
        System.out.println("-------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-25s %-15s %-25s\n",
                "MANV", "Ho", "Ten", "Ngay sinh", "Luong", "Chuc vu");
        System.out.println("-------------------------------------------------------------------------------------------------");
        // In từng sinh viên trong danh sách
        for (NV nv : DS) {
            if (nv != null) {
                nv.xuat(); // mỗi NV cũng nên dùng printf theo cùng format
            }
        }
        System.out.println("-------------------------------------------------------------------------------------------------");
        Keyboard.scanner.nextLine();
    }
    public void timkiemNVHO(){
        System.out.print("Nhap ho can tim");
        String input = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for (int i = 0;i<N;i++){
            if(DS[i].getHo().toLowerCase().contains(input)){
                DS[i].xuat();
                flag = true;
            }
        }
        if(!flag)
            System.out.println("Khong tim thay.");
    }
    public DSNV timkiemNVHO(String ho){
        DSNV ds1 = new DSNV();
        for (int i = 0;i<N;i++){
            if(DS[i].getHo().toLowerCase().contains(ho.toLowerCase())){
                ds1.themNV(DS[i]);
            }
        }
         return ds1.getN() > 0 ? ds1 : null;
    }
    public void timkiemNVTen(){
        System.out.print("Nhap ten can tim");
        String input = Keyboard.scanner.nextLine().toLowerCase();
        boolean flag = false;
        for (int i = 0; i < N; i++)
            if (DS[i].getTen().toLowerCase().contains(input)) {
                DS[i].xuat();
                flag = true;
            }
        if (!flag)
            System.out.println("Khong tim thay.");
    }
    public DSNV timKiemNVTen(String ten) {
        DSNV ds1 = new DSNV();
        for (int i = 0; i < N; i++)
            if (DS[i].getTen().toLowerCase().contains(ten.toLowerCase()))
                ds1.themNV(DS[i]);
        return ds1.getN() > 0 ? ds1 : null;
    }
    public void xoaNV() {
        System.out.print("Nhap ma nhan vien muon xoa: ");
        boolean found = false;
        String a = Keyboard.scanner.nextLine();
        for (int i = 0; i < N; i++) {
            if (DS[i].getMaNV().equals(a)) {
                found = true;
                for (int j = i; j < N - 1; j++) {
                    DS[j] = DS[j + 1];
                }
            }
            if (found == true) {
                DS = Arrays.copyOf(DS, --N);
                System.out.println("Da xoa Nhan Vien co ma " + a);
                return;
            }
        }
        System.out.println("Khong tim thay sinh vien co ma: " + a);
    }
    public void xoaNV(String manv) {
        boolean found = false;
        for (int i = 0; i < N; i++) {
            if (DS[i].getMaNV().equals(manv)) {
                found = true;
                for (int j = i; j < N - 1; j++) {
                    DS[j] = DS[j + 1];
                }
            }
            if (found == true) {
                DS = Arrays.copyOf(DS, --N);
                System.out.println("Da xoa Nhan Vien co ma " + manv);
                return;
            }
        }
        System.out.println("Khong tim thay sinh vien co ma: " + manv);
    }
    public void suaNV() {
        System.out.print("Nhap ma nhan vien muon sua: ");
        String p = Keyboard.scanner.nextLine();
        int index = timkiemNV(p);
        if (index == -1)
            System.out.println("Khong tim thay nhan vien.");
        else {
            System.out.println("1. Thay doi ho");
            System.out.println("2. Thay doi ten");
            System.out.println("3. Thay doi Ngay sinh");
            System.out.println("4. Thay doi Luong");
            System.out.println("5. Thay doi chuc vu");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            int input = Keyboard.nextIntSafe();
            switch (input) {
                case 1:
                    System.out.print("Nhap ho: ");
                    String ho = Keyboard.scanner.nextLine();
                    DS[index].setHo(ho);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap ten: ");
                    String ten = Keyboard.scanner.nextLine();
                    DS[index].setTen(ten);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.print("Nhap Ngay sinh: ");
                    String ngaysinh = Keyboard.scanner.nextLine();
                    DS[index].setNgaySinh(ngaysinh);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 4:
                    System.out.print("Nhap Luong: ");
                    Double luong = Keyboard.nextDoubleSafe();
                    DS[index].setLuong(luong);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 5:
                    System.out.print("Nhap chuc vu: ");
                    String chuvu = Keyboard.scanner.nextLine();
                    DS[index].setChucvu(chuvu);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                default:
                    System.out.println("Khong hop le.");
                    break;
                }
            }
        }
        public void suaNV(String manv) {
        int index = timkiemNV(manv);
        if (index == -1)
            System.out.println("Khong tim thay nhan vien.");
        else {
            System.out.println("1. Thay doi ho");
            System.out.println("2. Thay doi ten");
            System.out.println("3. Thay doi Ngay sinh");
            System.out.println("4. Thay doi Luong");
            System.out.println("5. Thay doi chuc vu");
            System.out.print("Nhap so tuong ung voi chuc nang: ");
            int input = Keyboard.nextIntSafe();
            switch (input) {
                case 1:
                    System.out.print("Nhap ho: ");
                    String ho = Keyboard.scanner.nextLine();
                    DS[index].setHo(ho);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 2:
                    System.out.print("Nhap ten: ");
                    String ten = Keyboard.scanner.nextLine();
                    DS[index].setTen(ten);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 3:
                    System.out.print("Nhap Ngay sinh: ");
                    String ngaysinh = Keyboard.scanner.nextLine();
                    DS[index].setNgaySinh(ngaysinh);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 4:
                    System.out.print("Nhap Luong: ");
                    Double luong = Keyboard.nextDoubleSafe();
                    DS[index].setLuong(luong);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                case 5:
                    System.out.print("Nhap chuc vu: ");
                    String chuvu = Keyboard.scanner.nextLine();
                    DS[index].setChucvu(chuvu);
                    System.out.println("Da cap nhat thanh cong.");
                    break;
                default:
                    System.out.println("Khong hop le.");
            }
        }
    }
    public void thongkeL(){
        int lc = 0;
        int lt = 0;
        for(int i = 0;i<N;i++)
        {
            if(DS[i].getLuong()>10000000)
                lc++;
            else
                lt++;
        }
        System.out.println("So luong nv co luong hon 10 trieu: " + lc 
        +"\nSo luong nhan vien duoi 10 trieu: " + lt );;
    }
    

    // Phần đọc fike
    public void ghiFile(String filename){
        try{
            PrintWriter pw = new PrintWriter(new FileWriter(filename));
            for(int i = 0;i<N;i++){
                pw.println(DS[i].toString());
            }
            pw.close();
            System.out.println("Da ghi file thanh cong");
        }catch (IOException e){
            System.out.println("Loi ghi file" + e.getMessage());
        }
    }
    public void ghiFile(String filename,NV x){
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
            N = 0;
            DS = new NV[0];
            while(sc.hasNextLine()){
                String line = sc.nextLine();
                String[] parts = line.split(",");
                if(parts.length == 6){
                    double luong = Double.parseDouble(parts[4]);
                    themNV(new NV(parts[0],parts[1],parts[2],parts[3],luong,parts[5]));
                }
            }
            sc.close();
        }catch(FileNotFoundException e){
            System.out.println("Khong tim thay file" + filename);
        }
    }
}
//     public static void main(String[] args) {
//         DSNV ds = new DSNV();
//         ds.docFile("NV/nv.txt");
//         ds.xuat();
//     }
// }
