package com.joysistvi.s12.discussion;
import java.util.Scanner;
public class VariableScope {

    String name;
    static int age = 10;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        float grade = 100.0f;
        VariableScope obj = new VariableScope();
        obj.name = "Winter";
        System.out.println(obj.name);

        System.out.println(age);


    }
    static void printAge (){
        float temp = 38.5f;
        VariableScope obj = new VariableScope();
        obj.name = "Fall";
        System.out.println(obj.name);
        System.out.println(age);
    }
    void blockScope() {
        int year = 2026;
        int age = 0;

        if (year == 2026) {
            age = 26;
        } else if (year == 2027) {
            age = 27;
        }

        System.out.println(age);


        for (int i =0; i < 5; i++){
            System.out.println((i));
        }
    }

}

