package prep6ex1;

import java.io.StringReader;

public abstract class Product {
    private String inventoryNumber;
    private double price;
    private int quantity;
    private Provider provider;

    public Product(String inventoryNumber, double price, int quantity, Provider provider){
        this.inventoryNumber = inventoryNumber;
        this.price = price;
        this.quantity = quantity;
        this.provider = provider;
    }

    public String getInventoryNumber(){
        return inventoryNumber;
    }
    public double getPrice(){
        return price;
    }
    public int getQuantity(){
        return quantity;
    }
    public Provider getProvider() {
        return provider;
    }

    public void setPrice(double price){
        if(price < 0) price = 0;
        this.price = price;
    }
    public void setInventoryNumber(String inventoryNumber){
        this.inventoryNumber = inventoryNumber;
    }
    public void setQuantity(int quantity){
        if(quantity < 0) quantity = 0;
        this. quantity = quantity;
    }
    public void setProvider(Provider provider){
        this.provider = provider;
    }

    public abstract double getPromotionalPrice();
    public abstract boolean sellProduct(int piece) throws NoMoreProductsException;

    protected boolean doSell(int piece) throws NoMoreProductsException {
        if(piece < 0){
            return false;
        }

        if (quantity < 0 || quantity < piece){
            throw new NoMoreProductsException("Nqma nalichnost");
        }

        quantity -= piece;
        return true;
    }

}
