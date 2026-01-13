package prep6ex1;

public class Book extends Product{
    private String title;
    private String author;

    public Book(String inventoryNumber, double price, int quantity, Provider provider, String author, String title) {
        super(inventoryNumber, price, quantity, provider);
        this.title = title;
        this.author = author;

    }

    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }

    public void setTitle(String title){
        this.title = title;
    }
    public void setAuthor(String author){
        this. author = author;
    }

    @Override
    public double getPromotionalPrice() {
        return 0.5 * getPrice();
    }

    @Override
    public boolean sellProduct(int piece) throws NoMoreProductsException {
        return doSell(piece);
    }
}
