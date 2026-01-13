package prep4ex2;

public class PriceException extends RuntimeException {
    private final double price;


    public PriceException(double price) {
        this.price= price;
    }

    @Override
    public String getMessage() {
        return "Невалидна цена: " + price + ". Цената трябва да е положително число.";
    }
}
