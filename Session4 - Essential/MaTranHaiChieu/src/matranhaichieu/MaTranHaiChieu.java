package matranhaichieu;

import java.util.Scanner;

public class MaTranHaiChieu {
    public static void main(String[] args) {
        playWithMatrix(2, 2);
    }
    public static void playWithMatrix(int rows, int columns){
        int arr[][] = new int[rows][columns];
        int sum=0;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i <= rows; i++) 
            for (int j = 0; j <= columns; j++) {
                System.out.print("Please enter the arr:");
                arr[i][j] = sc.nextInt();
                sum += arr[i][j];
            }
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= columns; j++) {
                System.out.print(arr[i][j] + " 2");
            }
            System.out.println("\n");
        }
        System.out.println("Sum:" +sum);
}   
        }
