package nhapxuatdulieujava;

import java.util.Scanner;

public class NhapxuatdulieuJava {
    public static void main(String[] args) {
        playWithFor();
        playWithFor(6);
        playWithFor(GetAPossitiveNumber());
    }
    public static void playWithFor(){
        for (int i = 1; i <= 10; i++) 
            System.out.print(i + " ");
        System.out.println("\n");
    }
    public static void playWithFor(int n){
        for (int i = 1; i <= n; i++) 
            System.out.print(i+ " ");
        System.out.println("\n");
    }
    public static int GetAPossitiveNumber(){
        int n;
        Scanner Nhậpdữliệu= new Scanner(System.in);
        n=Nhậpdữliệu.nextInt();
        return n;
    }
}
