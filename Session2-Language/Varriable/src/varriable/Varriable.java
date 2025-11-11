package varriable;
public class Varriable {
    public static void main(String[] args) {
          playWithInteger();
          playWithDouble();
          playWithChar();
          playWithBooleans();
          playWithFor();
    }
    public static void playWithFor(){
        System.out.println("In ra 1 số từ 1 tới 100");
        for (int i = 0; i <= 100; i++) 
            System.out.print(i + " ");
        System.out.println("\n");
    }
        
    public static void playWithBooleans(){
        boolean codeJava=false;
        if(codeJava==true)
            System.out.println("Là code Java nè ^^");
        else
            System.out.println("Không là code Java nè :( ");
        }
    //Java ưu tiên Integer hơn Long
    public static void playWithInteger(){
        int a=30;
        System.out.println("a=" + a );
        long b=3_000_000_000_000L;
        System.out.println("b=" + b);
        int c=0xDA;
        System.out.println("c=" + c);
        c=010;
        System.out.println("c=" + c);
    }
    //Java ưu tiên Double hơn Float
    public static void playWithDouble(){
        double a=3.14;
        System.out.println("a=" + a);
        float b=3.14159265F;
        System.out.println("b=" + b);
    }
    public static void playWithChar(){
        char a='A';
        System.out.println("a=" + a);
        String name="Đoàn Trung Thành";   //loại data type dùng để nhập chuỗi 
        System.out.println("String:"+name);
        System.out.println("First of name:"+ name.charAt(0));
        System.out.println("Lower case of name:"+ name.toLowerCase() );
    }
}
