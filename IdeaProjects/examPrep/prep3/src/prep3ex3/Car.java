package prep3ex3;

public class Car extends Vehicle implements IsLandVehicle{
    private double kw;

    public Car(int maxSpeed, String model, double price, double kw){
        super(maxSpeed,model,price);
        this.kw = kw;
    }

    public double getKw(){
        return kw;
    }

    public void setKw(double kw){
        this.kw = kw;
    }

    @Override
    public double checkPromo() {
        return getPrice() * 0.8;
    }

    @Override
    public void enterLand() {
        System.out.println(getModel() + "se dviji po susha");
    }

    @Override
    public String toString() {
        return "Car{" +
                "model='" + getModel() + '\'' +
                ", maxSpeed=" + getMaxSpeed() +
                " km/h, price=" + getPrice() +
                ", kW=" + kw +
                '}';
    }
}
