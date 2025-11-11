package data;
public class Student {
    private String name;
    private double gpa;
    private int yob;
    public Student(String name,double gpa,int yob){
        this.name=name;
        this.gpa=gpa;
        this.yob=yob;
    }   
    public String getname(){
        return this.name;
    }
    public double getgpa(){
        return this.gpa;
    }
    public int getyob(){
        return this.yob;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setGPA(double gpa){
        this.gpa = gpa;
    }
    public void setYob(int yob){
        this.yob = yob;
    }

    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", gpa=" + gpa + ", yob=" + yob + '}';
    }
    
}
  
