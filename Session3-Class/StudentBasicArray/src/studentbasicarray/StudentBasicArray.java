package studentbasicarray;

import data.Student;

public class StudentBasicArray {
public static void main(String[] args) {
//        playWithObject();
          playWithSortArray();
    }
    public static void playWithSortArray(){
        Student arr[] = new Student[2];
        arr[0] = new Student("An Nguyen", 2004, 4.0, 40);
        arr[1] = new Student("Binh Le", 2003, 3.0, 30);
        if(arr[0].getGPA()>arr[1].getGPA()){
            Student x;
            x = arr[0]; // x =4.0
            arr[0] = arr[1]; //arr[0] = 3.0
            arr[1] = x;
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i].Information();
        }

    }
    public static void playWithObjectArrayV1(){
        Student arr[] = new Student[3];
        arr[0] = new Student("An Nguyen", 2004, 4.0, 40);
        arr[1] = new Student("Binh Le", 2009, 9.0, 90);
        for (Student x : arr) {
            System.out.println(x);
        }
    }
    public static void playWithObjectArray(){
        Student arr[] = new Student[3];
        arr[0] = new Student("An Nguyen", 2004, 4.0, 40);
        arr[1] = new Student("Binh Le", 2009, 9.0, 90);
        arr[2] = new Student("Cuong Vo", 2008, 8.0, 80);
        for (int i = 0; i < arr.length; i++) {
            arr[i].Information();
        }
    }
    public static void playWithObject(){
        Student s1 = new Student("An Nguyen", 2004, 6.0, 90);
        s1.Information();
        System.out.println("\nGPA:" +s1.getGPA());
        s1.setPerformance(100);
        s1.Information();
        System.out.println("\nTo string:" +s1.toString());
    }
}
