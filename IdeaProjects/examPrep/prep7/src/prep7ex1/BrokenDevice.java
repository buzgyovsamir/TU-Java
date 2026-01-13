package prep7ex1;

import java.util.Scanner;

public class BrokenDevice extends Device{
    private static final long serialVersionUID = 1L;

    private String symptoms;
    private int days;

    public BrokenDevice(String model, String brand, double price, String symptoms, int days){
        super(model,brand,price);
        this.symptoms = symptoms;
        setDays(days);
    }

    public BrokenDevice(){
        super();
        this.symptoms = "";
        this.days = 0;
    }

    public BrokenDevice(Device d, String symptoms, int days){
        super(d.getModel(), d.getBrand(), d.getPrice());
        this.symptoms = symptoms;
        setDays(days);
    }

    public String getSymptoms(){return symptoms;}
    public int getDays(){return days;}

    public void setSymptoms(String symptoms){this.symptoms = symptoms;}
    public void setDays(int days){
        if(days < 0) days = 0;
        this.days = days;
    }

    @Override
    public String toString() {
        return "BrokenDevice{brand='" + getBrand() + "', model='" + getModel() + "', price=" + getPrice()
                + ", symptoms='" + symptoms + "', neededDays=" + days + "}";
    }

    @Override
    public void input(Scanner sc) {
        super.input(sc);
        System.out.println("Simptomi: ");
        this.symptoms = sc.nextLine().trim();
        System.out.println("Dni: ");
        this.days = readInt(sc);
        if(days < 0) days = 0;

    }

    @Override
    public void output() {
        System.out.println(toString());
    }
}
