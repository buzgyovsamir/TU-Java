package prep4ex3;

public class EventLog {
    private static final int MAX_EVENTS = 100;

    private final String[] events;
    private int countEvents;


    public EventLog(){
        events = new String[MAX_EVENTS];
        countEvents = 0;
    }

    public int getCountEvents(){
        return countEvents;
    }
    public String getEvent(int index) throws EventNotFoundException {
        validateIndex(index);
        return events[index];
    }

    public void setEvents(int index, String text) throws EventNotFoundException, EmptyEventException {
        validateIndex(index);
        validateEvent(text);

        events[index] = text.trim();
    }

    public void addEvent(String text) throws EventLogFullException, EmptyEventException {
        if (countEvents >= MAX_EVENTS){
            throw new EventLogFullException();
        }
        validateEvent(text);
        events[countEvents++] = text;
    }

    public void editEvent(int index, String text) throws EmptyEventException, EventNotFoundException {
        setEvents(index, text);
    }

    public void deleteEvent(int index) throws EventNotFoundException {
        validateIndex(index);
        for (int i = index; i < countEvents - 1 ; i++) {
            events[i] = events[i+1];
        }
        events[countEvents- 1] = null;
        countEvents--;
    }

    public void print() {
        if (countEvents == 0) {
            System.out.println("(Няма регистрирани събития)");
            return;
        }
        System.out.println("=== EventLog (" + countEvents + " събития) ===");
        for (int i = 0; i < countEvents; i++) {
            System.out.println("[" + i + "] " + events[i]);
        }}


    private void validateIndex(int idx) throws EventNotFoundException{
        if (idx < 0 || idx > 100)  {
            throw new EventNotFoundException(idx);
        }
    }

    private void validateEvent(String text) throws EmptyEventException {
        if (text == null || text.trim().isEmpty()) {
            throw new EmptyEventException();
        }
    }
}
