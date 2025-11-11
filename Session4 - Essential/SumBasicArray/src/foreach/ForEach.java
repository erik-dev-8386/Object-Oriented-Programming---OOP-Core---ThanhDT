package foreach;
public class ForEach {
    public static void main(String[] args) {
        playWithPrimitive();
    }
    public static void playWithPrimitive(){
        int a[];
        a[] = new int[5];
        a[]={5,10,15,20,25};
        for (int i : a) 
            System.out.print(i + " ");
}
    }

