# UDP Date and Time Client–Server Program

## Description
This project implements a simple UDP client-server application using Java networking. The server receives a request from the client and responds with the current date and time. UDP (User Datagram Protocol) is used for communication between the client and server.

## Server Algorithm

1. Start the program.
2. Import the required networking packages.
3. Create a `DatagramSocket` on a specified port.
4. Display **"Server started"**.
5. Wait for a client request.
6. Receive the request and extract the client's IP address and port number.
7. Create and start a new thread to handle the request.
8. Get the current date and time.
9. Convert the date and time into a byte array and send it to the client.
10. End the program.

## Client Algorithm

1. Start the program.
2. Import the required networking packages.
3. Create a `DatagramSocket`.
4. Read the server IP address and port number.
5. Prepare the request and convert it into a byte array.
6. Send the request packet to the server.
7. Receive the response packet.
8. Display the date and time received from the server.
9. Close the socket.
10. End the program.

## Technologies Used

- Java
- UDP (User Datagram Protocol)
- Java Networking (`DatagramSocket`, `DatagramPacket`)
- Multithreading

## How It Works

- The client sends a request to the server using UDP.
- The server receives the request and identifies the client.
- A separate thread handles the request.
- The server retrieves the current date and time.
- The server sends the date and time back to the client.
- The client receives and displays the response.

## Expected Output

### Server Output
```text
Server started
Client request received
Date and time sent to client
```

### Client Output
```text
Current Date and Time from Server:
Sat Nov 28 19:28:00 IST 2026
```

*Note: The date and time shown above are sample output.*

## Conclusion

This program demonstrates UDP communication between a client and server in Java, including datagram packet transmission, socket programming, and multithreading.
