package inputsubject;

import java.util.Scanner;

public class InputSubject {
public static void main(String[] args) {
            InputSubject();
    }
    public static void InputSubject(){
        String name;
        double Mark;
        String nameLecturer;
        //câu lệnh để nhập dữ liệu từ bàn phím
        Scanner BanPhim = new Scanner(System.in);
        
        System.out.print("Name: ");
        name = BanPhim.nextLine();
        
        System.out.print("Mark:  ");
        Mark = BanPhim.nextDouble();
        
        System.out.println("Name Lecturer: ");
        nameLecturer = BanPhim.nextLine();
        
        System.out.println("Thông tin :");
        System.out.println("Name: " + name);
        System.out.println("Mark: " + Mark);
        System.out.println("Lecturer: " +nameLecturer);
    }
}
