/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bookmanagementv1;

import data.Book;
import java.util.Scanner;

/**
 *
 * @author PC
 */
public class BookManagementV1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        GetABook();
    }
    public static void GetABook(){
        String name;
        int yearOfPublish;
        double Price;
        String Author;
        Scanner BanPhimCuaTui = new Scanner(System.in);
        System.out.println("Name:");
        name = BanPhimCuaTui.nextLine();
        System.out.println("Author:");
        Author = BanPhimCuaTui.nextLine();
        System.out.println("Year of Publish:");
        yearOfPublish = BanPhimCuaTui.nextInt();
        System.out.println("Price:");
        Price = BanPhimCuaTui.nextDouble();
        Book GiaoLang = new Book(name, yearOfPublish, Price, Author);
        System.out.println("Thông tin:"+GiaoLang.toString());
        
    }
    
}
