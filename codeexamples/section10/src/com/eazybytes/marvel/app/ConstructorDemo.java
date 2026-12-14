package com.eazybytes.marvel.app;

import com.eazybytes.marvel.vehicle.Car;

//everytime when you have a constructor in the subclass, first the default constructor of the superclass is called behind the scenes
//whenever your superclass does not have a default constructor, we have to make sure that inside the subclass constructor, you invoke the superclass constructor with the help of super keyword otherwise you will get compilation error
public class ConstructorDemo {
    public static void main(String[] args) {
        Car car = new Car(); //java first calls the superclass constructor and then calls the subclass constructor
        System.out.println(car.madeFor); //madefor is only in the superclass and madefor was initialized to value Road inside vehicle's constructor so it prints the value from superclass which is road
    }
}
