package server;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class BankServer {
    public static void main(String[] args) {

        int port = 5010;
        try (ServerSocket serverSocket = new ServerSocket(port)){
            System.out.println("Server running on port "+ port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                // later: handle in new thread
                new Thread(() -> {
                    System.out.println("Client connected: " + clientSocket);

                    // handle client here
                }).start();
            }


        }catch (IOException e){
            System.out.println("Connection cannot be made");
            e.printStackTrace();
        }

    }

}
