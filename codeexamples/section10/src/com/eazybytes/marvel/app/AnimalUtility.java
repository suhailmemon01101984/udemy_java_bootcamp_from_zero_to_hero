package com.eazybytes.marvel.app;

import com.eazybytes.marvel.animals.Cat;
import com.eazybytes.marvel.animals.Dog;
import com.eazybytes.marvel.base.Animal;

public class AnimalUtility {
    //the same method printname will work for 2 different kinds of objects whether object is of animal or object is of dog
    //printname method can accept any object of type animal or any object of type x where x is a subclass of animal eg: dog, cat, etc

    //polymorphism. in this method the eat call depends on what object is being passed on to printName method. if you pass animal object then it will say animal is eating. if you pass dog object then it will say dog is eating.
    public static void printName(Animal animal) {
        System.out.println(animal.getName());
        animal.eat();
    }

    //downcasting helps here because one method and it's code works for any kind of class, super class or sub class it will work
    public static void performAction(Animal animal) {
        animal.eat();
        if(animal instanceof Dog) {
            Dog dog = (Dog) animal;
            dog.bark();
        } else if(animal instanceof Cat cat) { // animal instanceof Cat cat is same as running: animal instanceof Cat and then running Cat cat = (Cat) animal;
            //Cat cat = (Cat) animal;
            cat.meow();
        }
    }
}
