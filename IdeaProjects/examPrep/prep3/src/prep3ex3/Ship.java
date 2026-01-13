package prep3ex3;

public class Ship extends Vehicle implements IsSeaVessel {
    private double deadWeight;

    public Ship(int maxSpeed, String model, double price, double deadWeight) {
        super(maxSpeed, model, price);
        this.deadWeight = deadWeight;
    }

    public double getDeadWeight() {
        return deadWeight;
    }

    public void setPassengers(double deadWeight) {
        this.deadWeight = deadWeight;
    }

    @Override
    public double checkPromo() {
        return getPrice() * 0.997;
    }


    @Override
    public void enterSea() {
        System.out.println(getModel() + "is sea vehicle");
    }
}
