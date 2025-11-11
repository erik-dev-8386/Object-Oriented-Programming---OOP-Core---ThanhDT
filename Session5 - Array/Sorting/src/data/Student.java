package data;
public class Student {
    private String name;
    private int yob;
    private double gpa;
    public Student(String name,int yob,double gpa){
        this.name = name;
        this.yob = yob;
        this.gpa = gpa;
    }
    public String getName(){
        return this.name;
    }
    public int getYob(){
        return this.yob;
    }
    public double getGpa(){
        return this.gpa;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setYob(int yob){
        this.yob = yob;
    }
    public void setGpa(double gpa){
        this.gpa = gpa;
    }
 
 

    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", yob=" + yob + ", gpa=" + gpa + '}';
    }

   
    
    public void showProfile(){
        System.out.format("\n|%-25s|%4d|%4.1f|",name,yob,gpa);
    }
}
