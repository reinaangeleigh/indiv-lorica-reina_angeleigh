package com.joysistvi.s12.discussion;

public class Main {
    public static void main(String[] args) {
        Laptop laptop = new Laptop(); // Instantiating an object of class laptop
        laptop.brand = "ASUS";
        laptop.color = "Black";
        laptop.cpu = "i5";
        laptop.ramInGb = 8;
        laptop.weightInKg = 1.2f;

        laptop.browse();
        laptop.editVideo();
        laptop.watchMovie();
        laptop.playGames();
        laptop.storeFiles();

        Laptop laptop2 = new Laptop();
        laptop2.brand = "Acer";
        laptop2.color = "pink";
        laptop2.weightInKg = 1.5f;
        laptop2.ramInGb = 16;
        laptop2.cpu = "Ryzen 7";

        laptop2.storeFiles();
        laptop2.playGames();
        laptop2.editVideo();

        Laptop laptop3 = new Laptop();
        laptop3.brand = "lenovo";
        laptop3.color = "black";
        laptop3.cpu = "i9";
        laptop3.ramInGb = 32;

        laptop3.browse();
        laptop3.playGames();
        laptop3.editVideo();


    }
}
