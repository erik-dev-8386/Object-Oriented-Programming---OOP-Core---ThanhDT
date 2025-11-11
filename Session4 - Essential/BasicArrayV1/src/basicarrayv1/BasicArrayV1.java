package basicarrayv1;
public class BasicArrayV1 {
    public static void main(String[] args) {
        playWithArrayV1();
    }
    public static void playWithArrayV1(){
        double arr[] = new double[5];
        arr[1] = 5;
        arr[2] = 10;
        arr[3] = 15; 
        for (double x : arr) {
            System.out.print(x + " ");
        }
    }
    public static void playWithArray(){
        //double arr[100];
        //Mảng ko cho khai báo số phần tử trong mảng
        //double arr[100] = {5, 10, 15, 20, 25};
        //Mảng ko cho khai  báo số phần tử trong mảng
        double arr[] = {5, 10, 15, 20, 25};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("\nPrint arr (with fore):");
        for (double x : arr) {
            System.out.print(x + " ");
        }
        //V x e N ={1,2,3,4,5,....}
        // với mọi         
    }
}
