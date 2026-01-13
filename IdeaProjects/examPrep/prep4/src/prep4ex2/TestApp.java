package prep4ex2;

public class TestApp {
    public static void main(String[] args){
        try {
            Knigi book = new Knigi(29.99, "B-1001", "Иван Вазов", "Под игото");
            Televizori tv = new Televizori("TV-2001", 899.00, "Samsung", "QLED Q70", 180);
            double hours = 5.0;
            System.out.println("Разход на ток за " + hours + " часа: " +
                    tv.calcEnergyConsumption(hours) + " kWh");

        } catch (PowerException|PriceException e){
            System.out.println("greshka: " + e.getMessage());
        }
    }
}
