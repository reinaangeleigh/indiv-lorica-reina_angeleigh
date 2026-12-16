package com.joysistvi.s17.discussion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListCars {

    public static void main(String[] args) {
        List<String> cars = new ArrayList<>();
        cars.add("BMW");
        cars.add("Lighting Mcqueen");
        cars.add("Tesla");
        cars.add("Porsche");
        cars.add(1, "Ferrari");
        cars.set(4, "Isuzu");
        cars.size();
//        for (int i =0; i< cars.size(); i++){
//            System.out.println(cars.get(i));
//        }
//
//        for(String car : cars){
//            System.out.println(car);
//
        // Collections.sort(cars);
        // Collections.reverse(cars);

        Collections.shuffle(cars);
        cars.forEach(System.out :: println);




    }
}

// create
// read
// update
// delete