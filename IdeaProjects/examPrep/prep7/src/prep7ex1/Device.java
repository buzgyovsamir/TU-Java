package prep7ex1;

import java.io.Serializable;
import java.util.Scanner;

public class Device implements Serializable {
    private static final long serialVersionUID = 1L;

    private  String brand;
    private String model;
    private double price;

    public Device(String model, String brand, double price){
        this.brand = brand;
        this.model = model;
        setPrice(price);
    }
    public Device(){
        this.brand = "";
        this.model = "";
        this.price = 0.0;
    }


    public String getModel(){return model;}
    public String getBrand(){return brand;}
    public double getPrice(){return price;}

    public void setModel(String model){this.model= model;}
    public void setBrand(String brand){this.brand = brand;}
    public void setPrice(double price){
        if(price < 0) price = 0;
        this.price = price;
    }

    public void input(Scanner sc){
        System.out.println("Marka: ");
        this.brand = sc.nextLine().trim();
        System.out.println("Model: ");
        this.model = sc.nextLine().trim();
        System.out.println("Cena: ");
        this.price = readDouble(sc);
    }

    @Override
    public String toString() {
        return "Device{brand='" + brand + "', model='" + model + "', price=" + price + "}";
    }

    public void output(){
        System.out.println(toString());
    }

    protected static double readDouble(Scanner sc){
        while (true){
            String s = sc.nextLine();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Greshno chislo vuveddi otnovo");
            }
        }
    }
    protected static int readInt(Scanner sc){
        while (true){
            String s = sc.nextLine();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Greshno chislo vuvedi otnovo");
            }
        }
    }
}
