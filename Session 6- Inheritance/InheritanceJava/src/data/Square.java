package data;
public class Square extends Rectangle{

    public Square(double Bao) {
        super(Bao, Bao);
    }

    
    
    public void paint(){
        System.out.format("|Square    |%4.1f|  -  | %4.1f|\n",length,getArea());
    }
    
}
