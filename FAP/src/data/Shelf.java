package data;

import java.util.Scanner;

public class Shelf {

    private Student[] arr = new Student[500];
    private Scanner pc = new Scanner(System.in);
    private int count = 0;

    public void AddAStudent() {
        String id, name;
        int yob;
        double gpa;

        System.out.println("The student "
                + (count + 1) + "/" + (arr.length));

        System.out.print("Please enter id: ");
        id = pc.nextLine();
        System.out.print("Please enter name: ");
        name = pc.nextLine();
        System.out.print("Please enter yob: ");
        yob = Integer.parseInt(pc.nextLine());
        System.out.print("Please enter gpa: ");
        gpa = Double.parseDouble(pc.nextLine());

        arr[count] = new Student(id, name, yob, gpa);
        count++;

    }

    public void printListStudent() {
        for (int i = 0; i < count; i++) {
            arr[i].showProfile();
        }
    }

    public void Sorting() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = i + 1; j < count; j++) {
                if (arr[i].getGPA() > arr[j].getGPA()) {
                    // 10>6
                    Student tmp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = tmp;
                }
            }
        }
        printListStudent();
    }

    public void changeInformation() {
        String change;
        int choice;
        System.out.print("Please enter the location you want to change: ");
        choice = Integer.parseInt(pc.nextLine());
        System.out.print("Please enter the content you want to change: ");
        change = pc.nextLine();
        switch (change) {
            case "id": {
                String Information;
                System.out.print("Please enter the ID you want to change: ");
                Information = pc.nextLine();
                arr[choice].setID(Information);
                printListStudent();
                break;
            }
            case "name": {
                String Information;
                System.out.print("Please enter the NAME you want to change: ");
                Information = pc.nextLine();
                arr[choice].setName(Information);
                printListStudent();
                break;
            }
            case "yob": {
                int Information;
                System.out.print("Please enter the YOB you want to change: ");
                Information = Integer.parseInt(pc.nextLine());
                arr[choice].setYob(Information);
                printListStudent();
                break;
            }
            case "gpa": {
                double Information;
                System.out.print("Please enter the GPA you want to change: ");
                Information = Double.parseDouble(pc.nextLine());
                arr[choice].setGPA(Information);
                printListStudent();
                break;
            }
        }
    }
}
