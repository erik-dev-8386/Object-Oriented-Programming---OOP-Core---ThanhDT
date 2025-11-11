package subjectmanagemnet;

import data.Subject;

public class SubjectManagemnet {
public static void main(String[] args) {
       Subject PRO = new Subject("Program Object", 5.0, "Hồ Hoàn Kiếm", 10, 90);
       PRO.thongtin();
       Subject MAD = new Subject("Toán rời rạc", 8.0, "Trần Hòa Phú", 8, 90);
       System.out.println("Name Lecture to teach MAD: " +MAD.getnameLecturer());
       MAD.setPerformance(100);
       MAD.thongtin();
    }
    
}
