package data;

public class Rectangle {

    private double width;
    protected double length;
    protected double area;
    private double perimeter;

    public Rectangle(double width, double length) {
        this.width = width;
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getArea() {
        return (width * length);
    }

    public double getPerimeter() {
        return ((width + length) * 2);
    }

    @Override
    public String toString() {
        return "Rectangle{" + "width=" + width + ", "
                + "length=" + length + ", "
                + "area=" + area + ", perimeter=" + perimeter + '}';
    }

    public void paint() {
        System.out.format("|RECTANGLE|%4.1f|%4.1f|%4.1f|\n",
                width, length, getArea());
    }
}
