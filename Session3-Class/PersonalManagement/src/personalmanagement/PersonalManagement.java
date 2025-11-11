package personalmanagement;

import data.Personal;

public class PersonalManagement {
    public static void main(String[] args) {
     Personal Trí = new Personal("Bùi Minh Trí", 2004, "Sinh Viên", 0, 2.0);
     Trí.thongtin();
     Personal Kiệt = new Personal("Kiệt Tuấn", 2004, "Coder", 0, 10.0);
//     Kiệt.thongtin();
     Kiệt.setJobPersonal("Sinh viên");
     Kiệt.thongtin();
     Kiệt.getYobPersonal();
    }
    
}
