import java.util.Scanner;

public class DIENTHOAITHANH extends DIENTHOAI {
    private String dangDT;
    private float doMong;
    private String chatLieu;
    private String voMay;
    public DIENTHOAITHANH(){
        super();
        dangDT="";
        doMong=0.0f;
        chatLieu="";
        voMay="";
    }
    public DIENTHOAITHANH(String maDT, String tenDT, int soLuong, float donGia, String donViTinh, String dangDT, float doMong, String chatLieu, String voMay )
    {
        super(maDT,tenDT,soLuong,donGia,donViTinh);
        this.dangDT=dangDT;
        this.doMong=doMong;
        this.chatLieu=chatLieu;
        this.voMay=voMay;
    }
    public DIENTHOAITHANH(DIENTHOAITHANH dt1)
    {
        super(dt1);
        this.dangDT=dt1.dangDT;
        this.doMong=dt1.doMong;
        this.chatLieu=dt1.chatLieu;
        this.voMay=dt1.voMay;
    }
    @Override
    public void nhapDienThoai(Scanner sc)
    {
        super.nhapDienThoai(sc);
        System.out.print("Nhap dang dien thoai:");
        dangDT=sc.nextLine();
        System.out.print("Nhap do mong(mm): ");
        doMong=Float.parseFloat(sc.nextLine());
        System.out.print("Nhap chat lieu may:");
        chatLieu=sc.nextLine();
        System.out.print("Nhap vo may: ");
        voMay=sc.nextLine();
    }
    @Override
    public void xuatDienThoai()
    {
        super.xuatDienThoai();
        System.out.println("Dien thoai dang:" + dangDT);
        System.out.println("Do mong cua may:" + doMong);
        System.out.println("Chat lieu cua may: " + chatLieu);
        System.out.println("Vo may: " + voMay);
    }
    public String getDangDT() {return dangDT;}
    public void setDangDT(String dangDT) {this.dangDT=dangDT;}
    public float getDoMong() {return doMong;}
    public void setDoMong(float doMong) {this.doMong=doMong;}
    public String getChatLieu() {return chatLieu;}
    public void setChatLieu(String chatLieu) {this.chatLieu=chatLieu;}
    public String getVoMay() {return voMay;}
    public void setVoMay(String voMay) {this.voMay=voMay;}
}
