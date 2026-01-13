package prep4ex4;

public class InvalidHeightException  extends  Exception{
    private final int height;

    public InvalidHeightException(int height) {
        this.height = height;
    }

    @Override
    public String getMessage() {
        return "nevalidna visochina";
    }
}
