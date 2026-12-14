package com.eazybytes.marvel.base;

//superclass or base class or parent class
public class Person {
    protected String name; //protected because i want all classes and subclasses in the same package plus any subclass in another package can access these fields
    protected String age;
    //when you press command F12 in ironman.hava, noOfHands is available for use because it is defined as public or protected in person.java. if this variable was default or private it won't be available
    public static int noOfHands = 2;

    //when you press command F12 in ironman.java, calculate age shows up when you make calculateage in person.java as public or protected. but when you define calculateage method in person.java as public or default then it does not show up
    public void calculateAge(int year) {
        System.out.println("Age method");
    }

    //write your code in one place and change at one place. all subclasses use the same inherited method. so better usability
    public void eat(String food) {
        System.out.println("person is eating the food " + food);
    }

    public void walk() {
        System.out.println("person is walking");
    }

    public void sleep() {
        System.out.println("person is sleeping");
    }
}
