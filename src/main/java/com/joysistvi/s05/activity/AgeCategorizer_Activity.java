package com.joysistvi.s05.activity;

public class AgeCategorizer_Activity {
    public static void main(String[] args) {
        // Declare and initialize the age variable
        int age = 24;

        // validate the age
        if (age < 0 || age > 100) {
            System.out.println("Invalid Age");
            return; // Terminates the program immediately
        }

        // if-else-if ladder
        String category;
        if (age <= 2) {
            category = "Baby";
        } else if (age <= 12) {
            category = "Child";
        } else if (age <= 19) {
            category = "Teenager";
        } else if (age <= 29) {
            category = "Young Adult";
        } else if (age <= 59) {
            category = "Adult";
        } else {
            category = "Senior";
        }

        // display
        System.out.println("Age: " + age);
        System.out.println("Category: " + category);
    }

}
