package com.eazybytes.marvel.app;

import com.eazybytes.marvel.base.Vehicle;
import com.eazybytes.marvel.vehicle.Car;

public class TestFieldHiding {
    public static void main(String[] args) {
        Car car = new Car();
        System.out.println(car.color); //prints value that's inside car.java which is subclass
        System.out.println(car.horsePower); //prints value that's inside car.java which is subclass
        System.out.println(car.turningRadius); //prints value that's inside car.java which is subclass
        System.out.println(car.isAutomatic); //prints value that's inside car.java which is subclass
        Vehicle vehicle = car; //upcasting
        System.out.println(vehicle.color); //prints value that's inside vehicle.java which is superclass. java doesn't care if vehicle is holding car object. it just checks the type as vehicle and calls it's fields
        System.out.println(vehicle.horsePower); //prints value that's inside vehicle.java which is superclass. java doesn't care if vehicle is holding car object. it just checks the type as vehicle and calls it's fields
        System.out.println(vehicle.turningRadius); //prints value that's inside vehicle.java which is superclass. java doesn't care if vehicle is holding car object. it just checks the type as vehicle and calls it's fields
        //System.out.println(vehicle.isAutomatic); //fails because there is not field like isautomatic in superclass vehicle.java. java doesn't care if vehicle is holding car object. it just checks the type as vehicle and calls it's fields
        car.printCarDetails(); //prints value of color from both superclass and subclass

    }
}
