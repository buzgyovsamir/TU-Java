package prep4ex2;

public class Televizori extends Stoki implements ElectricalAppliance{
    private String manufacturer;
    private String model;
    private int power;

    public Televizori(String nomer, double price, String manufacturer, String model, int power){
        super(price, nomer);
        this.manufacturer = manufacturer;
        this. model = model;
        this.power = power;
    }

    public String getModel(){
        return this.model;
    }
    public String getManufacturer(){
        return this.manufacturer;
    }
    public int getPower(){
        return this.power;
    }

    public void setModel(String model){
        this.model = model;
    }
    public void setManufacturer(String manufacturer){
        this.manufacturer = manufacturer;
    }
    public void setPower(int power) throws PowerException{
        if (power <= 0)
            throw new PowerException(power);
        this.power = power;
    }

    @Override
    public double calcEnergyConsumption(double hours) throws PowerException {
        if (power < 0) throw new PowerException(power);
        if (hours <=0 ) hours =0;
        double kwpower = power / 1000.0;
        return kwpower * hours;
    }

    @Override
    public double checkPromo() {
        return getPrice() * 0.91;
    }
}
