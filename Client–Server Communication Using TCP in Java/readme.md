Client–Server Communication Using TCP (Java)

*Server Algorithm*

1. Start the program and import the required packages.
2. Create a ServerSocket on port 9002.
3. Wait for a client connection using accept().
4. Create an ObjectInputStream to receive data from the client.
5. Receive the matrix order N using readInt().
6. Receive the matrix using readObject().
7. Display the received matrix.
8. Initialize three Boolean variables: upper, lower, and diagonal to true.
9. Traverse the matrix using nested loops.
10. If any element below the main diagonal is non-zero, set upper = false.
11. If any element above the main diagonal is non-zero, set lower = false.
12. If any off-diagonal element is non-zero, set diagonal = false.
13. Determine the matrix type:
    - If diagonal is true, identify it as a Diagonal Matrix.
    - Else if upper is true, identify it as an Upper Triangular Matrix.
    - Else if lower is true, identify it as a Lower Triangular Matrix.
    - Otherwise, identify it as a Normal Matrix.

*Client Algorithm*

1. Start the program and import the required packages.
2. Create a TCP socket and connect to the server using localhost and port 9002.
3. Read the matrix order N from the user.
4. Generate an N × N matrix with random numbers between 1 and 50.
5. Randomly select one of four matrix types: Upper Triangular, Lower Triangular, Diagonal, or Normal.
6. Modify the matrix according to the selected type.
7. Display the generated matrix.
8. Create an ObjectOutputStream and send N and the matrix to the server.
9. Flush the output stream.
10. Create a DataInputStream and receive the matrix type using readUTF().
11. Display the received matrix type.
12. Close the socket and stop the program.
14. Create a DataOutputStream and send the matrix type using writeUTF().
15. Close the client socket and server socket.
16. Stop the program.
