import java.util.Arrays;
import java.util.Date;
import java.text.SimpleDateFormat;

/**
 * QuanLyDienThoai.java
 * - Dùng mảng thường (Arrays.copyOf)
 * - DIENTHOAIGAP extends DIENTHOAI
 * - Ràng buộc: không thể thêm chi tiết sản phẩm nếu mã SP chưa tồn tại
 * - Ràng buộc: không thể thêm chi tiết nhập/xuất nếu mã chi tiết SP chưa tồn tại
 *
 * Lưu ý: để gọn, mọi lớp đều để default (không public) và gom trong 1 file.
 */

// ---------- Interfaces ----------
interface IQuanLySanPham {
    boolean tonTaiMaSP(String maSP);
}

interface IQuanLyNCC {
    boolean tonTaiMaNCC(String maNCC);
}

// ---------- Sản phẩm ----------
class DIENTHOAI {
    protected String maSP;
    protected String tenSP;
    protected String hangSX;
    protected double gia;

    public DIENTHOAI() {}

    public DIENTHOAI(String maSP, String tenSP, String hangSX, double gia) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.hangSX = hangSX;
        this.gia = gia;
    }

    public String getMaSP() { return maSP; }

    public void xuatDong() {
        System.out.printf("%-8s %-20s %-12s %10.2f", maSP, tenSP, hangSX, gia);
    }
}

// Điện thoại gập kế thừa từ DIENTHOAI
class DIENTHOAIGAP extends DIENTHOAI {
    private String coCheGap; // ví dụ: "clamshell", "foldable-in", thông tin thêm

    public DIENTHOAIGAP(String maSP, String tenSP, String hangSX, double gia, String coCheGap) {
        super(maSP, tenSP, hangSX, gia);
        this.coCheGap = coCheGap;
    }

    @Override
    public void xuatDong() {
        super.xuatDong();
        System.out.printf("  (Gập: %s)", coCheGap);
    }
}

// ---------- Chi tiết sản phẩm ----------
class CHITIET_SANPHAM {
    private String maCT;   // mã chi tiết (ví dụ CTSP001)
    private String maSP;   // liên kết tới DIENTHOAI
    private String maNCC;  // nhà cung cấp chính cho chi tiết này
    private String mau;
    private String dungLuong;
    private int soLuongTon;

    public CHITIET_SANPHAM() {}

    public CHITIET_SANPHAM(String maCT, String maSP, String maNCC, String mau, String dungLuong, int soLuongTon) {
        this.maCT = maCT;
        this.maSP = maSP;
        this.maNCC = maNCC;
        this.mau = mau;
        this.dungLuong = dungLuong;
        this.soLuongTon = soLuongTon;
    }

    public String getMaCT() { return maCT; }
    public String getMaSP() { return maSP; }
    public String getMaNCC() { return maNCC; }
    public int getSoLuongTon() { return soLuongTon; }
    public void congTon(int q) { soLuongTon += q; }
    public boolean truTon(int q) {
        if (q <= soLuongTon) { soLuongTon -= q; return true; }
        return false;
    }

    public void xuatDong() {
        System.out.printf("%-8s %-8s %-8s %-8s %6d\n", maCT, maSP, maNCC, (mau + "/" + dungLuong), soLuongTon);
    }
}

// ---------- Nhà cung cấp ----------
class NHACUNGCAP {
    private String maNCC;
    private String tenNCC;
    private String diaChi;
    private String sdt;

    public NHACUNGCAP(String maNCC, String tenNCC, String diaChi, String sdt) {
        this.maNCC = maNCC;
        this.tenNCC = tenNCC;
        this.diaChi = diaChi;
        this.sdt = sdt;
    }

    public String getMaNCC() { return maNCC; }

    public void xuatDong() {
        System.out.printf("%-8s %-20s %-20s %12s\n", maNCC, tenNCC, diaChi, sdt);
    }
}

// ---------- Phiếu nhập / xuất và chi tiết phiếu ----------
class CHITIET_NHAP {
    private String maCTSP; // mã chi tiết sản phẩm
    private int soLuong;
    private double donGia;

    public CHITIET_NHAP(String maCTSP, int soLuong, double donGia) {
        this.maCTSP = maCTSP;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaCTSP() { return maCTSP; }
    public int getSoLuong() { return soLuong; }
    public double getThanhTien() { return soLuong * donGia; }

    public void xuatDong() {
        System.out.printf("%-8s %6d %10.2f %10.2f\n", maCTSP, soLuong, donGia, getThanhTien());
    }
}

class CHITIET_XUAT {
    private String maCTSP;
    private int soLuong;
    private double donGia;

    public CHITIET_XUAT(String maCTSP, int soLuong, double donGia) {
        this.maCTSP = maCTSP;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    public String getMaCTSP() { return maCTSP; }
    public int getSoLuong() { return soLuong; }
    public double getThanhTien() { return soLuong * donGia; }

    public void xuatDong() {
        System.out.printf("%-8s %6d %10.2f %10.2f\n", maCTSP, soLuong, donGia, getThanhTien());
    }
}

class PHIEU {
    protected String maPhieu;
    protected String maNV;
    protected String ngayLap;
    protected double tongTien;

    public PHIEU(String maPhieu, String maNV) {
        this.maPhieu = maPhieu;
        this.maNV = maNV;
        this.ngayLap = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        this.tongTien = 0;
    }

    public String getMaPhieu() { return maPhieu; }
}

// Phiếu nhập
class PHIEUNHAP extends PHIEU {
    private CHITIET_NHAP[] dsCT = new CHITIET_NHAP[0];
    private int n = 0;

    public PHIEUNHAP(String maPhieu, String maNV) {
        super(maPhieu, maNV);
    }

    public boolean themChiTiet(CHITIET_NHAP ct, DSCHITIETSP dsCTSP, DSNCC dsNCC) {
        // kiểm tra mã chi tiết tồn tại
        if (dsCTSP.timTheoMaCT(ct.getMaCTSP()) == null) {
            System.out.println("❌ Không thể thêm chi tiết nhập: mã CTSP '" + ct.getMaCTSP() + "' chưa tồn tại.");
            return false;
        }
        // nếu hợp lệ, thêm
        dsCT = Arrays.copyOf(dsCT, n + 1);
        dsCT[n++] = ct;
        tongTien += ct.getThanhTien();
        // cập nhật tồn kho (tăng)
        CHITIET_SANPHAM target = dsCTSP.timTheoMaCT(ct.getMaCTSP());
        if (target != null) target.congTon(ct.getSoLuong());
        return true;
    }

    public void xuat() {
        System.out.println("PHIEU NHAP: " + maPhieu + " | NV: " + maNV + " | Ngay: " + ngayLap);
        System.out.println("Chi tiet: ");
        System.out.printf("%-8s %6s %10s %10s\n", "MaCTSP", "SoLuong", "DonGia", "ThanhTien");
        for (int i = 0; i < n; i++) dsCT[i].xuatDong();
        System.out.printf("Tong tien: %.2f\n", tongTien);
    }
}

// Phiếu xuất
class PHIEUXUAT extends PHIEU {
    private CHITIET_XUAT[] dsCT = new CHITIET_XUAT[0];
    private int n = 0;

    public PHIEUXUAT(String maPhieu, String maNV) {
        super(maPhieu, maNV);
    }

    public boolean themChiTiet(CHITIET_XUAT ct, DSCHITIETSP dsCTSP) {
        CHITIET_SANPHAM target = dsCTSP.timTheoMaCT(ct.getMaCTSP());
        if (target == null) {
            System.out.println("❌ Không thể thêm chi tiết xuất: mã CTSP '" + ct.getMaCTSP() + "' chưa tồn tại.");
            return false;
        }
        if (!target.truTon(ct.getSoLuong())) {
            System.out.println("❌ Không đủ tồn kho cho CTSP '" + ct.getMaCTSP() + "'. Yêu cầu: " + ct.getSoLuong() + ", có: " + target.getSoLuongTon());
            return false;
        }
        dsCT = Arrays.copyOf(dsCT, n + 1);
        dsCT[n++] = ct;
        tongTien += ct.getThanhTien();
        return true;
    }

    public void xuat() {
        System.out.println("PHIEU XUAT: " + maPhieu + " | NV: " + maNV + " | Ngay: " + ngayLap);
        System.out.println("Chi tiet: ");
        System.out.printf("%-8s %6s %10s %10s\n", "MaCTSP", "SoLuong", "DonGia", "ThanhTien");
        for (int i = 0; i < n; i++) dsCT[i].xuatDong();
        System.out.printf("Tong tien: %.2f\n", tongTien);
    }
}

// ---------- Danh sách (mảng thường) ----------
class DSDIENTHOAI implements IQuanLySanPham {
    private DIENTHOAI[] ds = new DIENTHOAI[0];
    private int n = 0;

    public void them(DIENTHOAI d) {
        ds = Arrays.copyOf(ds, n + 1);
        ds[n++] = d;
    }

    @Override
    public boolean tonTaiMaSP(String maSP) {
        return timTheoMa(maSP) != null;
    }

    public DIENTHOAI timTheoMa(String maSP) {
        for (int i = 0; i < n; i++) if (ds[i].getMaSP().equalsIgnoreCase(maSP)) return ds[i];
        return null;
    }

    public void xuatTatCa() {
        System.out.println("Danh sach dien thoai:");
        System.out.printf("%-8s %-20s %-12s %10s %s\n", "MaSP", "TenSP", "Hang", "Gia", "Extra");
        for (int i = 0; i < n; i++) {
            ds[i].xuatDong();
            System.out.println();
        }
    }
}

class DSCHITIETSP {
    private CHITIET_SANPHAM[] ds = new CHITIET_SANPHAM[0];
    private int n = 0;

    // Khi thêm CTSP cần DS sản phẩm để kiểm tra mã SP tồn tại
    public boolean them(CHITIET_SANPHAM ct, IQuanLySanPham dsSanPham, IQuanLyNCC dsNCC) {
        if (!dsSanPham.tonTaiMaSP(ct.getMaSP())) {
            System.out.println("❌ Không thể thêm CTSP: mã SP '" + ct.getMaSP() + "' chưa có trong DSDIENTHOAI.");
            return false;
        }
        if (!dsNCC.tonTaiMaNCC(ct.getMaNCC())) {
            System.out.println("❌ Không thể thêm CTSP: mã NCC '" + ct.getMaNCC() + "' chưa có trong DSNCC.");
            return false;
        }
        // kiểm tra mã chi tiết trùng
        if (timTheoMaCT(ct.getMaCT()) != null) {
            System.out.println("❌ Không thể thêm CTSP: mã CT '" + ct.getMaCT() + "' đã tồn tại.");
            return false;
        }
        ds = Arrays.copyOf(ds, n + 1);
        ds[n++] = ct;
        return true;
    }

    public CHITIET_SANPHAM timTheoMaCT(String maCT) {
        for (int i = 0; i < n; i++) if (ds[i].getMaCT().equalsIgnoreCase(maCT)) return ds[i];
        return null;
    }

    public CHITIET_SANPHAM[] getAll() { return ds; }

    public void xuatTatCa() {
        System.out.println("Danh sach chi tiet san pham:");
        System.out.printf("%-8s %-8s %-8s %-12s %6s\n", "MaCT", "MaSP", "MaNCC", "Mau/DungLuong", "Ton");
        for (int i = 0; i < n; i++) ds[i].xuatDong();
    }
}

class DSNCC implements IQuanLyNCC {
    private NHACUNGCAP[] ds = new NHACUNGCAP[0];
    private int n = 0;

    public void them(NHACUNGCAP ncc) {
        if (timTheoMa(ncc.getMaNCC()) != null) {
            System.out.println("❌ NCC đã tồn tại: " + ncc.getMaNCC());
            return;
        }
        ds = Arrays.copyOf(ds, n + 1);
        ds[n++] = ncc;
    }

    public NHACUNGCAP timTheoMa(String maNCC) {
        for (int i = 0; i < n; i++) if (ds[i].getMaNCC().equalsIgnoreCase(maNCC)) return ds[i];
        return null;
    }

    @Override
    public boolean tonTaiMaNCC(String maNCC) { return timTheoMa(maNCC) != null; }

    public void xuatTatCa() {
        System.out.println("Danh sach nha cung cap:");
        System.out.printf("%-8s %-20s %-20s %12s\n", "MaNCC", "TenNCC", "DiaChi", "SDT");
        for (int i = 0; i < n; i++) ds[i].xuatDong();
    }
}

class DSPHIEUNHAP {
    private PHIEUNHAP[] ds = new PHIEUNHAP[0];
    private int n = 0;

    public void them(PHIEUNHAP p) {
        ds = Arrays.copyOf(ds, n + 1);
        ds[n++] = p;
    }

    public void xuatTatCa() {
        System.out.println("=== DANH SACH PHIEU NHAP ===");
        for (int i = 0; i < n; i++) ds[i].xuat();
    }
}

class DSPHIEUXUAT {
    private PHIEUXUAT[] ds = new PHIEUXUAT[0];
    private int n = 0;

    public void them(PHIEUXUAT p) {
        ds = Arrays.copyOf(ds, n + 1);
        ds[n++] = p;
    }

    public void xuatTatCa() {
        System.out.println("=== DANH SACH PHIEU XUAT ===");
        for (int i = 0; i < n; i++) ds[i].xuat();
    }
}

// ---------- Demo main ----------
public class QuanLyDienThoai {
    public static void main(String[] args) {
        // Khởi tạo các DS
        DSDIENTHOAI dsDT = new DSDIENTHOAI();
        DSCHITIETSP dsCTSP = new DSCHITIETSP();
        DSNCC dsNCC = new DSNCC();
        DSPHIEUNHAP dspn = new DSPHIEUNHAP();
        DSPHIEUXUAT dspx = new DSPHIEUXUAT();

        // Thêm nhà cung cấp
        dsNCC.them(new NHACUNGCAP("NCC01", "NhaCC A", "HN", "0123456789"));
        dsNCC.them(new NHACUNGCAP("NCC02", "NhaCC B", "HCM", "0987654321"));

        // Thêm sản phẩm: thường + gập (gập kế thừa)
        dsDT.them(new DIENTHOAI("SP01", "XPhone 1", "XCorp", 15000));
        dsDT.them(new DIENTHOAIGAP("SP02", "FlipZ", "ZCorp", 28000, "clamshell"));

        // Thêm chi tiết sản phẩm (chỉ khi mã SP và mã NCC tồn tại)
        System.out.println("\n-- Thêm CTSP hợp lệ --");
        dsCTSP.them(new CHITIET_SANPHAM("CT01", "SP01", "NCC01", "Den", "128GB", 5), dsDT, dsNCC);
        dsCTSP.them(new CHITIET_SANPHAM("CT02", "SP01", "NCC01", "Trang", "256GB", 2), dsDT, dsNCC);
        dsCTSP.them(new CHITIET_SANPHAM("CT03", "SP02", "NCC02", "Xanh", "256GB", 1), dsDT, dsNCC);

        System.out.println("\n-- Thêm CTSP không hợp lệ (SP chưa có) --");
        dsCTSP.them(new CHITIET_SANPHAM("CT99", "SP99", "NCC01", "Do", "64GB", 10), dsDT, dsNCC);

        System.out.println("\n-- Thêm CTSP không hợp lệ (NCC chưa có) --");
        dsCTSP.them(new CHITIET_SANPHAM("CT04", "SP01", "NCC99", "Vang", "64GB", 4), dsDT, dsNCC);

        // In danh sách hiện có
        System.out.println();
        dsDT.xuatTatCa();
        System.out.println();
        dsNCC.xuatTatCa();
        System.out.println();
        dsCTSP.xuatTatCa();

        // Tạo phiếu nhập
        PHIEUNHAP pn1 = new PHIEUNHAP("PN001", "NV01");
        // Thêm chi tiết nhập -> tự động tăng tồn kho nếu CTSP tồn tại
        pn1.themChiTiet(new CHITIET_NHAP("CT01", 10, 12000.0), dsCTSP, dsNCC);
        pn1.themChiTiet(new CHITIET_NHAP("CT03", 5, 25000.0), dsCTSP, dsNCC);
        dspn.them(pn1);

        // Tạo phiếu xuất
        PHIEUXUAT px1 = new PHIEUXUAT("PX001", "NV02");
        // Thêm chi tiết xuất -> kiểm tra tồn kho
        px1.themChiTiet(new CHITIET_XUAT("CT01", 3, 14000.0), dsCTSP); // ok
        px1.themChiTiet(new CHITIET_XUAT("CT02", 10, 20000.0), dsCTSP); // ko đủ tồn (sẽ báo)
        dspx.them(px1);

        // In phiếu
        System.out.println();
        dspn.xuatTatCa();
        System.out.println();
        dspx.xuatTatCa();

        System.out.println();
        dsCTSP.xuatTatCa(); // xem tồn kho sau PN/PX
    }
}
