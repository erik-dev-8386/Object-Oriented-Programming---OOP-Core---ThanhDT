package data;

import java.util.Scanner;

public class Medicine {

    private String code;
    private String name;
    private String manufacturer;
    private double price;
    private int quantity;
    private String date;
    private String expireDate;
    private int batchNumber;
    private Scanner sc = new Scanner(System.in);
    public Medicine(){
        code = null;
        name = null;
        manufacturer = null;
        price = 0;
        quantity = 0;
        date = null;
        date = null;
        expireDate = null;
        batchNumber = 0;
    }
    public Medicine(String code, String name, String manufacturer, double price,
            int quantity, String date, String expireDate,
            int batchNumber) {
        this.code = code;
        this.name = name;
        this.manufacturer = manufacturer;
        this.price = price;
        this.quantity = quantity;
        this.date = date;
        this.expireDate = expireDate;
        this.batchNumber = batchNumber;
    }
    public int IncreaseQuantity(int number) {
        return this.quantity += number;
    }
    
    public void Print(String  code,String name){
        System.out.print("\nCode:" +code);
        System.out.print("\nName:" +name);
        System.out.print("\nExpiry:" +expireDate);
        System.out.print("\nManufaturered date:" +date);
    }
    public void Print(String code){
        System.out.print("\nCode:" +code);
        System.out.print("\nQuantity:" +quantity);
    }
    public void Print() {
        System.out.print("Code:" + code);
        System.out.print("\nName:" + name);
        System.out.print("\nManufacturer:" + manufacturer);
        System.out.print("\nPrice:" + price);
        System.out.print("\nQuantity:" + quantity);
        System.out.print("\nDate:" + date);
        System.out.print("\nExpireDate:" + expireDate);
        System.out.print("\nBatchNumber:" + batchNumber);
    }
    public void Accept() {
        
        System.out.print("Please enter code:");
        code = sc.nextLine();

        System.out.print("\nPlease enter name:");
        name = sc.nextLine();

        System.out.print("\nPlease enter Manufacturer:");
        manufacturer = sc.nextLine();

        System.out.print("\nPlease enter Price:");
        price = Double.parseDouble(sc.nextLine());

        System.out.print("\nPlease enter quantity:");
        quantity = Integer.parseInt(sc.nextLine());

        System.out.print("\nPlease enter Date:");
        date = sc.nextLine();

        System.out.print("\nPlease enter ExpireDate:");
        expireDate = sc.nextLine();

        System.out.print("\nPlease enter batchNumber :");
        batchNumber = Integer.parseInt(sc.nextLine());
    }

}
