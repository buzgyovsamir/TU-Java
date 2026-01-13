package prep4ex4;

public class InvalidFloorsException extends Exception{
    private final int floors;

    public InvalidFloorsException(int floors) {
        this.floors = floors;
    }

    @Override
    public String getMessage() {
        return "nevalidni etaji";
    }
}
