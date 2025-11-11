package basicarray;

import com.sun.prism.impl.BufferUtil;

public class BasicArray {
public static void main(String[] args) {
        //playWithPrimitiveArray();
        playWithPrimitiveArrayV2();
    }
   public static void playWithPrimitiveArrayV2(){
       //double* arr = calloc(7,sizeof(double));
       
       double arr[] = new double[10];
       
       
       arr[0] = 5;
       arr[1] = 10;
       arr[2] = 15;
       
       for (int i = 0; i < arr.length; i++) 
           System.out.print(arr[i] + " ");
       System.out.println("\nPlay array with (foreach):");
       for (double x : arr) {
           System.out.print(x + " ");
       }
   }
   public static void playWithPrimitiveArray(){
       //double arr[100]; //Java cấm khai báo số lượng mảng ở trong []
       //double arr[100] = {0, 6, 5, 4, 3, 2};
       //Java cấm khai báo số lượng mảng ở trong []
       double arr[] = {0, 10, 15, 20, 30};
       arr[0]=5;
       for (int i = 0; i < 4; i++) {
           System.out.print(arr[i] +" ");
       }
       //N = {0, 1, 2, 3, 4, 5, 6,..........}
       //V x e N, x là gì?
       // bất kì x e N, x = N[0]; x = N[1]; x = N[2]; x = N[3]
       //fore :Chơi với "VỚI MỌI"
       System.out.println("\nPlay Array with(foreach):");
       for (double x : arr){
       //này phải hiểu là VỚI MỌI x e arr
       //  x = v[0]; x = v[1]; x = v[2];....
       //sout(v[i])~~~~~~~~~~~~~~ sout(x)
           System.out.print( x + " ");
       }
   } 
}
