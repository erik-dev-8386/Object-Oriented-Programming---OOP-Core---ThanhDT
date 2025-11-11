package cacbaitoanlienquandensonguyento;

import java.util.Scanner;

public class Cacbaitoanlienquandensonguyento {

    public static void main(String[] args) {
        if(isPrime(GetAPossitiveNumber())==true)
            System.out.println("Số nguyên tố nè ^.^");
        else
            System.out.println("Không phải số nguyên tố nè ^.^");
        printPrime();
        PrintPrime(GetAPossitiveNumber());
        Print1000Prime();
}
    public static void Print1000Prime(){
        int count=0,i=1;
        while(count<=1000){
            if(isPrime(i)==true){
                System.out.print(i + " ");
                count++;
            }
            i++;
        }
    }
    public static void PrintPrime(int n){
        for (int i = 1; i <= n; i++) 
            if(isPrime(i)==true)
                System.out.print(i + " ");
        System.out.println("\n");
    }
    public static void printPrime(){
        System.out.println("Số nguyên tố từ 1 tới 1000:");
        for (int i = 1; i <= 1000; i++) 
            if(isPrime(i)==true)
                System.out.print(i + " ");
        System.out.println("\n");
    }
    public static int GetAPossitiveNumber(){
        int n;
        Scanner CodeForFun = new Scanner(System.in);
        n=CodeForFun.nextInt();
        return n;
    }
    public static boolean isPrime(int n){
        if (n<2)
          return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if(n%i==0)
                return false;
        return true;
    }
}