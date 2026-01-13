package prep3ex1;

public class Excursion extends Journey implements NightsCount{
    private int hotelsCount;

    public Excursion(String destination, int days, double basePrice, int hotelsCount){
        super(destination,days,basePrice);
        this.hotelsCount = hotelsCount;
    }

    public int getHotelsCount(){
        return hotelsCount;
    }

    public void setHotelsCount(int count){
        this.hotelsCount = count;
    }

    @Override
    public double fixPrice(double basePrice) {
        return basePrice * 1.1;
    }

    @Override
    public int calculateNights(int days) {
        return days - 2;
    }
}
