/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author PC
 */
public class Program {
    public static void main(String[] args) {
        int a=1; // truyền tham chiếu
        int b=a;
        System.out.println(a);
        
        Student trungThanh = null, giaBao = null;
        //truyền tham trị
        trungThanh = new Student();
        trungThanh.id = "SE185105";
        trungThanh.fullName = "Doan Trung Thanh";
        trungThanh.printInfo();
        
        giaBao = new Student();
        giaBao.id = "SE182185";
        giaBao.fullName = "Nguyen Gia Bao";
        giaBao.printInfo();
        
        
    }
    
}
