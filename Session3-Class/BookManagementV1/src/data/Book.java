package data;
public class Book {
    private String name;
    private int yearOfPublish;
    private double price;
    private String Author;

    public Book(String name, int yearOfPublish, double price, String Author) {
        this.name = name;
        this.yearOfPublish = yearOfPublish;
        this.price = price;
        this.Author = Author;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getYearOfPublish() {
        return yearOfPublish;
    }

    public void setYearOfPublish(int yearOfPublish) {
        this.yearOfPublish = yearOfPublish;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAuthor() {
        return Author;
    }

    public void setAuthor(String Author) {
        this.Author = Author;
    }

    @Override
    public String toString() {
        return "Book{" + "name=" + name + ", yearOfPublish=" + yearOfPublish + ", price=" + price + ", Author=" + Author + '}';
    }
    
}
