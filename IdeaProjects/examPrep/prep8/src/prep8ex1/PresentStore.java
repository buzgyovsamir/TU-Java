package prep8ex1;

import javax.xml.stream.FactoryConfigurationError;
import java.util.ArrayList;
import java.util.List;

public class PresentStore {

    private ArrayList<GetProductsTo> products = new ArrayList<>();
    private ArrayList<DeliveryAPI> devApi = new ArrayList<>();

    public void addProduct(BaseProduct bp){
        products.add(bp);
        devApi.add(bp);
    }

    public List<GetProductsTo> getGiftsCheaperThan(double maxPrice) throws InvalidPriceException {
        if(maxPrice < 0) throw new InvalidPriceException("Max Price cannot be a negative numnber");

        List<GetProductsTo> result = new ArrayList<>();
        for(GetProductsTo p : products){
            if(p.getPrice() < maxPrice){
                result.add(p);
            }
        }
        return result;
    }

    public List<String> getProductsForProvider(int id) throws ProviderAccessException, ProviderNotFoundException {
        if(id<0) throw new IllegalArgumentException("Id cannot be a negative number");

        List<String> result = new ArrayList<>();

        boolean found = false;

        for(DeliveryAPI api : devApi){
            if(id == api.getIdOfProvider()){
                found = true;
                String type  = api.getType(id);
                int stock = api.getNumber(id);
                result.add(type + " - >  stock : " + stock);
            }
        }

        if(!found){
            throw new ProviderNotFoundException("No provider for this ID");
        }

        return result;
    }
}
