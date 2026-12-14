package com.eazybytes.marvel.vehicle;

import com.eazybytes.marvel.base.Vehicle;

public class Car extends Vehicle {
    //@Override //cannot add this override annotation here because we are only do overriding when method is an instance method unlike this situation where we are trying to override a static medhod
    public static void start() {
        System.out.println("car starting");
    }
}
