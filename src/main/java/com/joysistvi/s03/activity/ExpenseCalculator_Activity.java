package com.joysistvi.s03.activity;

public class ExpenseCalculator_Activity {
    public static void main(String[] args) {
        double income = 50000;
        double foodAllowance = 15000;
        double transportation = 2500;
        double rent = 4500;
        double utilityBill = 3500;

        double foodExpenses = (foodAllowance / income) * 100;
        double transportExpenses = (transportation / income) * 100;
        double rentExpenses = (rent / income) * 100;
        double utilityExpenses = (utilityBill / income) * 100;

        double totalExpenses = foodAllowance + transportation + rent + utilityBill;
        double remainingBalance = income - totalExpenses;

        System.out.println("      MONTHLY EXPENSE BREAKDOWN          ");
        System.out.printf("Total Income      : %.2f%n", income);
        System.out.printf("Total Expenses    : %.2f%n", totalExpenses);
        System.out.printf("Food Allowance    : %.1f%%%n", foodExpenses);
        System.out.printf("Transportation    : %.1f%%%n", transportExpenses);
        System.out.printf("Rent              : %.1f%%%n", rentExpenses);
        System.out.printf("Utility Bill      : %.1f%%%n", utilityExpenses);
        System.out.printf("Remaining Balance : %.2f%n", remainingBalance);
    }

}

