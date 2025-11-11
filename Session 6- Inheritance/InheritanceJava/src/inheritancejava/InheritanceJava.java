package inheritancejava;

import data.Circle;
import data.Rectangle;
import data.Square;

public class InheritanceJava {

    public static void main(String[] args) {
        playWithInheritance();
    }

    public static void playWithShape() {
        Rectangle r1 = new Rectangle(4, 5);
        Square s1 = new Square(4);
        Circle c1 = new Circle(3);
        r1.paint();
        s1.paint();
        c1.paint();
        
        System.out.println("Sorting Rectangle");
        Rectangle []arr = new Rectangle[3];
        arr[0] = r1;
        arr[1] = new Rectangle(3, 4);
        arr[2] = new Rectangle(1, 2);
//        arr[3] = new Square(4);
        
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if(arr[i].getArea() > arr[j].getArea()){
                    // 20 >6
                    Rectangle tmp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = tmp;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i].paint();
        }
    }
    public static void playWithInheritance(){
        Rectangle s1 = new Square(4);
        s1.paint();
    }
}
