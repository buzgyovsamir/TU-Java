package exam3;
import java.net.*;
import java.io.*;

public class LibraryServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5555);
        LibraryService service = new LibraryService();

        while (true) {
            Socket s = ss.accept();
            new Thread(() -> handle(s, service)).start();
        }
    }

    private static void handle(Socket s, LibraryService service) {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(s.getInputStream()));
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            out.println("REGISTER or LOGIN");
            String cmd = in.readLine();

            if (cmd.equals("REGISTER")) {
                out.println("TYPE:");
                String t = in.readLine();
                out.println("USERNAME:");
                String u = in.readLine();
                out.println("PASSWORD:");
                String p = in.readLine();

                service.register(UserFactory.create(t, u, p));
                out.println("OK");
            }

            if (cmd.equals("LOGIN")) {
                out.println("USERNAME:");
                String u = in.readLine();
                out.println("PASSWORD:");
                String p = in.readLine();

                User user = service.login(u, p);
                out.println("WELCOME " + user.getType());
            }

            s.close();
        } catch (Exception e) { }
    }
}

