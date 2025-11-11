package data;
public class Student {
    private String name;
    private int yob;
    private double gpa;
    private double performance;
    public Student(String name,int yob,double gpa,double performance){
        this.name = name;
        this.yob = yob;
        this.gpa = gpa;
        this.performance = performance;
    }
    public String getName(){
        return this.name;
    }
    public int getYob(){
        return this.yob;
    }
    public double getGPA(){
        return this.gpa;
    }
    public double getPerformance(){
        return this.performance;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setYob(int yob){
        this.yob = yob;
    }
    public void setGPA(double gpa){
        this.gpa = gpa;
    }
    public void setPerformance(double performance){
        this.performance = performance;
    }

    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", yob=" + yob + ", gpa=" + gpa + ", performance=" + performance + '}';
    }
    public void Information(){
        System.out.format("|%-25s|%4d|%4.1f|%4.1f|\n",name,yob,gpa,performance);
    }
}
