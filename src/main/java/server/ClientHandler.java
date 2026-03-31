package server;

import model.User;
import service.AuthService;
import service.BankService;

import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final AuthService authService;
    private final BankService bankService;

    private BufferedReader in;
    private PrintWriter out;

    private User currentUser;

    public ClientHandler(Socket socket, AuthService authService, BankService bankService) {
        this.socket = socket;
        this.authService = authService;
        this.bankService = bankService;
    }

    @Override
    public void run() {
        try {
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            out.println("Connected to bank server");

            String request;
            while ((request = in.readLine()) != null) {
                String response = handleRequest(request);
                out.println(response);
            }

        } catch (IOException e) {
            System.out.println("Client disconnected.");
        } finally {
            closeResources();
        }
    }

    private String handleRequest(String request) {
        String[] parts = request.trim().split("\\s+");
        if (parts.length == 0) {
            return "ERROR Empty request";
        }

        String command = parts[0].toUpperCase();

        try {
            switch (command) {
                case "REGISTER":
                    if (parts.length != 3) return "ERROR Usage: REGISTER username password";
                    return authService.register(parts[1], parts[2]);

                case "LOGIN":
                    if (parts.length != 3) return "ERROR Usage: LOGIN username password";
                    return handleLogin(parts[1], parts[2]);

                case "CREATE_ACCOUNT":
                    requireLogin();
                    return bankService.createAccount(currentUser.getId());

                case "BALANCE":
                    requireLogin();
                    if (parts.length != 2) return "ERROR Usage: BALANCE accountId";
                    return bankService.getBalance(Integer.parseInt(parts[1]));

                case "DEPOSIT":
                    requireLogin();
                    if (parts.length != 3) return "ERROR Usage: DEPOSIT accountId amount";
                    return bankService.deposit(Integer.parseInt(parts[1]), Double.parseDouble(parts[2]));

                case "WITHDRAW":
                    requireLogin();
                    if (parts.length != 3) return "ERROR Usage: WITHDRAW accountId amount";
                    return bankService.withdraw(Integer.parseInt(parts[1]), Double.parseDouble(parts[2]));

                case "LOGOUT":
                    currentUser = null;
                    return "SUCCESS Logged out";

                default:
                    return "ERROR Unknown command";
            }
        } catch (IllegalStateException e) {
            return "ERROR " + e.getMessage();
        } catch (NumberFormatException e) {
            return "ERROR Invalid number format";
        } catch (Exception e) {
            e.printStackTrace();
            return "ERROR Server failure";
        }
    }

    private String handleLogin(String username, String password) {
        User user = authService.login(username, password);
        if (user == null) {
            return "ERROR Invalid username or password";
        }

        currentUser = user;
        return "SUCCESS Logged in as " + username;
    }

    private void requireLogin() {
        if (currentUser == null) {
            throw new IllegalStateException("You must login first");
        }
    }

    private void closeResources() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}