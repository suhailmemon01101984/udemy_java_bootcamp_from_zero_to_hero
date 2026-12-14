package com.eazybytes.marvel.base;

//engine is connected to vehicle with a "has-a" relationship. vehicle "has an" engine
public class Vehicle {
    Engine engine;
    public static void start() {
        System.out.println("vehicle starting");
    }
}
