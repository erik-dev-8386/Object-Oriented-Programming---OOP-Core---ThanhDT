package varriable_1;
public class Varriable_1 {
    public static void main(String[] args) {
       playWithInteger();
       playWithDouble();
       playWitCharacter();
       playWithBooleans();
       playWithFor();
    }
    public static void playWithFor(){
        for (int i = 0; i <= 10; i++)
            System.out.print(i+" ");
        System.out.println("\n");
    }
    public static void playWithBooleans(){
      boolean a=false;
      if(a==true)
            System.out.println("Xin chào");
      else
            System.out.println("Tạm biệt");
}
    public static void playWithInteger(){
        int a=21;
        System.out.println("a=" + a);
        int yob=2004;
        System.out.println("Age 1="+(2023-yob));
        long b=30_0000_0000_0000_0000L;
        System.out.println("b="+b);
    }
    public static void playWithDouble(){
        double a=10.50;
        System.out.println("a="+a);
        float b=3.1492F;
        System.out.println("b="+b);
    }    
    public static void playWitCharacter(){
        char a='A';
        System.out.println("a="+a);
        String ten="Xin chào mọi người!Mình tên Thành <3";
        System.out.println("ten:"+ten);
        System.out.println("chu cai dau tien:"+ten.charAt(4));
        System.out.println("in thuong chuoi:"+ten.toUpperCase());
    }
}
