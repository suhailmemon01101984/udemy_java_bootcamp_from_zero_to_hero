package com.eazybytes.marvel.vehicle;

import com.eazybytes.marvel.base.Vehicle;

//if you define below statement with final keyword ... like public final class .... then you can't have subclassess of such a class
public class Car extends Vehicle {

    public int horsePower;
    //if you define this as public final String color ="blue" then you can't change it's value from blue to anything. this is what final keyword does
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
    //if you define below method with final keyword ie. public final static void start... then you are not allowed to change or override or do method hiding on such methods in sub classes.
    public static void start() {
        System.out.println("car starting");
    }

    public void printCarDetails() {
        System.out.println(color);
        System.out.println(super.color); //prints value of color in super class: vehicle.java
    }
}
