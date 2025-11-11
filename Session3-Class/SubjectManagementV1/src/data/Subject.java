package data;
public class Subject {
    String name;
    double markToPass;
    String nameLecturer;
    int rate;
    public Subject(String name,double markToPass,String nameLecturer,int rate){
        this.name = name;
        this.markToPass = markToPass;
        this.nameLecturer = nameLecturer;
        this.rate = rate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMarkToPass() {
        return markToPass;
    }

    public void setMarkToPass(double markToPass) {
        this.markToPass = markToPass;
    }

    public String getNameLecturer() {
        return nameLecturer;
    }

    public void setNameLecturer(String nameLecturer) {
        this.nameLecturer = nameLecturer;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    @Override
    public String toString() {
        return "Subject{" + "name=" + name + ", markToPass=" + markToPass + ", nameLecturer=" + nameLecturer + ", rate=" + rate + '}';
    }
    
}
