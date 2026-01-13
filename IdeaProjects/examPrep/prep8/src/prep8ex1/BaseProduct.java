package prep8ex1;

public abstract class BaseProduct implements GetProductsTo, DeliveryAPI {
    private String type;
    private double price;
    private int idOfProvider;
    private int number;

    public BaseProduct(String type, double price, int idOfProvider, int number){
        if(type == null || type.trim().isEmpty()) throw new IllegalArgumentException("Type cannot be empty;");
        if(price < 0 )throw new IllegalArgumentException("Price cannot be a negative number");
        if (idOfProvider < 0) throw new IllegalArgumentException("ID must be a positive number");
        if (number < 0) throw new IllegalArgumentException("ID must be a positive number");

        this.type = type;
        this.price = price;
        this.idOfProvider = idOfProvider;
        this.number = number;
    }

    @Override
    public String getType() {
        return type;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public int getNumber(int idOfProvider) throws ProviderAccessException {
        if(this.idOfProvider != idOfProvider){
            throw new ProviderAccessException("No provider with such ID");
        }
        return number;
    }

    @Override
    public String getType(int idOfProvider) throws ProviderAccessException {
        if(this.idOfProvider != idOfProvider){
            throw new ProviderAccessException("No provider with such ID");
        }
        return type;
    }
    public void setNumber(int number) {
        if (number < 0) throw new IllegalArgumentException("number не може да е отрицателна");
        this.number = number;
    }

    @Override
    public int getIdOfProvider() {
        return idOfProvider;
    }

    @Override
    public String toString() {
        return type + " | price=" + price + " | provider=" + idOfProvider + " | stock=" + number;
    }

}
