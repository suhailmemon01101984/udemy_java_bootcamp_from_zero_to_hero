package com.eazybytes.marvel.app;

import com.eazybytes.marvel.vehicle.Car;

public class ConstructorDemo {
    public static void main(String[] args) {
        Car car = new Car(); //java first calls the superclass constructor and then calls the subclass constructor
        System.out.println(car.madeFor); //madefor is only in the superclass and madefor was initialized to value Road inside vehicle's constructor so it prints the value from superclass which is road
    }
}
