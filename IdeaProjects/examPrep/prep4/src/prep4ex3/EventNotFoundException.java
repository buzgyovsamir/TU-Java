package prep4ex3;

public class EventNotFoundException extends Exception {
    private final int index;
    public EventNotFoundException(int index) {
        this.index = index;
    }
    @Override
    public String getMessage() {
        return "Невалиден индекс на събитие: " + index + ".";
    }
}
