package data;
public class Circle {
    private double radius;
    private double area;
    public static final double pi = 3.14;
    public Circle(double radius){
        this.radius = radius;
    }
    public double getRadius(){
        return radius;
    }
    public void setRadius(double radius){
        this.radius = radius;
    }
    public double getArea(){
        return pi*Math.pow(radius, 2);
    }

    @Override
    public String toString() {
        return "Circle{" + "radius=" + radius + ", area=" + area + '}';
    }
    public void paint(){
        System.out.format("|Circle   |%4.1f|  - |%4.1f|\n",radius,getArea());
    }
}
