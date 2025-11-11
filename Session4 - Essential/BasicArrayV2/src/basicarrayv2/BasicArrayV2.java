package basicarrayv2;

import data.Student;

public class BasicArrayV2 {
    public static void main(String[] args) {
        Student();
    }
    public static void Student() {
      Student S1 = new Student("Nguyen Gia Bao", 9.0, 2004);
      System.out.println("Yob :" +S1.getyob() );
      S1.setGPA(10.0);
      System.out.println("String:" +S1.toString());
    }    
   

}
