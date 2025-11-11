package data;
public class Personal {
    private String name;
    private int yob;
    private String Job;
    private int age;
    private double Mark;
    public Personal(String iName,int iyob,String iJob,int iage,double iMark){
        name = iName;
        yob = iyob;
        Job = iJob;
        age = 2023 - iyob;
        Mark = iMark;   
    }
    public void thongtin(){
        System.out.println("Name :" +name);
        System.out.println("Yob :" +yob);
        System.out.println("Job :" +Job);
        System.out.println("Age :" +age);
        System.out.println("Mark:" +Mark);
    }
    public void setJobPersonal(String newJob){
        Job = newJob;
    }
    public void getYobPersonal(){
        System.out.println("Năm sinh:"+yob);
    }
}
