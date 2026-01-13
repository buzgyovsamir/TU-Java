package prep4ex4;

public class EmptyTextException extends Exception{
    private final String text;

    public EmptyTextException(String text) {
        this.text = text;
    }

    @Override
    public String getMessage() {
        return "ne moje da e prazno poelto";
    }
}
