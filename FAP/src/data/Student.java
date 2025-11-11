package data;
public class Student {
    private String id;
    private String name;
    private int yob;
    private double gpa;
    public Student(){
        id = "";
        name = "";
        yob = 0;
        gpa = 0;
    }
    public Student(String id,String name,int yob,double gpa){
        this.id = id;
        this.name = name;
        this.yob = yob;
        this.gpa = gpa;
    }
    public String getID(){
        return id;
    }
    public void setID(String id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public int getYob(){
        return yob;
    }
    public void setYob(int yob){
        this.yob = yob;
    }
    public double getGPA(){
        return gpa;
    }
    public void setGPA(double gpa){
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return "Student{" + "id=" + id + ", name=" + name +
                ", yob=" + yob + ", gpa=" + gpa + '}';
    }
    public void showProfile(){
        System.out.format("|%8s|%-25s|%4d|%4.1f|\n",id,name,yob,gpa);
    }
    
}
