import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.PrintWriter;

public class Server {
    public void run() throws Exception {
        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(10000);

        while(true) {

            System.out.println("Server is listening on port : " + port);

            Socket acceptedConnection = socket.accept();
            System.out.println("Connection accepted from client : " + acceptedConnection.getRemoteSocketAddress());
            System.out.println("=== New Connection Established ===");
            System.out.println("Local  (server)  : " + acceptedConnection.getLocalAddress().getHostAddress()
                    + ":" + acceptedConnection.getLocalPort());
            System.out.println("Remote (client)  : " + acceptedConnection.getInetAddress().getHostAddress()
                    + ":" + acceptedConnection.getPort());

            PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true);
            BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));

            // Read from Client
            String clientMsg = fromClient.readLine();
            System.out.println("Message from client : " + clientMsg);

            // Respond to Client
            toClient.println("Hello from the server");

//            // Close sockets
//            toClient.close();
//            fromClient.close();
//            socket.close();
        }


    }

    public static void main(String[] args) {
        try {
            Server server = new Server();
            server.run();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}