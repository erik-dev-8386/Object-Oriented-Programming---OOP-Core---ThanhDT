package medicinemanagement;

import data.Medicine;

public class MedicineManagement {
    public static void main(String[] args) {
        Medicine s1 = new Medicine();
        s1.Accept();
        s1.IncreaseQuantity(50);
        s1.Print();
        s1.Print("Code");
        s1.Print("Code", "Name");
    }

}
