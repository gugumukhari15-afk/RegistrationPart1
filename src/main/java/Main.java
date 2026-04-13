import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login loginSystem = new Login();

        System.out.println("=== PROG5121POE - Registration & Login System ===\n");

        // Registration
        System.out.print("Enter username (e.g. kyl_1): ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        System.out.print("Enter South African cell phone number (e.g. +27838968976): ");
        String phone = scanner.nextLine();

        String regResult = loginSystem.registerUser(username, password, phone);
        System.out.println("\n" + regResult);

        // Only proceed to login if registration was successful
        if (regResult.contains("successfully")) {
            System.out.println("\n--- Login ---");
            System.out.print("Enter username: ");
            String loginUser = scanner.nextLine();

            System.out.print("Enter password: ");
            String loginPass = scanner.nextLine();

            boolean loginSuccess = loginSystem.loginUser(loginUser, loginPass);
            System.out.println(loginSystem.returnLoginStatus(loginSuccess));
        }

        scanner.close();
    }
}
