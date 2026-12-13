package com.eazybytes.marvel.animals;

import com.eazybytes.marvel.base.Animal;

//dog is connected to animals with is-a relationship. dog "is an" animal
public class Dog extends Animal {
    public void eat() {
        System.out.println("dog is eating"); // here i am overriding the eat method from animal with this specific method to say dog is eating instead of animal is eating
    }

    public void bark() {
        System.out.println("dog is barking");
    }
}
