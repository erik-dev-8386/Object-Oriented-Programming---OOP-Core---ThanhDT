package sorting;

import data.Student;
import java.util.Scanner;

public class Sorting {
public static void main(String[] args) {
      playWithSortingObject();
    }
    public static void playWithSortingObject(){
        Scanner pc = new Scanner(System.in);
        int count,yob;
        double gpa;
        String name;
        System.out.print("How many student do you want to import ? ");
        count = Integer.parseInt(pc.nextLine());
        Student []arr = new Student[count];
        for (int i = 0; i < count; i++) {
            System.out.println("Please enter the student " +(i+1) + "/" +count);
            System.out.print("Please enter name: ");
            name = pc.nextLine();
            System.out.print("Please enter yob: ");
            yob = Integer.parseInt(pc.nextLine());
            System.out.print("Please enter gpa:");
            gpa = Double.parseDouble(pc.nextLine());
            
            arr[i] = new Student(name, yob, gpa);
        }
        Student t;
        for (int i = 0; i < count - 1; i++) {
            for (int j = i+1; j < count; j++) {
                if(arr[i].getGpa() > arr[j].getGpa()){
                    //9 > 4
                    t = arr[i]; // t = 9
                    arr[i] = arr[j]; //arr[i]=4
                    arr[j] = t;
                }
            }
        }
        for (Student x : arr) {
            x.showProfile();
        }
    }
    public static void playWithObjectArray(){
        Scanner pc = new Scanner(System.in);
        int count,yob;
        double gpa;
        String name;
        System.out.print("How many student do you want to import? ");
        count = Integer.parseInt(pc.nextLine());
        Student []arr = new Student[count];
        for (int i = 0; i < count; i++) {
            System.out.println("Please enter student " +(i+1) + "/" +count);
            
            System.out.print("Please enter name: ");
            name = pc.nextLine();
            System.out.print("Please enter yob: ");
            yob = Integer.parseInt(pc.nextLine());
            System.out.print("Please enter gpa: ");
            gpa = Double.parseDouble(pc.nextLine());
            
            arr[i] = new Student(name, yob, gpa);
        }
        for (Student x : arr) {
            x.showProfile();
        }
    }
}
