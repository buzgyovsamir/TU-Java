package prep3ex1;

public abstract class Journey {
    private String destination;
    private int days;
    private double basePrice;

    public Journey(String destination, int days, double basePrice){
        this.basePrice = basePrice;
        this.days = days;
        this.destination = destination;
    }

    public String getDestination(){
        return destination;
    }
    public int getDays(){
        return days;
    }
    public double getBasePrice(){
        return basePrice;
    }

    public void setDestination(String destination){
        this.destination = destination;
    }
    public void setDays(int days){
        this.days = days;
    }
    public void setBasePrice(double basePrice){
        this.basePrice = basePrice;
    }

    public abstract double fixPrice(double basePrice);

    public double getFinalPrice(){
        return fixPrice(basePrice);
    }


}
