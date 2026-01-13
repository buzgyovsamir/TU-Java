package prep4ex3;

public class EmptyEventException extends Exception {
    @Override
    public String getMessage() {
        return "Събитието не може да е празен низ.";
    }
}
