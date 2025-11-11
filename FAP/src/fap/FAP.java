package fap;

import data.Shelf;
import java.util.Scanner;

public class FAP {
public static void main(String[] args) {
        int choice;
        Scanner pc = new Scanner(System.in);
        Shelf tuSE = new Shelf();
        Shelf tuGD = new Shelf();
        do{
            printMenu();
            System.out.print("Please enter choice: ");
            choice = Integer.parseInt(pc.nextLine());
            switch(choice){
                case 1:{
                    tuSE.AddAStudent();
                    tuSE.AddAStudent();
//                    tuSE.AddAStudent();
                    break;
                }
                case 2:{
                    tuGD.AddAStudent();
                    tuGD.AddAStudent();
                    tuGD.AddAStudent();
                    break;
                }
                case 3:{
                    tuSE.printListStudent();
                    break;
                }
                case 4:{
                    tuGD.printListStudent();
                    break;
                }
                case 5:{
                    tuSE.Sorting();
                    break;
                }
                case 6 :{
                    tuGD.Sorting();
                    break;
                }
                case 7 :{
                    tuSE.changeInformation();
                    break;
                }
                case 8 :{
                    tuGD.changeInformation();
                    break;
                }
                case 9 :{
                    System.out.println("Thank you to use app");
                    break;
                }
        }
        }while(choice >=1 && choice < 9);
}
    public static void printMenu(){
        System.out.print("=====================================\n");
        System.out.print("1. Add a student SE major           =\n");
        System.out.print("2. Add a student GD major           =\n");
        System.out.print("3. PrintList Student SE Major       =\n");
        System.out.print("4. PrintList Student GD Major       =\n");
        System.out.print("5. Sorting Student SE Major         =\n");
        System.out.print("6. Sorting Student GD Major         =\n");
        System.out.print("7. Change Information SE Major      =\n");
        System.out.print("8. Change Information GD Major      =\n");
        System.out.print("9. Exit                             =\n");
        System.out.print("=====================================\n");
    }
    
}

