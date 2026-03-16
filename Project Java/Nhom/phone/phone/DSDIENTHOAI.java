import java.util.Scanner;
public class DSDIENTHOAI {
    private DIENTHOAI[] danhsach;
    private int soLuong;
    private final int MAX=100;
    public DSDIENTHOAI(){
        danhsach = new DIENTHOAI[MAX];
        soLuong=0;
    }
    public void nhapDSDIENTHOAI(Scanner sc, int n)
    {
        for(int i = 0; i<n; i++)
        {
            System.out.println("Nhap san pham thu" + (i+ 1) + ":");
            System.out.print("Chon loai dien thoai (1: Dang gap, 2: Dang thanh): ");
        int loai = Integer.parseInt(sc.nextLine());
            
        DIENTHOAI sp;
        if (loai == 1) {
            sp = new DIENTHOAIGAP(); // Dạng gập
        } else {
            sp = new DIENTHOAITHANH(); // Dạng thanh
        }
            sp.nhapDienThoai(sc);
            themDienThoai(sp);
        }
    }
    public void themDienThoai(DIENTHOAI sp)
    {
        if(soLuong < MAX) {
            danhsach[soLuong] = sp;
            soLuong++;
            System.out.println("Da them san pham");
        }
        else{
            System.out.println("Danh sach day");
        }
    }
    public void xoaDienThoaiTheoMa(String maDT)
    {
        boolean found=false;
        for(int i = 0; i < soLuong;i++) {
            if(danhsach[i].getMaDT().toLowerCase().compareTo(maDT.toLowerCase()) == 0) {
                for(int j=i; j<soLuong-1; j++) {
                    danhsach[j] = danhsach[j+1];
                }
                danhsach[soLuong-1] =null;
                soLuong--;
                found=true;
                System.out.println("Da xoa san pham co ma:" + maDT);
                break;
            }
        }
        if(!found) {
            System.out.println("Khong tim thay ma dien thoai");
        }
    }
    public void suaDienThoai(String maDT, Scanner sc)
    {
        boolean found = false;
        for(int i = 0; i<soLuong; i++){
            if(danhsach[i].getMaDT().toLowerCase().compareTo(maDT.toLowerCase())==0){
                System.out.println("Nhap thong tin moi cho san phham: ");
                danhsach[i].nhapDienThoai(sc);
                found =true;
                System.out.println("Da sua thong tin san pham");
                break;
            }
        }
        if(!found){
            System.out.println("Khong tim thay ma san pham");
        }
    }
    public DIENTHOAI timKiemDienThoaiTheoMa(String maDT)
    {
        for(int i = 0; i < soLuong; i++)
        {
            if(danhsach[i].getMaDT().toLowerCase().compareTo(maDT.toLowerCase())==0) {
                return danhsach[i];
            }
        }
        return null;
    }
    public void xuatDanhSach()
    {
        System.out.println("\nDanh sach san pham:");
        for(int i = 0; i < soLuong;i++){
            System.out.println("San pham thu" + (i+1) + ":");
            danhsach[i].xuatDienThoai();
        }
    }
}
