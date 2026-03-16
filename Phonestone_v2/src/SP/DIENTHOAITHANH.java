package SP;
import CTSP.CTSP;
import input.Keyboard;

public class DIENTHOAITHANH extends DIENTHOAI {
    private String dangDT;
    private double doMong;
    private String chatLieu;
    private String voMay;

    public DIENTHOAITHANH() {
        super();
        dangDT = "";
        doMong = 0.0f;
        chatLieu = "";
        voMay = "";
    }

    public DIENTHOAITHANH(String maDT, String tenDT, int soLuong, double donGia, String donViTinh,CTSP ctsp ,String dangDT,
            double doMong, String chatLieu, String voMay) {
        super(maDT, tenDT, soLuong, donGia, donViTinh,ctsp);
        this.dangDT = dangDT;
        this.doMong = doMong;
        this.chatLieu = chatLieu;
        this.voMay = voMay;
    }

    public DIENTHOAITHANH(DIENTHOAITHANH dt1) {
        super(dt1);
        this.dangDT = dt1.dangDT;
        this.doMong = dt1.doMong;
        this.chatLieu = dt1.chatLieu;
        this.voMay = dt1.voMay;
    }

    @Override
    public void nhapDienThoai() {
        super.nhapDienThoai();
        System.out.print("Nhap dang dien thoai: ");
        dangDT = Keyboard.scanner.nextLine();
        System.out.print("Nhap do mong(mm): ");
        doMong = Keyboard.nextDoubleSafe();
        System.out.print("Nhap chat lieu may: ");
        chatLieu = Keyboard.scanner.nextLine();
        System.out.print("Nhap vo may: ");
        voMay = Keyboard.scanner.nextLine();
    }

    @Override
    public void xuatDienThoai() {
        System.out.printf("%-15s %-15s %-15s %-20s %-15s %-20s %-15s %-15s %-15s\n", "Ma Dien Thoai", "Ten dien thoai",
                "So luong", "Don gia", "Don vi tinh",
                "Dang dien thoai", "Do mong", "chat lieu", "Vo may");
        super.xuatDienThoai();
        System.out.printf("%-20s %-15s %-15s %-15s\n"," " + dangDT," " + doMong," " + chatLieu," " + voMay);

    }

    public String getDangDT() {
        return dangDT;
    }

    public void setDangDT(String dangDT) {
        this.dangDT = dangDT;
    }

    public double getDoMong() {
        return doMong;
    }

    public void setDoMong(double doMong) {
        this.doMong = doMong;
    }

    public String getChatLieu() {
        return chatLieu;
    }

    public void setChatLieu(String chatLieu) {
        this.chatLieu = chatLieu;
    }

    public String getVoMay() {
        return voMay;
    }

    public void setVoMay(String voMay) {
        this.voMay = voMay;
    }

    @Override
    public String toString() {
        return "DT," + super.toString() + "," + dangDT + "," + doMong + "," + chatLieu + "," + voMay + "," + getCtsp().toString();
    }
    
}
