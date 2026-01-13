package prep8ex1;

public class App {
    public static void main(String[] args) {
        PresentStore store = new PresentStore();

        // добавяме продукти (различни доставчици)
        store.addProduct(new Product1(19.99, 1, 10));
        store.addProduct(new Product2(49.50, 1, 3));
        store.addProduct(new Product3(15.00, 2, 25));
        store.addProduct(new Product1(120.00, 3, 1));

        // 1) Демонстрация: по максимална цена
        System.out.println("=== Gifts cheaper than 50 ===");
        try {
            for (GetProductsTo p : store.getGiftsCheaperThan(50)) {
                System.out.println(p.getType() + " | " + p.getPrice());
            }
        } catch (InvalidPriceException ex) {
            System.out.println("Грешка: " + ex.getMessage());
        }

        // 2) Демонстрация: продукти на доставчик + наличности
        System.out.println("\n=== Provider 1 products & stock ===");
        try {
            for (String line : store.getProductsForProvider(1)) {
                System.out.println(line);
            }
        } catch (ProviderNotFoundException | ProviderAccessException ex) {
            System.out.println("Грешка: " + ex.getMessage());
        }

        // 3) Демонстрация на изключение: несъществуващ доставчик
        System.out.println("\n=== Provider 999 products & stock (should throw) ===");
        try {
            System.out.println(store.getProductsForProvider(999));
        } catch (ProviderNotFoundException ex) {
            System.out.println("Очаквана грешка: " + ex.getMessage());
        } catch (ProviderAccessException e) {
            throw new RuntimeException(e);
        }
    }
}

