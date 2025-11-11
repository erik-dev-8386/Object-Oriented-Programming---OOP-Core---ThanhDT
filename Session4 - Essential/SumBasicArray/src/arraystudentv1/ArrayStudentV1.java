package arraystudentv1;

public class ArrayStudentV1 {

    public static void main(String[] args) {
        playWithPrimitiveV3();
    }

    public static void playWithPrimitive() {
        int a[] = {5, 10, 15, 20, 25};
        for (int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }
    }

    public static void playWithPrimitveV1() {
        int a[] = {5, 10, 15, 20, 25, 30};
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }

    public static void playWithPrimitiveV2() {
        int a[] = new int[5];
        a[0] = 5;
        a[1] = 10;
        a[2] = 15;
        a[3] = 20;
        a[4] = 25;
        for (int i = 0; i < a.length; i++) 
            System.out.print(a[i] + " ");
    }
    public static void playWithPrimitiveV3(){
        int a[] = new int[] {5,10,15,20}
        for (int i = 0; i < a.length; i++) 
            System.out.print(a[i] + " ");
    }
}
