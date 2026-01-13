package prep3ex1;

public class Test {
    public void main(String[] args){
        Excursion ex = new Excursion("Italy tour", 7, 800.0, 4);
        Vacation vac = new Vacation("spain", 10, 1200.00, "sea paradise");

        System.out.println(ex);
        System.out.println(vac);

        System.out.printf("%.2f%n", ex.getFinalPrice());
        System.out.println(ex.calculateNights(ex.getDays()));
        System.out.println(vac.getFinalPrice());
    }
}
