package main;
import data.Subject;
public class Stage {
    public static void main(String[] args) {
        
    }
    public static void checkObject() {
        Subject s1 = new Subject("Java", 9.0, "Giáo Làng", 10, 90);
        System.out.println("Thông tin:");
        s1.thongtin();
        Subject x =s1;
        s1 = new Subject("OOP", 10, "Hoàng Ngọc Trinh", 9, 100);
        System.out.println("Thông tin s1 lần 1:");
        x.thongtin();
        System.out.println("Thông tin s1 lần 2:");
        s1.thongtin();
        new Subject("Code", 10, "Hồ Hoàn Kiếm", 8, 80).thongtin();
    }
}
