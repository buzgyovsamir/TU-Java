package prep3ex3;

public class Hovercraft extends Vehicle implements IsSeaVessel,IsLandVehicle{
    private int passengers;

    public Hovercraft(int maxSpeed, String model, double price, int passengers){
        super(maxSpeed,model,price);
        this.passengers=passengers;
    }

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }

    @Override
    public double checkPromo() {
        return getPrice() * 0.97;
    }

    @Override
    public void enterLand() {
        System.out.println(getModel() + "is land vehicle");
    }

    @Override
    public void enterSea() {
        System.out.println(getModel() + "is sea vehicle");
    }
}
