package prep4ex4;

import java.util.Scanner;

public class House extends Building{
    private int floors;
    private String ownerName;

    public House(int height, double area, String address, int floors, String ownerName) throws InvalidHeightException, InvalidAreaException, EmptyTextException, InvalidFloorsException {
        super(height, area, address);
        setFloors(floors);
        setOwnerName(ownerName);
    }

    public House(){
        super();
        floors = 0;
        ownerName = "";
    }

    public int getFloors(){
        return this.floors;
    }
    public String getOwnerName(){
        return this.ownerName;
    }

    public void setFloors(int floors) throws InvalidFloorsException {
        if(floors <= 0) throw new InvalidFloorsException(floors);
        this.floors = floors;
    }
    public void setOwnerName(String name) throws EmptyTextException {
        if(name== null|| name.trim().isEmpty()) throw new EmptyTextException(name);
        this.ownerName = name;
    }

    public double avgFloorHeight() throws InvalidHeightException, InvalidFloorsException {
        if(getHeight() <0) throw new InvalidHeightException(getHeight());
        if(getFloors() < 0) throw new InvalidFloorsException(getFloors());
        return (double) getHeight() /floors;
    }
    @Override
    public void print() {
        System.out.println("Къща:");
        System.out.println("  Височина: " + getHeight() + " m");
        System.out.println("  Площ: " + getArea() + " кв.м");
        System.out.println("  Адрес: " + getAddress());
        System.out.println("  Етажи: " + getFloors());
        System.out.println("  Собственик: " + getOwnerName());
        try {
            System.out.println("  Средна височина/етаж: " + avgFloorHeight() + " m");
        } catch (Exception ignored) {}
    }

    @Override
    public void input(Scanner sc) throws InvalidHeightException, InvalidAreaException, EmptyTextException {
        super.input(sc);
        this.floors = readPositiveInteger(sc);
        this.ownerName = readNonEmptyString(sc);
    }

    public House findMostSpaciousHouse(House[] houses) throws EmptyArrayException, InvalidFloorsException, InvalidHeightException {
        if (houses == null || houses.length == 0)throw new EmptyArrayException();

        House best = null;
        double mostSpacious = -1.0;

        for(House h: houses){
            if (h == null) continue;
            if (h.avgFloorHeight() > mostSpacious){
                best = h;
                mostSpacious = h.avgFloorHeight();
            }
        }

        if( best == null) throw new EmptyArrayException();
        return best;
    }
}

