package prep7ex1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Service implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Device> healthyDevices;
    private List<BrokenDevice> brokenDevices;

    public Service(){
        healthyDevices = new ArrayList<>();
        brokenDevices = new ArrayList<>();
    }

    public void printAll(){
        System.out.println("Zdravi ustroistva:");
        if(healthyDevices.isEmpty()) System.out.println("nqma");
        else {
            int i = 1;
            for(Device d : healthyDevices){
                System.out.println(i + ". ");
                d.output();
                i++;
            }
        }

        System.out.println("Strosheni ustroistva");
        if(brokenDevices.isEmpty()) System.out.println("nqma");
        else {
            int i = 1;
            for(BrokenDevice bd: brokenDevices){
                System.out.println(i + ". ");
                bd.output();
                i++;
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

    public void enterDevice(Scanner sc) {
        System.out.println("Въвеждане на устройство.");
        System.out.println("1 - Обикновено устройство");
        System.out.println("2 - Повредено устройство");

        int choice = readInt(sc);

        switch (choice) {
            case 1: {
                Device d = new Device();
                d.input(sc);
                healthyDevices.add(d);
                System.out.println("Добавено здраво устройство.");
                break;
            }
            case 2: {
                BrokenDevice bd = new BrokenDevice();
                bd.input(sc);
                brokenDevices.add(bd);
                System.out.println("Добавено повредено устройство.");
                break;
            }
            default:
                System.out.println("Невалиден избор.");
        }
    }

    public void addNewDevice(Device d){
        if(d!= null) healthyDevices.add(d);
    }

    public boolean acceptBrokenDevice(String brand, String model, String symptoms, int days){
        int healthyIdx = findHealthyIndex(brand, model);
        if(healthyIdx == -1) return false;

        Device d = healthyDevices.get(healthyIdx);
        healthyDevices.remove(d);
        brokenDevices.add(new BrokenDevice(d, symptoms, days));
        return true;
    }

    public boolean transferFixedToHealthy(String brand, String model){
        int fixedIdx= findBrokenIndex(brand, model);
        if(fixedIdx == 1) return false;

        BrokenDevice bd = brokenDevices.get(fixedIdx);
        brokenDevices.remove(bd);
        healthyDevices.add(new Device(bd.getModel(), bd. getBrand(), bd.getPrice()));
        return true;
    }

    public void printAllWithSymptom(String symptom){
        System.out.println("vsichki schuppeni ustroistva sus simptoma" + symptom);
        boolean found = false;
        for(BrokenDevice b : brokenDevices){
            if(b.getSymptoms() != null && b.getSymptoms().toLowerCase().contains(symptom.toLowerCase())){
                System.out.println(b.toString());
                found = true;
            }
        }

        if(!found){
            System.out.println("nqma suvpadenie");
        }
    }

    public double calcTotalPrice(){
        double sum = 0;
        for (Device d: healthyDevices) sum += d.getPrice();
        for(BrokenDevice bd : brokenDevices) sum += bd.getPrice();
        return sum;
    }

    public double calcPotentialRepairIncome(double pricePerDay){
        double income = 0;
        if(pricePerDay <= 0) pricePerDay = 0;
        for(BrokenDevice bd: brokenDevices) income += bd.getDays() * pricePerDay;
        return income;
    }

    public void saveToFile(String fileName){
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))){
            oos.writeObject(this);
        } catch (IOException e) {
            System.out.println("vuznikna greshka");
        }
    }

    public static Service loadFromFile(String fileName){
        File f = new File(fileName);
        if(!f.exists()) return new Service();

        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            Object o = ois.readObject();
            return (Service) o;
        } catch (IOException e) {
            System.out.println("Vuznikna greshka");
        } catch (ClassNotFoundException e) {
            System.out.println("nqma takuv klas");
        }
        return null;
    }



    private int findHealthyIndex(String brand, String model){
        for(int i = 0; i < healthyDevices.size(); i++){
            Device d = healthyDevices.get(i);
            if(d.getBrand() != null && d.getModel()!= null &&
                brand!= null && model!= null &&
                brand.trim().equalsIgnoreCase(d.getBrand()) &&
                model.trim().equalsIgnoreCase(d.getModel())){
                return i;
            }
        }
        return -1;
    }

    private int findBrokenIndex(String brand, String model){
        for(int i = 0; i < brokenDevices.size(); i++){
            BrokenDevice d = brokenDevices.get(i);
            if(d.getBrand() != null && d.getModel()!= null &&
                    brand!= null && model!= null &&
                    brand.trim().equalsIgnoreCase(d.getBrand()) &&
                    model.trim().equalsIgnoreCase(d.getModel())){
                return i;
            }
        }
        return -1;
    }

}
