package inputsubjectv1;

import java.util.Scanner;

public class InputSubjectV1 {
public static void main(String[] args) {
        inputSubject();
    }
public static void inputSubject(){
    String name;
    double mark;
    String nameLecturer;
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Name: ");
        name = sc.nextLine();
        
        System.out.print("Mark:  ");
        mark = sc.nextDouble();
        sc.nextLine();
        
        //buffer sẽ xuất hiện khi nhập số trước nhập chữ 
        // vì nhập sẽ bị dư phím enter và sẽ không cho nhập tiếp
        //nextLine là lấy hết mọi thứ kể cả trong buffer
        //nextDouble(),nextInt() chỉ lấy đúng định dạng còn phần dư ko care
        // vì vậy sau khi nhập số có thể lấy để lấy nốt enter
         
        System.out.print("Name Lecturer: ");
        nameLecturer = sc.nextLine();
        sc.nextInt();
        
        System.out.println("Thông tin :");
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);
        System.out.println("Lecturer: " +nameLecturer);
} 
}
