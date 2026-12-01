import java.io.*;
import java.net.*;
import java.util.*;

// Step 1: Create the ChatServer class
public class ChatServer {

    // Step 2: Store all connected clients
    static Vector<ClientHandler> clients = new Vector<>();

    // Step 3: Main method
    public static void main(String[] args) throws Exception {

        // Step 4: Create server socket on port 5000
        ServerSocket server = new ServerSocket(5000);

        // Step 5: Display server started message
        System.out.println("Chat Server Started");

        // Step 6: Continuously accept client connections
        while (true) {

            // Step 7: Accept a new client connection
            Socket socket = server.accept();

            // Step 8: Create a handler for the client
            ClientHandler client = new ClientHandler(socket);

            // Step 9: Add client to the client list
            clients.add(client);

            // Step 10: Start the client handler thread
            client.start();
        }
    }
}

// Step 11: Create ClientHandler class extending Thread
class ClientHandler extends Thread {

    // Step 12: Declare required variables
    Socket socket;
    BufferedReader in;
    PrintWriter out;
    String name;

    // Step 13: Constructor to initialize client connection
    ClientHandler(Socket socket) throws IOException {

        // Step 14: Store the client socket
        this.socket = socket;

        // Step 15: Create input stream to receive messages
        in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        // Step 16: Create output stream to send messages
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    // Step 17: Run method executes when thread starts
    public void run() {

        try {

            // Step 18: Read client name
            name = in.readLine();

            // Step 19: Broadcast client joined message
            broadcast(name + " joined the chat");

            // Step 20: Declare message variable
            String msg;

            // Step 21: Read messages continuously from client
            while ((msg = in.readLine()) != null) {

                // Step 22: Broadcast message with client name
                broadcast(name + ": " + msg);
            }

        } catch (Exception e) {

            // Step 23: Handle client disconnection
            // Client disconnected
        } finally {

            // Step 24: Remove disconnected client
            clients.remove(this);

            // Step 25: Broadcast client left message
            broadcast(name + " left the chat");

            try {

                // Step 26: Close client socket
                socket.close();

            } catch (IOException e) {

                // Step 27: Ignore closing error
            }
        }
    }

    // Step 28: Method to broadcast message to all clients
    void broadcast(String msg) {

        // Step 29: Loop through all connected clients
        for (ClientHandler c : clients) {

            // Step 30: Send message to everyone except sender
            if (c != this) {

                // Step 31: Send message to the client
                c.out.println(msg);
            }
        }
    }
}
