To implement a multi-user chat server using TCP (Transmission Control Protocol) in Java, where multiple clients can connect to a server simultaneously and exchange messages in real time.

____________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________

Algorithm: Multi-User Chat Server Using TCP in Java

*Server Algorithm*
1. Start the program.
2. Create a ServerSocket on port 5000.
3. Display the message "Chat Server Started".
4. Repeat the following steps continuously:
   - Accept a client connection using accept().
   - Create a ClientHandler for the client.
   - Add the client to the client list.
   - Start a new thread for the client.
5. Read the client's name.
6. Broadcast the joining message to other clients.
7. Read messages from the client continuously.
8. Broadcast each message to all other connected clients.
9. When a client disconnects, remove it from the list.
10. Broadcast the client's leaving message.
11. Close the client socket.
12. Stop the program.

*Client Algorithm*

1. Start the program.
2. Connect to the server using its IP address and port 5000.
3. Create input and output streams.
4. Read the client's name from the keyboard.
5. Send the name to the server.
6. Create and start a separate thread to receive messages.
7. Read messages continuously from the keyboard.
8. Send each message to the server.
9. Display the messages received from the server.
10. Repeat until the client disconnects.
11. Close the connection.
12. Stop the program.
