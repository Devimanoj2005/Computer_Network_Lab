import java.io.*;
import java.net.*;

public class FileServer {
    public static void main(String[] args) throws Exception {

        // Step 1: Create a server socket on port 6000.
        ServerSocket ss = new ServerSocket(6000);

        // Step 2: Get the process ID of the server.
        long pid = ProcessHandle.current().pid();

        // Step 3: Display the server started message and PID.
        System.out.println("Server started. PID: " + pid);

        // Step 4: Wait continuously for client connections.
        while (true) {
            Socket s = ss.accept();

            // Step 5: Create a new thread to handle each client.
            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));
                    PrintWriter out = new PrintWriter(
                        s.getOutputStream(), true);

                    // Step 6: Receive the file name from the client.
                    String name = in.readLine();

                    // Step 7: Send the server PID to the client.
                    out.println("PID:" + pid);

                    // Step 8: Check whether the requested file exists.
                    File f = new File(name);

                    if (f.exists() && f.isFile()) {

                        // Step 9: If file exists, send FOUND status.
                        out.println("FOUND");

                        // Step 10: Read the file line by line and send it.
                        BufferedReader fr = new BufferedReader(
                            new FileReader(f));

                        String line;
                        while ((line = fr.readLine()) != null)
                            out.println(line);

                        fr.close();
                    } else {

                        // Step 11: If file does not exist, send NOTFOUND.
                        out.println("NOTFOUND");
                        out.println("File not found");
                    }

                    // Step 12: Send end marker and close the client socket.
                    out.println("<<END>>");
                    s.close();

                } catch (Exception e) {
                    System.out.println(e);
                }
            }).start();
        }
    }
}
