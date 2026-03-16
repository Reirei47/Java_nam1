import java.util.Arrays;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class DSSV {
    private SV[] sv = new SV[0];
    private int N = 0;

    public DSSV() {
    }

    public DSSV(SV[] sv, int n) {
        this.sv = sv;
        N = n;
    }

    public DSSV(DSSV b) {
        sv = b.sv;
        N = b.N;
    }

    public SV[] getSv() {
        return sv;
    }

    public void setSv(SV[] sv) {
        this.sv = sv;
    }

    public int getN() {
        return N;
    }

    public void setN(int n) {
        N = n;
    }

    public void NhapNPT() {
        System.out.println("Chon chuc nang can thuc hien\n" + "1: Nhap N sinh vien chinh quy\n" +
                "2: Nhap N sinh vien lien thong");
        int temp = Keyboard.nextIntSafe();
        System.out.print("Nhap so luong sinh vien can them: ");
        int n = Keyboard.nextIntSafe();
        if (temp == 1) {
            sv = Arrays.copyOf(sv, N + n);
            for (int i = N; i < N + n; i++) {
                sv[i] = new SVCQ();
                sv[i].nhap();
            }
            N = N + n;
        }
        if (temp == 2) {
            sv = Arrays.copyOf(sv, N + n);
            for (int i = N; i < N + n; i++) {
                sv[i] = new SVLT();
                sv[i].nhap();
            }
            N = N + n;
        }
    }
    
    public void nhapNPTF() {
        try {
            // nếu file nằm chung thư mục src thì nên ghi rõ đường dẫn
            File f = new File("src/sinhvien.txt");
            Scanner sc = new Scanner(f, "UTF-8");

            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                // tách dữ liệu bằng dấu phẩy
                String[] parts = line.split(",");

                // tránh lỗi mảng rỗng
                if (parts.length == 0) continue;

                if (parts[0].equalsIgnoreCase("CQ")) {
                    // CQ,Ma,Ho,Ten,NgaySinh,GT,DiemRL
                    if (parts.length >= 7) {
                        sv[N] = new SVCQ(parts[1], parts[2], parts[3],
                                         parts[4], parts[5],
                                         Integer.parseInt(parts[6]));
                        N++;
                    }
                } else if (parts[0].equalsIgnoreCase("LT")) {
                    // LT,Ma,Ho,Ten,NgaySinh,GT,NgànhCĐ,NămTN,Ngành
                    if (parts.length >= 9) {
                        sv[N] = new SVLT(parts[1], parts[2], parts[3],
                                         parts[4], parts[5],
                                         parts[6],parts[7], parts[8]);
                        N++;
                    }
                }
            }

            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("❌ Không tìm thấy file sinhvien.txt!");
        }
    }



    public void themSV() {
        System.out.println("Chon chuc nang can thuc hien\n" + "1: Nhap N sinh vien chinh quy\n" +
                "2: Nhap N sinh vien lien thong");
        int temp = Keyboard.nextIntSafe();
        if (temp == 1) {
            sv = Arrays.copyOf(sv, ++N);
            sv[N - 1] = new SVCQ();
            sv[N - 1].nhap();
        }
        if (temp == 2) {
            sv = Arrays.copyOf(sv, ++N);
            sv[N - 1] = new SVLT();
            sv[N - 1].nhap();
        }
    }

public void themSV(SV a) {
    N = sv.length;
    if (a instanceof SVCQ) {
        sv = Arrays.copyOf(sv, N + 1);
        sv[N] = new SVCQ((SVCQ) a); // ép kiểu về SVCQ
    } else if (a instanceof SVLT) {
        sv = Arrays.copyOf(sv, N + 1);
        sv[N] = new SVLT((SVLT) a); // ép kiểu về SVLT
    } else {
        sv = Arrays.copyOf(sv, N + 1);
        sv[N] = new SV(a); // nếu chỉ là SV thường
    }
    N++;
}

    public void xuatSV() {
        System.out.println("Chon chuc nang can thuc hien\n" + "1: Xuat sinh vien chinh quy\n"
                + "2: Xuat sinh vien lien thong\n" + "3: Xuat toan bo sinh vien");
        int temp = Keyboard.nextIntSafe();
        if (temp == 1) {
            System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s\n",
                    "MASV", "Ho", "Ten", "Ngay sinh", "GT", "Diem ren luyen");
            for (SV a : sv) {
                if (a instanceof SVCQ)
                    a.xuat(true);
            }
        }
        if (temp == 2) {
            System.out.printf("%-15s %-15s %-15s %-15s %-15s %-15s %-15s %-15s \n",
                    "MASV", "Ho", "Ten", "Ngay sinh", "GT", "Thuoc Tinh", "Nam tot nghiep", "Nganh CD");
            for (SV a : sv) {
                if (a instanceof SVLT)
                    a.xuat(true);
            }
        }
        if (temp == 3) {
            System.out.printf("%-15s %-15s %-15s %-15s %-15s\n",
                    "MASV", "Ho", "Ten", "Ngay sinh", "GT");
            for (SV a : sv) {
                a.xuat();
            }
        }
    }
        public void xuatSV1(){
            N = sv.length;
            for(int i =0;i<N;i++)
            {
                sv[i].xuat1();
            }
            Keyboard.sc.nextLine();
        }
    public void xoaSV(int a) {

    }

    public void suaSV() {
        String s = Keyboard.sc.nextLine();
        for (SV a : sv) {
            if (a.getMa().equals(s)) {
                if (a instanceof SVCQ) {
                    a.nhap();
                    return;
                }
                if (a instanceof SVLT) {
                    a.nhap();
                    return;
                }
            }
        }
        System.out.println("Khong tim thay");
    }

        public void suaSV(String s, String ma, String ho, String ten, String ngaysinh, String gT, int dRL, String ttinh,
                String namTN,
                String nganhCD) {
            for (SV a : sv) {
                if (a.getMa().equals(s)) {
                    if (a instanceof SVCQ) {
                        a.setMa(ma);
                        a.setHo(ho);
                        a.setTen(ten);
                        a.setNgaysinh(ngaysinh);
                        a.setGT(gT);
                        ((SVCQ) a).setDRL(dRL);
                        return;
                    }
                    if (a instanceof SVLT) {
                        a.setMa(ma);
                        a.setHo(ho);
                        a.setTen(ten);
                        a.setNgaysinh(ngaysinh);
                        a.setGT(gT);
                        ((SVLT) a).setTtinh(ttinh);
                        ((SVLT) a).setNamTN(namTN);
                        ((SVLT) a).setNganhCD(nganhCD);
                        return;
                    }
                }
            }
            System.out.println("Khong tim thay");
        }

    public void xoaSV() {
        boolean found = false;
        String a = Keyboard.sc.nextLine();
        for (int i = 0; i < N; i++) {
            if (sv[i].getMa().equals(a)) {
                found = true;
                for (int j = i; j < N - 1; j++) {
                    sv[j] = sv[j + 1];
                }
            }
            if (found == true) {
                sv = Arrays.copyOf(sv, --N);
                System.out.println("Da xoa sinh vien co ma " + a);
                return;
            }
        }
        System.out.println("Khong tim thay sinh vien co ma: " + a);
    }

    public void findMSV() {

    }
}
