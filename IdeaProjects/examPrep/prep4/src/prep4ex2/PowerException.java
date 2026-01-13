package prep4ex2;

public class PowerException extends RuntimeException {
    private final int power;
    public PowerException(int power) {
        this.power = power;
    }
    @Override
    public String getMessage() {
        return "Невалидна мощност: " + power + "W. Мощността трябва да е положително число.";
    }
}
