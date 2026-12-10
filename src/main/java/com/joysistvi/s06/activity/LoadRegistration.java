package com.joysistvi.s06.activity;
import java.util.Scanner;
public class LoadRegistration {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // 1. Dial the USSD Code
            while (true) {
                System.out.println("Dial *123# to access Smart Services");
                System.out.print("Enter USSD Code: ");
                String ussd = scanner.nextLine().trim();

                if (ussd.equals("*123#")) {
                    break;
                } else {
                    System.out.println("Error: Invalid USSD code. Please dial *123#.\n");
                }
            }

            String selectedPromo = "";
            String promoDetails = "";

            // 2. Main Menu: Load Registration (5 Promos)
            while (true) {
                System.out.println("\n* Smart Load Registration *");
                System.out.println("[1] Power All 99");
                System.out.println("[2] Magic Data 99");
                System.out.println("[3] Giga Video 99");
                System.out.println("[4] All Data 99");
                System.out.println("[5] Unli 5G 299");
                System.out.print("Enter a choice: ");
                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                    selectedPromo = "Power All 99";
                    promoDetails = "Get 8 GB for all sites + Unli TikTok + Unli All-Net Texts, valid for 7 days.";
                    break;
                } else if (choice.equals("2")) {
                    selectedPromo = "Magic Data 99";
                    promoDetails = "Get 2 GB No Expiry Data for all sites.";
                    break;
                } else if (choice.equals("3")) {
                    selectedPromo = "Giga Video 99";
                    promoDetails = "Get 2 GB open access + 1 GB/day for YouTube, NBA, & iWantTFC, valid for 7 days.";
                    break;
                } else if (choice.equals("4")) {
                    selectedPromo = "All Data 99";
                    promoDetails = "Get 6 GB shareable data for all sites, valid for 7 days.";
                    break;
                } else if (choice.equals("5")) {
                    selectedPromo = "Unli 5G 299";
                    promoDetails = "Get Unlimited 5G data + 3 GB Non-5G data, valid for 7 days.";
                    break;
                } else {
                    System.out.println("Invalid choice. Please enter a number from 1 to 5.");
                }
            }

            // 3. Promo Details Menu
            while (true) {
                System.out.println("\n*** " + selectedPromo + " Promo ***");
                System.out.println("-> " + promoDetails);
                System.out.println("[1] Subscribe");
                System.out.println("[2] Exit");
                System.out.print("Enter a choice: ");
                String actionChoice = scanner.nextLine().trim();

                if (actionChoice.equals("1")) {
                    System.out.println("\nYou are now subscribed to " + selectedPromo);
                    break;
                } else if (actionChoice.equals("2")) {
                    break;
                } else {
                    System.out.println("Invalid choice. Please enter 1 or 2.");
                }
            }

            scanner.close();
        }


}
