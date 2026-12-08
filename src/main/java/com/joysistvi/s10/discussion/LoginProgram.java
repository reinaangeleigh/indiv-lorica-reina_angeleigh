package com.joysistvi.s10.discussion;
import java.util.Scanner;
public class LoginProgram {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String registeredEmail = "jronquillo@joysistvi.edu.ph";
        String registeredPassword = "jarethpogi123";

        System.out.println("=== LOGIN ===");

        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (email.equals(registeredEmail) && password.equals(registeredPassword)) {
            System.out.println("Login successful. Welcome to CodeGo");
        } else {
            System.out.println("Invalid email or password.");
        }

        scanner.close();
    }
}
