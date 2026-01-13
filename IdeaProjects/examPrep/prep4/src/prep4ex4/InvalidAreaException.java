package prep4ex4;

public class InvalidAreaException extends Exception{
    private final double area;

    public InvalidAreaException(double area) {
        this.area = area;
    }

    @Override
    public String getMessage() {
        return "nevalidna plosht";
    }
}
