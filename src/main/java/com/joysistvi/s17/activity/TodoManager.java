package com.joysistvi.s17.activity;

import java.util.Scanner;
import java.util.ArrayList;

public class TodoManager {

    static Scanner scanner = new Scanner(System.in);
    static ArrayList<String> tasks = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println();
            showMenu();
            choice = getInput("Enter your choice: ");

            if (choice == 1) {
                addTask();
            } else if (choice == 2) {
                viewTasks();
            } else if (choice == 3) {
                updateTask();
            } else if (choice == 4) {
                removeTask();
            } else if (choice == 5) {
                clearTasks();
            } else if (choice == 0) {
                System.out.println("Exiting TodoManager. Goodbye!");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);

        scanner.close();
    }

    public static int getInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid Input. Please enter a number.");
            }
        }
    }

    public static void showMenu() {
        System.out.println("*Todo Manager Menu*");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Update a task");
        System.out.println("4. Remove a task");
        System.out.println("5. Clear all tasks");
        System.out.println("0. Exit");
    }

    // create
    public static void addTask() {
        System.out.print("Enter task: ");
        String task = scanner.nextLine();
        tasks.add(task);
        System.out.println("Task added.");
    }

    // read
    public static void viewTasks() {
        if (tasks.size() == 0) {
            System.out.println("No tasks yet.");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            String currentTask = tasks.get(i);
            System.out.println((i + 1) + ". " + currentTask);
        }
    }

    // update
    public static void updateTask() {
        if (tasks.size() == 0) {
            System.out.println("No tasks yet.");
            return;
        }

        viewTasks();
        int taskNumber = getInput("Enter task number to update: ");
        int index = taskNumber - 1;

        if (index >= 0 && index < tasks.size()) {
            System.out.println("Current task: " + tasks.get(index));
            System.out.print("Enter new task: ");
            String newTask = scanner.nextLine();
            tasks.set(index, newTask);
            System.out.println("Task updated.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // delete
    public static void removeTask() {
        if (tasks.size() == 0) {
            System.out.println("No tasks yet.");
            return;
        }

        viewTasks();
        int taskNumber = getInput("Enter task number to remove: ");
        int index = taskNumber - 1;

        if (index >= 0 && index < tasks.size()) {
            String removedTask = tasks.remove(index);
            System.out.println("Removed: " + removedTask);
        } else {
            System.out.println("Invalid task number.");
        }
    }

    // delete
    public static void clearTasks() {
        tasks.clear();
        System.out.println("All tasks cleared.");
    }
}
