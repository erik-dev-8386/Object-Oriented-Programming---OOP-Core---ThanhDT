package data;

import java.util.Scanner;

public class Shelf {

    private Student[] arr = new Student[500];
    private Scanner pc = new Scanner(System.in);
    private int count = 0;

    public void getAStudent() {
        String id, name;
        int yob = 0;
        double gpa = 0;
        System.out.print("Plese enter id: ");
        id = pc.nextLine();
        System.out.print("Please enter name: ");
        name = pc.nextLine();
        try {
            System.out.print("Please enter yob: ");
            yob = Integer.parseInt(pc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Do ku know yob have 4 number?");
        }
        try {
            System.out.print("Please enter gpa: ");
            gpa = Double.parseDouble(pc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Do ku know gpa >1.0 && gpa <= 10.0");
        }
        arr[count] = new Student(name, id, yob, gpa);
        count++;
    }

    public void Output() {
        for (int i = 0; i < count; i++) {
            arr[i].showProFile();
        }
    }

    public void Sorting() {
        Student temp;
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (arr[i].getGPA() > arr[j].getGPA()) {
                    // 9>6
                    temp = arr[j];//temp=6
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }
}
