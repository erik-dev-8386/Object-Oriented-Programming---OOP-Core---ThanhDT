package tinhtong1.n;

import java.util.Scanner;

public class Tinhtong1N {

    public static void main(String[] args) {
        int n;
        Scanner pc = new Scanner(System.in);
        System.out.print("Please enter n:");
        n = pc.nextInt();
        System.out.println("Sum:" + SumFor1toN(n));
    }

    public static int SumFor1toN(int n) {
        int sum = 0;
        Scanner pc = new Scanner(System.in);
        while(n>100){
            System.out.println("Please try again!");
            System.out.print("Please enter n:");
            n = pc.nextInt();
        }
        for (int i = 1; i <= n; i++) 
            sum += i;
        return sum;
    }
}
