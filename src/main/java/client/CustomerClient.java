package client;

import util.InputUtil;
import java.util.Scanner;

public class CustomerClient {
    static InputUtil util = new InputUtil();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        CustomerClient client = new CustomerClient();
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

    public void promptLogin() {
        util.println("Please enter your username:");
        String username = scanner.nextLine();
        util.println("Please enter your password:");
        String password = scanner.nextLine();

    }

    public void authorizeLogin(){


    }

    public void promptRegister() {


    }
}