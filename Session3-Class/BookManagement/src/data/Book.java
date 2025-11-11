package data;
public class Book {
    private String name;
    private int YearPublish;
    private double Price;
    private String Author;
    public Book(String iName,int iYearPublish,double iPrice,String iAuthor){
        name = iName;
        YearPublish = iYearPublish;
        Price = iPrice;
        Author = iAuthor;
    }
    public void setAYearPublish(int newYearPublish){
        YearPublish = newYearPublish;
    }
    public String getAAuthor(){
        return Author;
    }
    public void showProfile(){
        System.out.printf("|%-10s|%4d|%4.1f|%-10s|",name,YearPublish,Price,Author);
    }

    @Override
    public String toString() {
//        return "Book{" + "name=" + name + ", YearPublish=" + YearPublish + ", Price=" + Price + ", Author=" + Author + '}';
          return String.format("|%-10s|%4d|%4.1f|%-10s|",name,YearPublish,Price,Author);
    }  
}
