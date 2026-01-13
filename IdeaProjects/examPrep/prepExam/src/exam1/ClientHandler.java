package exam1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;

public class ClientHandler extends Thread{
    private Socket socket;
    private List<ParkingSpot> spots;

    public ClientHandler(Socket socket, List<ParkingSpot> spots){
        this.socket = socket;
        this.spots = spots;
    }

    public void handleTake(int id, String name, PrintWriter out){
        synchronized (spots){
            for(ParkingSpot p : spots ){
                if(p.getId() == id){
                    if(p.take(name)){
                        out.println("Taken successfully:");
                    }
                    else {
                        out.println("Already Taken:");
                    }
                    return;
                }
            }
        }
        out.println("No such Parking spot");
    }

    public void handleFree(int id, PrintWriter out){
        synchronized (spots){
            for(ParkingSpot p : spots){
                if(p.getId() == id){
                    if(p.free()){
                        out.println("Freed Successfully");
                    }else {
                        out.println("Already Free");
                    }
                    return;
                }
            }
        }
        out.println("No such Parking spot");
    }

    @Override
    public void run() {
        try(BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream())) {
            out.println("Connected!");
            out.println("Choose a number");
            out.println("1 - list; 2 <id> <name> - take a Spot, 3 <id> - free a Spot");
            out.println("2 124 samir");

            String line;
            while ((line = in.readLine()) != null){
                String[] parts = line.split(" ");
                int choice = Integer.parseInt(parts[0]);

                switch (choice){
                    case 1:
                        synchronized (spots){
                            for(ParkingSpot p : spots){
                                out.println(p);
                            }
                            break;
                        }
                    case 2:
                        int id = Integer.parseInt(parts[1]);
                        String name = parts[2];
                        handleTake(id, name, out);
                        break;
                    case 3:
                        int freeId = Integer.parseInt(parts[1]);
                        handleFree(freeId, out);
                    default:
                        out.println("No such choice");
                }
            }



        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
