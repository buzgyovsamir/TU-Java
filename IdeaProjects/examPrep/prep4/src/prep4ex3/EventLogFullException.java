package prep4ex3;

public class EventLogFullException extends Exception {
    @Override
    public String getMessage() {
        return "EventLog е пълен (макс. 100 събития).";
    }
}
