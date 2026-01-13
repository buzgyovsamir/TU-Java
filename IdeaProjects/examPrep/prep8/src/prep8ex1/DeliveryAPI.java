package prep8ex1;

public interface DeliveryAPI {
    int getNumber(int idOfProvider) throws ProviderAccessException;
    String getType(int idOfProvider) throws ProviderAccessException;
    int getIdOfProvider();
}
