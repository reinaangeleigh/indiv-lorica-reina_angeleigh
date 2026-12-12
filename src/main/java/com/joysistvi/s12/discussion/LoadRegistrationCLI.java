package com.joysistvi.s12.discussion;

import java.util.Scanner;

public class LoadRegistrationCLI {

        static Scanner scanner = new Scanner(System.in);
        static boolean running = true;

        public static void main(String[] args) {
            dialUssdCode();
        }

        public static void dialUssdCode() {
            // 1. Dial the USSD Code
            clearScreen();
            System.out.println("Dial *143# to access Globe Services");
            System.out.print("Enter USSD Code: ");
            String ussdCode = scanner.nextLine().trim();

            if (!ussdCode.equals("*143#")) {
                System.out.println("Invalid USSD code.");
                return;
            }

            promptMainMenu();
        }

        public static void promptMainMenu() {
            while (running) {
                // 2. Main Menu: Load Registration
                clearScreen();
                System.out.println("\n        * Load Registration *");
                System.out.println("    [1] Go+");
                System.out.println("    [2] Go");
                System.out.println("    [3] GoEXTRA");
                System.out.println("    [4] UNLI 5G");
                System.out.println("    [5] ALLNET");
                System.out.println("    [0] Exit");

                int mainChoice = getInput("Enter a choice: ");

                // 3. Promo Menus (Sub-menus)
                switch (mainChoice) {
                    case 1 -> goPlusPromo();
                    case 2 -> goPromo();
                    case 3 -> goExtraPromo();
                    case 4 -> unli5GPromo();
                    case 5 -> allNetPromo();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        public static void goPlusPromo() {
            while (running) {
                clearScreen();
                System.out.println("\n        *** Go+ Promos ***");
                System.out.println("    [1] Go+99");
                System.out.println("    [2] Go+129");
                System.out.println("    [3] Go+149");
                System.out.println("    [4] Back");
                System.out.println("    [0] Exit");

                int choice = getInput("Enter a choice: ");

                switch (choice) {
                    case 1 -> promoDetailsMenu("Go+99", "Get 8 GB for all sites + 8GB");
                    case 2 -> promoDetailsMenu("Go+129", "Get 10 GB for all sites + 8GB");
                    case 3 -> promoDetailsMenu("Go+149", "Get 12 GB for all sites + 8GB");
                    case 4 -> { return; }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        public static void goPromo() {
            while (running) {
                clearScreen();
                System.out.println("\n        *** Go Promos ***");
                System.out.println("    [1] Go50");
                System.out.println("    [2] Go90");
                System.out.println("    [3] Go120");
                System.out.println("    [4] Back");
                System.out.println("    [0] Exit");

                int choice = getInput("Enter a choice: ");

                switch (choice) {
                    case 1 -> promoDetailsMenu("Go50", "Get 5 GB for all sites + 1GB");
                    case 2 -> promoDetailsMenu("Go90", "Get 8 GB for all sites + 1GB");
                    case 3 -> promoDetailsMenu("Go120", "Get 10 GB for all sites + 2GB");
                    case 4 -> { return; }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        public static void goExtraPromo() {
            while (running) {
                clearScreen();
                System.out.println("\n        *** GoEXTRA Promos ***");
                System.out.println("    [1] GoEXTRA99");
                System.out.println("    [2] GoEXTRA129");
                System.out.println("    [3] GoEXTRA149");
                System.out.println("    [4] Back");
                System.out.println("    [0] Exit");

                int choice = getInput("Enter a choice: ");

                switch (choice) {
                    case 1 -> promoDetailsMenu("GoEXTRA99", "Get 8 GB for all sites + Unli All-Net Calls & Texts");
                    case 2 -> promoDetailsMenu("GoEXTRA129", "Get 10 GB for all sites + Unli All-Net Calls & Texts");
                    case 3 -> promoDetailsMenu("GoEXTRA149", "Get 12 GB for all sites + Unli All-Net Calls & Texts");
                    case 4 -> { return; }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        public static void unli5GPromo() {
            while (running) {
                clearScreen();
                System.out.println("\n        *** UNLI 5G Promos ***");
                System.out.println("    [1] UNLI 5G 99");
                System.out.println("    [2] UNLI 5G 149");
                System.out.println("    [3] UNLI 5G 199");
                System.out.println("    [4] Back");
                System.out.println("    [0] Exit");

                int choice = getInput("Enter a choice: ");

                switch (choice) {
                    case 1 -> promoDetailsMenu("UNLI 5G 99", "Get Unli 5G data + 2 GB for non-5G sites");
                    case 2 -> promoDetailsMenu("UNLI 5G 149", "Get Unli 5G data + 5 GB for non-5G sites");
                    case 3 -> promoDetailsMenu("UNLI 5G 199", "Get Unli 5G data + 8 GB for non-5G sites");
                    case 4 -> { return; }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        public static void allNetPromo() {
            while (running) {
                clearScreen();
                System.out.println("\n        *** ALLNET Promos ***");
                System.out.println("    [1] ALLNET99");
                System.out.println("    [2] ALLNET149");
                System.out.println("    [3] ALLNET199");
                System.out.println("    [4] Back");
                System.out.println("    [0] Exit");

                int choice = getInput("Enter a choice: ");

                switch (choice) {
                    case 1 -> promoDetailsMenu("ALLNET99", "Get Unli All-Net Calls & Texts + 2 GB data");
                    case 2 -> promoDetailsMenu("ALLNET149", "Get Unli All-Net Calls & Texts + 4 GB data");
                    case 3 -> promoDetailsMenu("ALLNET199", "Get Unli All-Net Calls & Texts + 6 GB data");
                    case 4 -> { return; }
                    case 0 -> running = false;
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        public static void promoDetailsMenu(String selectedPromo, String description) {
            clearScreen();
            while (running) {
                System.out.println("\n        *** " + selectedPromo + " Promo ***");
                System.out.println("-> " + description);
                System.out.println("    [1] Subscribe");
                System.out.println("    [2] Exit");

                int actionChoice = getInput("Enter a choice: ");

                if (actionChoice == 1) {
                    System.out.println("\nYou are now subscribed to " + selectedPromo);
                    running = false;
                } else if (actionChoice == 2) {
                    running = false;
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }
            }
        }

        // Keeps asking until the user enters a valid integer
        public static int getInput(String prompt) {
            while (true) {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();

                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                }
            }
        }

        // Clears the terminal using ANSI escape codes
        public static void clearScreen() {
            System.out.print("\033[H\033[2J");
            System.out.flush();
        }


}
