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
    public String getname(){
        return this.name;
    }
    public int getyob(){
        return this.yob;
    }
    public double getgpa(){
        return this.gpa;
    }
    public void setname(String name){
        this.name = name;
    }
    public void setyob(int yob){
        this.yob = yob;
    }
    public void setgpa(double gpa){
        this.gpa = gpa;
    }
    public void Information(){
        System.out.println("Name:" + name);
        System.out.println("Yob:" + yob);
        System.out.println("Gpa:" + gpa);
    }
    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", yob=" + yob + ", gpa=" + gpa + '}';
    }
    public void showProfile(){
        System.out.printf("|%-25s|%4d|%4.1f|",name,yob,gpa);
    }
}
