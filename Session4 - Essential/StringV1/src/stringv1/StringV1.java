/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package stringv1;

import java.util.Scanner;

/**
 *
 * @author PC
 */
public class StringV1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String kitu,kitu1;
        int count = 0;
        Scanner pc = new Scanner(System.in);
        System.out.print("Please enter String:");
        kitu = pc.nextLine();
        System.out.print("Please enter String:");
        kitu1 = pc.nextLine().toLowerCase();
        String sentences[] = kitu.toLowerCase().split(" ");
        for (String sentence : sentences){
            if (kitu.contains(kitu1)) {
                count++; 
            }
        }
        System.out.println("Count :" +count);
}
}
