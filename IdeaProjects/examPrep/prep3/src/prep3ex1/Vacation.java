package prep3ex1;

public class Vacation extends Journey{
    private String hotelName;

    public Vacation(String destination, int days, double basePrice, String hotelName){
        super(destination,days,basePrice);
        this.hotelName = hotelName;
    }

    public String getHotelName(){
        return hotelName;
    }
    public void setHotelName(String hotelName){
        this.hotelName = hotelName;
    }

    @Override
    public double fixPrice(double basePrice) {
        return basePrice * 1.4;
    }
}
