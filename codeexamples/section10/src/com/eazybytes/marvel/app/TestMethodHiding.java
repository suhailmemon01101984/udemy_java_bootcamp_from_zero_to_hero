package com.eazybytes.marvel.app;

import com.eazybytes.marvel.base.Vehicle;
import com.eazybytes.marvel.vehicle.Car;

public class TestMethodHiding {
    public static void main(String[] args) {
        Vehicle vehicle= new Car(); //upcasting
        Car car = new Car();
        Vehicle.start(); //calls the static method start inside vehicle.java
        vehicle.start(); //still calls the static method start inside vehicle.java. this is because since the method is a static method, java doesn't care about what object is stored inside vehicle which in this case is car.
        Car.start(); //Mehod hiding happens here...in essence the start method of vehicle gets hidden and the static method of car is called instead
        car.start(); //Mehod hiding happens here...in essence the start method of vehicle gets hidden and the static method of car is called instead
        ((Vehicle)car).start(); //car is upcasted to Vehicle and then vehicle's static method is called.
        vehicle = car; //upcasting
        vehicle.start();//still calls the static method start inside vehicle.java. this is because since the method is a static method, java doesn't care about what object is stored inside vehicle which in this case is car.
        ((Car)vehicle).start(); //downcasting. Mehod hiding happens here...in essence the start method of vehicle gets hidden and the static method of car is called instead
    }
}
