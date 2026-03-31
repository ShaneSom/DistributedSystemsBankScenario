package client;

import model.User;
import util.InputUtil;

import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class CustomerClient {
    static InputUtil util = new InputUtil();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        CustomerClient client = new CustomerClient();
        try {
            Socket socket = new Socket("localhost", 5010);
            System.out.println("Connected to server!");

        } catch (IOException e) {
            e.printStackTrace();
        }
        client.run();
    }

    public void run() {
        String choice = "0";

        while (!choice.equals("3")) {
            util.println("Welcome Client");
            util.println("1. Login\n2. Register\n3. Exit");

            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    promptLogin();
                    break;
                case "2":
                    promptRegister();
                    break;
                case "3":
                    util.println("Goodbye.");
                    break;
                default:
                    util.println("Invalid input.");
            }
        }
    }

//    The user has logged in so more menu options are available to the user
    public void run(User user) {
        String choice = "0";
        while (!choice.equals("3")) {
            util.println("Welcome " + user.getUsername());
            util.println("1. Login\n2. Register\n3. Logout\n4. Exit");

            choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    promptLogin();
                    break;
                case "2":
                    promptRegister();

                    break;
                case "3":
                    util.println("Logout");
                    run();
                    break;
                case "4":
                    util.println("Exiting");
                    break;

                default:
                    util.println("Invalid input.");
            }
        }
    }

    public void promptLogin() {
        util.println("Please enter your username:");
        String username = scanner.nextLine();
        util.println("Please enter your password:");
        String password = scanner.nextLine();

    }

    public void authorizeLogin(){


    }

    public void promptRegister() {
        util.println("Please enter a username:");
        String username = scanner.nextLine();
        String password;
        String password_confirmation;
        do {
            util.println("Please enter your new password:");
            password = scanner.nextLine();
            util.println(password);
            util.println("Confirm password.");
            password_confirmation = scanner.nextLine();
            util.println(password_confirmation);
        } while (!password.equals(password_confirmation));
    }
}