import java.io.*;
import java.net.*;
import java.util.Scanner;

public class FileClient {
    public static void main(String[] args) throws Exception {

        // Step 1: Create Scanner to read user input.
        Scanner sc = new Scanner(System.in);

        // Step 2: Get the server IP address from the user.
        System.out.print("Enter server IP: ");
        String ip = sc.nextLine();

        // Step 3: Connect to the server using port 6000.
        Socket s = new Socket(ip, 6000);

        // Step 4: Create input and output streams for communication.
        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(
            s.getOutputStream(), true);

        // Step 5: Get the file name and send it to the server.
        System.out.print("Enter file name: ");
        out.println(sc.nextLine());

        // Step 6: Receive the server PID and file status.
        String pid = in.readLine();
        String status = in.readLine();

        // Step 7: Display the server PID.
        System.out.println("Server " + pid);

        // Step 8: Receive and display file contents until END marker.
        String line;
        while (!(line = in.readLine()).equals("<<END>>")) {
            System.out.println(line);
        }

        // Step 9: Close the socket and Scanner.
        s.close();
        sc.close();
    }
}
