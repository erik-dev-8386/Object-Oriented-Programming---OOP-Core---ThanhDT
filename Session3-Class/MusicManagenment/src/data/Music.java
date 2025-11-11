package data;
public class Music {
    private String name;
    private int Yob;
    private String Aurthor;
    private double price;
    public Music(String name,int yob,String Aurthor,double price){
        this.name = name;
        this.Yob = yob;
        this.Aurthor = Aurthor;
        this.price = price;
    }

    public String getAurthor() {
        return Aurthor;
    }

    public void setAurthor(String Aurthor) {
        this.Aurthor = Aurthor;
    }
    @Override
    public String toString() {
        return "Music{" + "name=" + name + ", Yob=" + Yob + ", Aurthor=" + Aurthor + ", price=" + price + '}';
    }
}
