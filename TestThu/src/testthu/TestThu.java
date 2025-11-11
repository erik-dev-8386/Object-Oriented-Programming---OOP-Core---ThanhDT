package testthu;

import java.util.Random;
import java.util.Scanner;

public class TestThu {

    public static void main(String[] args) {
        int a;
        int b = getANumber();
        Scanner pc = new Scanner(System.in);
        do {
            System.out.print("May du doan so bao nhieu: ");
            a = Integer.parseInt(pc.nextLine());
            if (a < b) {
                System.out.print("Lớn hơn\n");
            } else if (a > b) {
                System.out.print("Nhỏ hơn\n");
            } else {
                System.out.print("Chính xác\n");
            }
        } while (a != b);
        pc.close();
    }

    public static int getANumber() {
//        Random rd = new Random();
//        return rd.nextInt();
          return 40;
    }
}
