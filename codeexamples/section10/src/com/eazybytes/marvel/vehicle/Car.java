package com.eazybytes.marvel.vehicle;

import com.eazybytes.marvel.base.Vehicle;

public class Car extends Vehicle {

    public int horsePower;
    public String color;
    public String turningRadius;
    public boolean isAutomatic; //field specific to the superclass not available in superclass vehicle.java

    public Car() {
        System.out.println("inside car default constructor");
        horsePower = 150;
        color = "Black";
        turningRadius = "6.23";
        isAutomatic = true;
    }

    //@Override //cannot add this override annotation here because we are only do overriding when method is an instance method unlike this situation where we are trying to override a static medhod
    public static void start() {
        System.out.println("car starting");
    }

    public void printCarDetails() {
        System.out.println(color);
        System.out.println(super.color); //prints value of color in super class: vehicle.java
    }
}
