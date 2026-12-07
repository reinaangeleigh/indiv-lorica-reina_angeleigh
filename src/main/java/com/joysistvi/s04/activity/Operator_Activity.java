package com.joysistvi.s04.activity;

public class Operator_Activity {

    public static void main(String[] args) {
        int age = 20;
        boolean hasValidID = true;
        boolean isAllowed = (age>= 18) && hasValidID;

        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean hasNoClasses = isWeekend || isHoliday;

        int score = 100;
        String gradeStatus = (score >= 75) ? "Passed" : "Failed";

        int num = 1;
        int num2 = 67;
        int largerNumber = (num > num2) ? num : num2;

        System.out.println("Allowed to enter event: " + isAllowed);
        System.out.println("No classes today: " + hasNoClasses);
        System.out.println("Grade status: " + gradeStatus);
        System.out.println("Larger number: " + largerNumber);


    }
}
