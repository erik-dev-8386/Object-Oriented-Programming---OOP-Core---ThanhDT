package inputsubjectv2;
import java.util.Scanner;
public class InputSubjectV2 {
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
        mark = Double.parseDouble(sc.nextLine());
                
        
        //buffer sẽ xuất hiện khi nhập số trước nhập chữ 
        // vì nhập sẽ bị dư phím enter và sẽ không cho nhập tiếp
        //dùng kiểu dữ liệu để bọc nó lại gọi LÀ TRAI BAO
        //parse: phân rã
        
        
        System.out.print("Name Lecturer: ");
        nameLecturer = sc.nextLine();
        sc.nextInt();
        
        System.out.println("Thông tin :");
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);
        System.out.println("Lecturer: " +nameLecturer);
} 
}
