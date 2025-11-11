package thanh.main;

import thanh.util.MyToys;

public class Stage {
    //để nhập nhanh ta bấm psvm:tương ứng với public static void main
    //rồi tab  là ra
    public static void main(String[] args) {
        System.out.println("Pi: " + MyToys.PI);
        //do My toys là static nên có thể thay đổi giá trị giờ muốn cố định
        //ta dùng final!
//      MyToys.PI=4.0;
        System.out.println("Pi again: " + MyToys.PI);
        int n = MyToys.GetANumbers("Mời nhập:", "Mày có biết là phải nhập một số nguyên không?");
        System.out.println("n = " + n);
    }
}
