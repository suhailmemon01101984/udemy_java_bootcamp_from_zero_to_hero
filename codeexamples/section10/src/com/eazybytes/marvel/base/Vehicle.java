package com.eazybytes.marvel.base;

//engine is connected to vehicle with a "has-a" relationship. vehicle "has an" engine
public class Vehicle {
    //engine is not inherited by car because engine below is declared with default access modifier and since car and engine are in different packages car won't inherit engine
    Engine engine;

    //the below variables are inherited by car
    public int horsePower;
    public String color;
    public double turningRadius;
    public String madeFor;

    public Vehicle() {
        System.out.println("inside vehicle default constructor");
        horsePower = 120;
        color = "White";
        turningRadius = 5.23;
        madeFor = "Road";
    }


    public static void start() {
        System.out.println("vehicle starting");
    }
}
