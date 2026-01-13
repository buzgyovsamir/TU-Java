package prep4ex2;

public class Knigi extends Stoki{
    private String author;
    private String title;

    public Knigi(double price, String nomer, String author, String title){
        super(price, nomer);
        this.author = author;
        this.title = title;
    }
    public Knigi(){
        super();
        this.author = "";
        this.title = "";
    }

    public String getAuthor(){
        return author;
    }
    public String getTitle(){
        return title;
    }
    public void setAuthor(){
        this.author = author;
    }
    public void setTitle(){
        this.title = title;
    }

    @Override
    public double checkPromo() {
        return getPrice() * 0.85;
    }
}
