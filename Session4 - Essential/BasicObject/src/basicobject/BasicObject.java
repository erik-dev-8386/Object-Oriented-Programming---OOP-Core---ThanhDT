package basicobject;

import data.Student;
import java.util.Scanner;

public class BasicObject {

    public static void main(String[] args) {
//        Object();
        ObjectArray();
    }

    public static void Object() {
        Student s1 = new Student("Nguyen Van An", 2004, 9.0);
        s1.Information();
    }

    public static void ObjectArray() {
        Student x[] = new Student[10];
        x[0] = new Student("Tran Van Cuong", 2001, 8.0);
        x[1] = new Student("Thinh Vo", 2003, 9.0);
        x[2] = new Student("Kiem Ho", 1990, 10.0);
    }
    public static void playWithArrayyObject(){
        Scanner pc = new Scanner(System.in);
        Student x[] = new Student[5];
        
}
}
