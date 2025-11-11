package subjectmanagementv1;

import data.Subject;
import java.util.Scanner;

public class SubjectManagementV1 {
public static void main(String[] args) {
        inputSubject();
    }
public static void inputSubject(){
    String name;
    double markToPass;
    String nameLecturer;
    int rate;
    Scanner BanPhim = new Scanner(System.in);
    System.out.print("Name: ");
    name = BanPhim.nextLine();
    
    System.out.print("Name Lecturer: ");
    nameLecturer = BanPhim.nextLine();
    
    System.out.print("Mark to Pass: ");
    markToPass = BanPhim.nextDouble();
    
    System.out.print("Rate :");
    rate = BanPhim.nextInt();
    
    Subject x = new Subject(name, markToPass, nameLecturer, rate);
    System.out.println("Name :" +name);
}    
}
