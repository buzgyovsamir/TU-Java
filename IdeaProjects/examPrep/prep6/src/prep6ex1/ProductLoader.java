package prep6ex1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ProductLoader implements ImportData{
    private static final String FILE_NAME = "salesproducts.txt";
    @Override
    public Object[] importDataFromFile() throws IOException {
        ArrayList<Product> products = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))){
            String line;

            while ((line = reader.readLine()) != null){
                line = line.trim();
                if(line.isEmpty()) continue;

                String[] d = line.split("#", -1);

                int n = d.length;
                if(n > 0 && d[n-1].isEmpty()) n--;

                if (n != 8) continue;

                int type = Integer.parseInt(d[0]);
                String providerName = d[1];
                String providerPhoneNum = d[2];
                String inventoryNumber = d[3];
                double price = Double.parseDouble(d[4]);
                int quantity = Integer.parseInt(d[5]);



                Provider provider;
                try {
                    provider = new Provider(providerName, providerPhoneNum);
                } catch (WrongPhoneNumberException e) {
                    continue;
                }

                if (type == 1){
                    String manufacturer = d[6];
                    String model =d[7];
                    products.add(new Electronics(inventoryNumber,price,quantity,provider,
                            manufacturer,model) {
                    });
                }else if(type == 2){
                    String author = d[6];
                    String title = d[7];
                    products.add(new Book(inventoryNumber,price,quantity,provider,
                            author,title));
                }

            }
        }

        return products.toArray();
    }
}
