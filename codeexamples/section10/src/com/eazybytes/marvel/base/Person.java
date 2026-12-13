package com.eazybytes.marvel.base;

//superclass or base class or parent class
public class Person {
    protected String name; //protected because i want all classes and subclasses in the same package plus any subclass in another package can access these fields
    protected String age;

    public void eat(String food) {
        System.out.println("person is eating the food" + food);
    }

    public void walk() {
        System.out.println("person is walking");
    }

    public void sleep() {
        System.out.println("person is sleeping");
    }
}
