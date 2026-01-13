package prep6ex1;


import java.io.IOException;
import java.util.ArrayList;

public class BlackFriday {
    public static Electronics[] electronics;
    public static Book[] books;

    public static void processSales(){
        ProductLoader loader = new ProductLoader();
        Object[] loaded;

        try {
            loaded = loader.importDataFromFile();
        } catch (IOException e) {
            System.out.println("Error loading the products: " + e.getMessage());
            return;
        }

        ArrayList<Electronics> eList = new ArrayList<>();
        ArrayList<Book> bList = new ArrayList<>();

        for(Object o : loaded ){
            if(o instanceof Electronics){
                eList.add((Electronics) o);
            }else if (o instanceof Book){
                bList.add((Book) o);
            }
        }
        electronics  = eList.toArray(new Electronics[0]);
        books = bList.toArray(new Book[0]);


    }
}
