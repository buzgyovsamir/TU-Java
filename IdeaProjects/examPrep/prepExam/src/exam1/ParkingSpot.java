package exam1;

public class ParkingSpot {
    private int id;
    private int number;
    private boolean isTaken;
    private String clientName;

    public ParkingSpot(int id, int number){
        this.id = id;
        this.number = number;
        this.isTaken = false;
        this.clientName = "";
    }

    public int getId() {
        return id;
    }

    public synchronized boolean isTaken(){
        return isTaken;
    }

    public synchronized boolean take(String clientName){
        if(isTaken) return false;
        isTaken = true;
        this.clientName = clientName;
        return true;
    }

    public synchronized boolean free(){
        if(!isTaken) return false;
        isTaken = false;
        this.clientName = "";
        return true;
    }

    @Override
    public String toString() {
        return "ID:" + id +
                "Number: " + number +
                "Taken: " + (isTaken ? "Y(" + clientName + ")" : "N");
    }
}
