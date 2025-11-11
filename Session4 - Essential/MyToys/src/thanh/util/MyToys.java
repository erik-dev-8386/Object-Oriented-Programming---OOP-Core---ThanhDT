package thanh.util;

import com.sun.org.apache.bcel.internal.generic.GOTO;
import java.util.Scanner;

public class MyToys {
    public static final double PI = 3.14;
    private static Scanner sc = new Scanner(System.in);
    public static int GetANumbers(String msg,String errorMsg){
        int n;
        while(true){
            try {
                System.out.print(msg);
                n = Integer.parseInt(sc.nextLine());
                return n;
        } catch (NumberFormatException e) {
                System.out.println(errorMsg);
        }
    }
}
    
    public static int GetANumber(){
        int n;
        Scanner sc = new Scanner(System.in);
        while(true){
            try {
                System.out.print("Please enter input:");
                n = Integer.parseInt(sc.nextLine());
                break;
        } catch (NumberFormatException e) {
                System.out.println("Do ku know input integer n>0?");
        }
    }
    return n;
}
}