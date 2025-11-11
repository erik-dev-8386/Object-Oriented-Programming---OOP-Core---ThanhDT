/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bookmanagement;

import data.Book;

/**
 *
 * @author PC
 */
public class BookManagement {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Book NguyenNhatAnh = new Book("Code Java", 2005, 45.5, "giáo làng");
        Book TrumJava = new  Book("Tôi làm trùm Java", 2020, 42.5, "Hoàng Ngọc Trinh");
        NguyenNhatAnh.showProfile();
        System.out.println("\nTác giả:" + NguyenNhatAnh.getAAuthor());
        TrumJava.setAYearPublish(2023);
        TrumJava.showProfile();
        System.out.println("\n");
        System.out.println("Thông tin của Giáo Làng:"+NguyenNhatAnh.toString());
        System.out.println("Thông tin lại lần nữa nè:");
        System.out.println(NguyenNhatAnh);
    }
    
}
