package data;
public class Subject {
    private String name;
    private double markToPass;
    private String nameLecturer;
    private int rate;
    private double performance;
    public Subject(String iname,double imarkToPass,String inameLecturer,int irate,double iperformance){
        name = iname;
        markToPass = imarkToPass;
        nameLecturer = inameLecturer;
        rate = irate;
        performance = iperformance;
    }
    public void thongtin(){
        System.out.println("Name:" + name);
        System.out.println("Mark to pass:" + markToPass);
        System.out.println("Name Lecturer: " + nameLecturer);
        System.out.println("Rate:" +rate);
        System.out.println("Performance: " + performance);
    }
    public String getnameLecturer(){
        return nameLecturer;
    }
    public void setPerformance(double newPerformance){
        performance = newPerformance;
    }

    @Override
    public String toString() {
        return "Subject{" + "name=" + name + ", markToPass=" + markToPass + ", nameLecturer=" + nameLecturer + ", performance=" + performance + '}';
    }
    
}
