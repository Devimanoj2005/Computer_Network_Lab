

*server algorithm* 

1.Start the program.
2.Import networking packages.
3.Create a DatagramSocket on a specified port.
4.Display “Server started”.
5.Wait for a client request.
6.Receive the request and extract client IP and port.
7.Create and start a new thread for the request.
8.Get the current date and time.
9.Convert it into a byte array and send it to the client.
10.End.

*Client Algorithm*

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
