package prep4ex2;

public abstract class Stoki {
    private double price;
    private String nomer;

    public double getPrice(){
        return this.price;
    }
    public String getNomer(){
        return this.nomer;
    }

    public void setPrice(double price){
        if (price <=0) throw new PriceException(price);
        this.price=price;
    }
    public void setNomer(String itemNumber){
        this.nomer = itemNumber;
    }

    public Stoki(double price, String nomer) throws PriceException{
        this.nomer = nomer;
        setPrice(price);
    }
    public Stoki(){
        this.nomer = "";
        this.price = 0.0;
    }

    public abstract double checkPromo();


}
