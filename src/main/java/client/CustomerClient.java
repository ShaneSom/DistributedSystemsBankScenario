package client;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class CustomerClient {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private Scanner scanner;

    private boolean running = true;
    private boolean loggedIn = false;

    public CustomerClient(String host, int port) throws IOException {
        socket = new Socket(host, port);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
        scanner = new Scanner(System.in);
    }

    public void run() {
        try {
            String welcome = in.readLine();
            if (welcome != null) {
                System.out.println(welcome);
            }

            while (running) {
                if (!loggedIn) {
                    showMainMenu();
                } else {
                    showBankingMenu();
                }
            }
        } catch (IOException e) {
            System.out.println("Connection to server lost.");
        } finally {
            closeResources();
        }
    }

    private void showMainMenu() throws IOException {
        System.out.println("\n=== Customer Menu ===");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                register();
                break;
            case "2":
                login();
                break;
            case "3":
                exitClient();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void showBankingMenu() throws IOException {
        System.out.println("\n=== Banking Menu ===");
        System.out.println("1. Create Account");
        System.out.println("2. Check Balance");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Logout");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");

        String choice = scanner.nextLine().trim();

        switch (choice) {
            case "1":
                createAccount();
                break;
            case "2":
                checkBalance();
                break;
            case "3":
                deposit();
                break;
            case "4":
                withdraw();
                break;
            case "5":
                logout();
                break;
            case "6":
                exitClient();
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private void register() throws IOException {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        String response = sendRequest("REGISTER " + username + " " + password);
        System.out.println(response);
    }

    private void login() throws IOException {
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();

        String response = sendRequest("LOGIN " + username + " " + password);
        System.out.println(response);

        if (response != null && response.startsWith("SUCCESS")) {
            loggedIn = true;
        }
    }

    private void createAccount() throws IOException {
        String response = sendRequest("CREATE_ACCOUNT");
        System.out.println(response);
    }

    private void checkBalance() throws IOException {
        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine().trim();

        String response = sendRequest("BALANCE " + accountId);
        System.out.println(response);
    }

    private void deposit() throws IOException {
        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine().trim();

        System.out.print("Enter amount: ");
        String amount = scanner.nextLine().trim();

        String response = sendRequest("DEPOSIT " + accountId + " " + amount);
        System.out.println(response);
    }

    private void withdraw() throws IOException {
        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine().trim();

        System.out.print("Enter amount: ");
        String amount = scanner.nextLine().trim();

        String response = sendRequest("WITHDRAW " + accountId + " " + amount);
        System.out.println(response);
    }

    private void logout() throws IOException {
        String response = sendRequest("LOGOUT");
        System.out.println(response);
        loggedIn = false;
    }

    private String sendRequest(String request) throws IOException {
        out.println(request);
        return in.readLine();
    }

    private void exitClient() throws IOException {
        running = false;
        System.out.println("Closing client.");
    }

    private void closeResources() {
        try {
            if (scanner != null) scanner.close();
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try {
            CustomerClient client = new CustomerClient("localhost", 5000);
            client.run();
        } catch (IOException e) {
            System.out.println("Unable to connect to server.");
            e.printStackTrace();
        }
    }
}