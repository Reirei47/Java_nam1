import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        // thêm phần tử thoải mái
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Danh sach" + list);

        // truy cập phần tử
        System.out.println("Phan tu dau tien" + list.get(0));

        // thay đổi giá trị
        list.set(1, 99);  // thay 20 bằng 99
        System.out.println("Danh sach sau khi xua: " + list);

        // xóa phần tử
        list.remove(2);
        System.out.println("Danh sach sau khi xoa: " + list);
    }
}