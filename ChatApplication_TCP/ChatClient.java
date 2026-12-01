import java.io.*;
import java.net.*;
import java.util.Scanner;

// Step 1: Create ChatClient class
public class ChatClient {

    // Step 2: Main method
    public static void main(String[] args) throws Exception {

        // Step 3: Connect to server using localhost and port 5000
        Socket socket = new Socket("localhost", 5000);

        // Step 4: Create input stream to receive messages
        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream()));

        // Step 5: Create output stream to send messages
        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true);

        // Step 6: Create Scanner for keyboard input
        Scanner sc = new Scanner(System.in);

        // Step 7: Ask user to enter name
        System.out.print("Enter your name: ");

        // Step 8: Read the name
        String name = sc.nextLine();

        // Step 9: Send name to server
        out.println(name);

        // Step 10: Create thread to receive messages
        Thread receive = new Thread(() -> {

            try {

                // Step 11: Declare message variable
                String msg;

                // Step 12: Read messages continuously from server
                while ((msg = in.readLine()) != null) {

                    // Step 13: Display received message
                    System.out.println(msg);
                }

            } catch (Exception e) {

                // Step 14: Handle connection closing
                // Connection closed
            }
        });

        // Step 15: Start receiving thread
        receive.start();

        // Step 16: Continuously read messages from keyboard
        while (true) {

            // Step 17: Read message entered by user
            String msg = sc.nextLine();

            // Step 18: Send message to server
            out.println(msg);
        }
    }
}
