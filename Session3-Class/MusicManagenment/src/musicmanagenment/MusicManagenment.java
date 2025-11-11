package musicmanagenment;
import data.Music;
public class MusicManagenment {
public static void main(String[] args) {
        Music NNCA = new Music("Nơi này có anh", 2022, "Sky", 50.6);
        System.out.println("Aurthor :  " +NNCA.getAurthor());
        NNCA.setAurthor("Sơn Tùng");
        System.out.println("Thông tin: " +NNCA.toString());
    }
    
}
