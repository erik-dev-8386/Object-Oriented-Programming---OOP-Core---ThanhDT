package giaiptbacnhat_ax.b_;

import java.util.Scanner;

public class GiaiPTbacnhat_axB_ {
    public static void main(String[] args) {
        int a = GetANumber();
        int b = GetAPossitiveNumber();
        System.out.printf("%dx+%d=0",a,b);
        System.out.println("\n");
        GiaiPT(a, b);
    }
    public static int GetANumber(){
        int a;
        Scanner Nhapgiatri = new Scanner(System.in);
        a = Nhapgiatri.nextInt();
        return a;
    }
    public static int GetAPossitiveNumber(){
        int a;
        Scanner Nhapgiatri = new Scanner(System.in);
        a = Nhapgiatri.nextInt();
        return a;
    }
    public static void GiaiPT(int a,int b){
        //ax+b=0 4x+0=0
        if(a==0 && b==0)
            System.out.println("PT vô số nghiệm");
        else if(a==0 && b!=0)
            System.out.println("PT Vô nghiệm");
        else if(a!=0 && b==0)
            System.out.println("x=0");
        else{
            double x=((-b)*1.0)/a;
            System.out.println("x=" + x);
        }
    }
    
}
