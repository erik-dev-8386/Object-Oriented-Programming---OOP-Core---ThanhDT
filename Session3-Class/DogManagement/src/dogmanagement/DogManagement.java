
package dogmanagement;

import data.Dog;

public class DogManagement {

    public static void main(String[] args) {
       Dog Hubacachi =  new Dog("Thiên thần Java", 2002, 1.5);
       Dog Milu = new Dog("Ác Mộng OOP", 2003 , 2.5);
       Dog Xuki = new Dog("Nỗi sợ code", 2005, 0.5);
       Dog Meki = new Dog("Địa Ngục Java", 2007, 4.0);
       Hubacachi.thongtin();
       Milu.thongtin();
       Xuki.thongtin();
       Meki.thongtin();
    }
    
}
