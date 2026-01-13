package prep4ex4;

import java.util.Scanner;

public class Building {
    private int height;
    private double area;
    private String address;

    public Building(int height, double area, String address) throws EmptyTextException, InvalidAreaException, InvalidHeightException {
        setAddress(address);
        setArea(area);
        setHeight(height);
    }

    public Building(){
        height = 0;
        area = 0.0;
        address = " ";
    }

    public int getHeight(){
        return this.height;
    }
    public double getArea(){
        return this.area;
    }
    public String getAddress(){
        return this.address;
    }

    public void setAddress(String address) throws EmptyTextException {
        if(address == null||address.trim().isEmpty()){
            throw new EmptyTextException(address);
        }
        this.address = address;
    }
    public void setHeight(int height) throws InvalidHeightException {
        if(height <= 0) throw new InvalidHeightException(height);
        this.height = height;
    }
    public void setArea(double area) throws InvalidAreaException {
        if(area <= 0) throw new InvalidAreaException(area);
        this.area = area;
    }
    public void print() {
        System.out.println("Сграда:");
        System.out.println("  Височина: " + height + " m");
        System.out.println("  Площ: " + area + " кв.м");
        System.out.println("  Адрес: " + address);
    }

    protected static int readPositiveInteger(Scanner sc) throws InvalidHeightException{
        while (true){
            String s = sc.nextLine().trim();
            try {
                int x = Integer.parseInt(s);
                if(x < 0){
                    throw new InvalidHeightException(x);
                }
            } catch (NumberFormatException e) {
                System.out.println("vuvedete polojitelno chislo");
            }
        }
    }

    protected static double readPositiveDouble(Scanner sc) throws InvalidAreaException{
        while (true){
            String s = sc.nextLine().trim();
            try {
                double x = Double.parseDouble(s);
                if(x < 0){
                    throw new InvalidAreaException(x);
                }
            } catch (NumberFormatException e) {
                System.out.println("vuvedete polojitelno chislo");
            }
        }
    }

    protected static String readNonEmptyString(Scanner sc) throws EmptyTextException{
        while (true){
            String line = sc.nextLine();
            if(line!=null&& !line.trim().isEmpty()) return line.trim();
            throw new EmptyTextException(line);
        }
    }

    public void input(Scanner sc) throws InvalidHeightException, InvalidAreaException, EmptyTextException {
        this.height = readPositiveInteger(sc);
        this.area = readPositiveDouble(sc);
        this.address = readNonEmptyString(sc);
    }

}
