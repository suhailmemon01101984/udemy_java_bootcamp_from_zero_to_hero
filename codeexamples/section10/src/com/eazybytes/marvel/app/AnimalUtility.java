package com.eazybytes.marvel.app;

import com.eazybytes.marvel.base.Animal;

public class AnimalUtility {
    //the same method printname will work for 2 different kinds of objects whether object is of animal or object is of dog
    //printname method can accept any object of type animal or any object of type x where x is a subclass of animal eg: dog, cat, etc
    public static void printName(Animal animal) {
        System.out.println(animal.getName());
    }
}
