import java.io.*;
import java.util.*;

public class LoginSystem {
    static Scanner scanner = new Scanner(System.in);
    static final String FILE_NAME = "users.txt";

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Sign Up");
            System.out.println("2. Login");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                signUp();
            } else if (choice == 2) {
                login();
            }
        }
    }

    static void signUp() {
        try {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            FileWriter fw = new FileWriter(FILE_NAME, true);
            fw.write(username + "," + password + "\n");
            fw.close();

            System.out.println("Account created!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static void login() {
        try {
            System.out.print("Enter username: ");
            String username = scanner.nextLine();

            System.out.print("Enter password: ");
            String password = scanner.nextLine();

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data[0].equals(username) && data[1].equals(password)) {
                    System.out.println("Login successful!");
                    br.close();
                    return;
                }
            }

            br.close();
            System.out.println("Invalid credentials.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}