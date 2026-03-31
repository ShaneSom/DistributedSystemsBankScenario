package server;

import database.AccountDAO;
import database.DatabaseManager;
import database.TransactionDAO;
import database.UserDAO;
import service.AuthService;
import service.BankService;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class BankServer {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        UserDAO userDAO = new UserDAO();
        AccountDAO accountDAO = new AccountDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        AuthService authService = new AuthService(userDAO);
        BankService bankService = new BankService(accountDAO, transactionDAO);

        ExecutorService pool = Executors.newFixedThreadPool(10);


        DatabaseManager.initializeDatabase();
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Bank server running on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected: " + clientSocket.getInetAddress());

                ClientHandler handler = new ClientHandler(clientSocket, authService, bankService);
                pool.execute(handler);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}