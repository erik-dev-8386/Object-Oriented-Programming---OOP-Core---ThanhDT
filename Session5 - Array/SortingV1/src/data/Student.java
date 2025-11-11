package data;
public class Student {
    private String name;
    private String ID;
    private int yob;
    private double gpa;
    public Student (String name,String ID,int yob,double gpa){
        this.name = name;
        this.ID = ID;
        this.yob = yob;
        this.gpa = gpa;
    }
    public String getName(){
        return this.name;
    }
    public String getID(){
        return this.ID;
    }
    public int getYob(){
        return this.yob;
    }
    public double getGPA(){
        return this.gpa;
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

    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", ID=" + ID + ", yob=" + yob + ", gpa=" + gpa + '}';
    }
    public void showProFile(){
        System.out.format("|%-25s|%-8s|%4d|%4.1f|",name,ID,yob,gpa);
    }
    
}
