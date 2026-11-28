
server algorithm 

Start the program.
Import networking packages.
Create a DatagramSocket on a specified port.
Display “Server started”.
Wait for a client request.
Receive the request and extract client IP and port.
Create and start a new thread for the request.
Get the current date and time.
Convert it into a byte array and send it to the client.
End.

Client Algorithm

Start the program.
Import networking packages.
Create a DatagramSocket.
Read server IP and port.
Prepare the request and convert it into a byte array.
Send the request packet to the server.
Receive the response packet.
Display the date and time received.
Close the socket.
End.