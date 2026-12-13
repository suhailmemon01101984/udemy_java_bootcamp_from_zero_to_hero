package com.eazybytes.marvel.base;

//superclass or base class or parent class
public class Person {
    protected String name; //protected because i want all classes and subclasses in the same package plus any subclass in another package can access these fields
    protected String age;
//write your code in one place and change at one place. all subclasses use the same inherited method. so better usability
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
