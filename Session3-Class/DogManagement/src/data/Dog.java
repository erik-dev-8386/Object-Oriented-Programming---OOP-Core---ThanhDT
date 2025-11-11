
package data;
public class Dog {
    private String name;
    private int yob;
    private double weight;
    public Dog(String iname, int iyob, double iweight){
        name = iname;
        yob = iyob;
        weight = iweight;
    }
    public void thongtin(){
//        System.out.println("Name:" + name);
//        System.out.println("Yob:" + yob);
//        System.out.println("Weight:" + weight);
          System.out.printf("|%-10s|%4d|%4.1f|\n",name,yob,weight);
    }
}
