package inputsubjectv3_nhapcachon;
import java.util.Scanner;
public class InputSubjectV3_Nhapcachon {
public static void main(String[] args) {
        inputSubject();
    }
public static void inputSubject(){
    String name;
    double mark = 0;
    String nameLecturer;
    Scanner sc = new Scanner(System.in);
    
    System.out.print("Name: ");
    name = sc.nextLine();
        
    // để ngừa lệnh cà chớn ta dùng cặp lệnh try-catch.
    // trong đó câu lệnh trong try là câu lệnh cà chớn
    // còn catch là câu thông báo lỗi màu đỏ
    //buffer sẽ xuất hiện khi nhập số trước nhập chữ
    // vì nhập sẽ bị dư phím enter và sẽ không cho nhập tiếp
    //dùng kiểu dữ liệu để bọc nó lại gọi LÀ TRAI BAO
    //parse: phân rã
    while(12<24){
    try {
        System.out.print("Mark :");
        mark = Double.parseDouble(sc.nextLine());
        break;
    } catch (NumberFormatException e) {
        System.out.println("Mời bạn nhập lại");
    }
}
        System.out.print("Name Lecturer: ");
        nameLecturer = sc.nextLine();
    
        System.out.println("Thông tin :");
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);
        System.out.println("Lecturer: " + nameLecturer);
} 
}


