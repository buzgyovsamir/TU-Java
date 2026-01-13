package prep6ex1;

public class Electronics extends Product{
    private String manufacturer;
    private String model;

    public Electronics(String inventoryNumber, double price, int quantity, Provider provider, String manufacturer, String model) {
        super(inventoryNumber, price, quantity, provider);
        this.manufacturer = manufacturer;
        this.model = model;
    }

    public String getManufacturer(){
        return manufacturer;
    }
    public  String getModel(){
        return model;
    }

    public void setManufacturer(String manufacturer){
        this.manufacturer = manufacturer;
    }
    public void setModel(String model){
        this.model = model;
    }

    @Override
    public double getPromotionalPrice() {
        return getPrice() * 0.9;
    }

    @Override
    public boolean sellProduct(int piece) throws NoMoreProductsException {
        return doSell(piece);
    }
}
